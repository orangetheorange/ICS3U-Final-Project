import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.List;

/**
 * Write a description of class Player here.
 * 
 * @Or4ngy (your name) 
 * @0.9a (a version number or a date)
 */
public class Player extends SuperSmoothMover
{
    /**
     * Act - do whatever the Player wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    
    // Max values
    private static final int MAX_BULLETS = 300;
    private static final int BULLET_CD = 6;
    private static final int BOOST_BULLET_CD = 3;
    private static final int MAX_HP = 1000;
    private static final int MAX_ENERGY = 3000;
    private static final int MAX_MISSILES = 24;
    
    // Initialize laser
    private Laser laser = new Laser(this);
    
    // Player vars
    private int energy;
    private int hp;    
    
    // Bullet system  
    private int bullets;
    private double bulletCD = BULLET_CD;
    private double currentCD = 0;
    
    // Boolean toggles
    private boolean boost = false;
    private boolean reloading = false;
    private boolean laserIsOn = false;
    private boolean dead = false;
    private boolean inssht = false;

    // Missiles
    private int curmis;
    
    // Constructor
    public Player() {
        // Initialize values
        bullets = MAX_BULLETS;
        curmis = MAX_MISSILES;
        hp = MAX_HP;
        energy = 0;
    }
    
    // Getter for easter egg
    public boolean isIns() {
        return inssht;
    }
    
    // Add energy based on the parameter
    public void addEnergy(int en) {
        energy += en;
        if (energy > MAX_ENERGY) {
        energy = MAX_ENERGY;
        }    
    }
    
    // Getter for enegy and bullets
    public int getEnergy() {
        return energy;
    }
    
    public int getMaxEnergy() {
        return MAX_ENERGY;
    }
    
    // Getter for HP
    public int getHp() {
        return hp;
    }
    
    public int getMaxHp() {
        return MAX_HP;
    }
    
    // Getter for bullets
    public int getBullets() {
        return bullets;
    }
    
    public int getMaxBullets() {
        return MAX_BULLETS;
    }
    
    public int getCurMis() {
        return curmis;
    }
    
    // Trigger laser on
    public void laserOn() {
        if (energy >= 300) {
            // Credit: Pixabay
            Greenfoot.playSound("sounds/laser.wav");
            getWorld().addObject(laser, getX(), getY()-520);
            laserIsOn = true;
        }
    }
    
    // Trigger laser off
    public void laserOff() {
        getWorld().removeObject(laser);
        laserIsOn = false;

    }
    
    
    // Shoot method
    private void shoot() {
        if (bullets >= 2) {
            // Credit: Pixabay
            Greenfoot.playSound("sounds/playerGun.wav");
            
            // Shoot in 2 lanes left and right
            getWorld().addObject(new Bullet(2, -90), this.getX()-35, this.getY()-50);
            getWorld().addObject(new Bullet(2, -90), this.getX()+35, this.getY()-50);
            bullets -= 2;
        } else {
            // Reload if bullet is out
            if (!reloading) {
                reloading = true;
                // Trigger reload
                GameWorld.bullReload.trigger();
            }
        }
    }
    
    // Missile launch
    private void missile() {
        if (curmis > 0) {
            getWorld().addObject(new Missile(), this.getX(), this.getY()-50);
            // Credit: Pixabay
            Greenfoot.playSound("sounds/missile.wav");
            curmis--;
        }
    }
    
    
    // AUTOSHOOT ZONE
    // Credit: ChatGPT + Claude
    private Enemy getClosestEnemy()
    {
        List<Enemy> enemies = getWorld().getObjects(Enemy.class);
    
        Enemy closest = null;
        double closestDistance = Double.MAX_VALUE;
    
        for (Enemy e : enemies)
        {
            double dx = e.getX() - getX();
            double dy = e.getY() - getY();
            double distance = Math.sqrt(dx * dx + dy * dy);
    
            if (distance < closestDistance)
            {
                closestDistance = distance;
                closest = e;
            }
        }
    
        return closest;
    }
    
    private void maintainHomingBullets()
    {
        List<Enemy> enemies = getWorld().getObjects(Enemy.class);
        if (enemies.isEmpty()) return;
        
        List<Bullet> allBullets = getWorld().getObjects(Bullet.class);
        
        for (Enemy enemy : enemies)
        {
            // Count how many homing bullets are already targeting this enemy
            int count = 0;
            for (Bullet b : allBullets)
            {
                if (b.isHoming() && b.getTarget() == enemy) count++;
            }
            
            // Spawn one replacement bullet per act until back to 5
            if (count < 5)
            {
                Greenfoot.playSound("sounds/playerGun.wav");
                getWorld().addObject(
                    new Bullet(5, -90, true, 40, enemy),
                    getX() + (int)(Math.random() * 60 - 30), // slight random spread
                    getY() - 50
                );
            }
        }
    }
    
    //AUTOSHOOT ZONE

    
    public void act() {    
        
        
        if (hp <= 0) {
            death();
            return;
        }
        
        // Autoshoot check
        if (inssht) maintainHomingBullets();
        
        // Check for inputs
        controls();
        
        // Reload handling
        if (reloading && !GameWorld.bullReload.coolingDown) {
            bullets = MAX_BULLETS;
            reloading = false;
        }
        
        // Laser off if energy if out
        if (energy <= 0 && laserIsOn) {
            laserOff();
        }
        
        // Decrease energy when laser on
        if (laserIsOn) {
            energy-=30;
        }
        
    }
    
    // Death handler
    public void death() {
        // Create explosion and then remove object to avoid is null errors
        Explosion ex = new Explosion(this, true);
        getWorld().addObject(ex, getX(), getY());
        getWorld().removeObject(this);
    }
    
    
    // Input handling
    private void controls() {
        
        // Switch bullet CD based on boost on/off
        bulletCD = (boost) ? BOOST_BULLET_CD : BULLET_CD;
        
        // Basic movements
        if (Greenfoot.isKeyDown("a")) {
            this.setLocation(this.getX()-10, this.getY());
        } else if (Greenfoot.isKeyDown("d")) {
            this.setLocation(this.getX()+10, this.getY());
        }
        // Shoot
        if (Greenfoot.isKeyDown("space")) {
            if (currentCD == 0) {
                shoot();
                currentCD = bulletCD;
            } else {
                currentCD--;
            }
        }
        
        
        
        String key = Greenfoot.getKey();
        if (key != null){
            // Toggle boost (two times faster bullets)
            if (key.equals("b")){
                boost = !boost;
            }
            if (key.equals("n")) {
                // Toggle laser
                if (laserIsOn) {laserOff();} else {laserOn();}
            }
            if (key.equals("m")) {
                // Launch missile
                missile();
            }
            // Easter Egg: Insane Gun
            if (key.equals("e") && Greenfoot.isKeyDown("q") && Greenfoot.isKeyDown("w")) {
                inssht = !inssht;
            }
        }
    }
    
    // Damage handling
    public void damage(int dmg) {
        hp-=dmg;
    }
}