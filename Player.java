import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.List;

/**
 * Write a description of class Player here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Player extends SuperSmoothMover
{
    /**
     * Act - do whatever the Player wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    
    private static final int MAX_BULLETS = 300;
    private static final int BULLET_CD = 6;
    private static final int BOOST_BULLET_CD = 3;
    private static final int MAX_HP = 1000;
    private static final int MAX_ENERGY = 3000;
    private boolean dead = false;

    private Laser laser = new Laser(this);
    private boolean inssht = false;
    private int energy;
    private int hp;    
    private int bullets;
    private double bulletCD = BULLET_CD;
    private double currentCD = 0;
    private boolean boost = false;
    private boolean reloading = false;
    private boolean laserIsOn = false;
    
    public Player() {
        bullets = MAX_BULLETS;
        hp = MAX_HP;
        energy = 0;
    }
    
    public boolean isIns() {
        return inssht;
    }
    
    public void addEnergy(int en) {
        energy += en;
        if (energy > MAX_ENERGY) {
        energy = MAX_ENERGY;
        }    
    }
    
    public int getEnergy() {
        return energy;
    }
    
    public int getMaxEnergy() {
        return MAX_ENERGY;
    }
    
    
    public int getBullets() {
        return bullets;
    }
    
    public int getMaxBullets() {
        return MAX_BULLETS;
    }
    
    public void laserOn() {
        if (energy >= 300) {
            Greenfoot.playSound("sounds/laser.wav");
            getWorld().addObject(laser, getX(), getY()-520);
            laserIsOn = true;
        }
    }
    
    public void laserOff() {
        getWorld().removeObject(laser);
        laserIsOn = false;

    }
    
    
    private void shoot() {
        if (bullets >= 2) {
            Greenfoot.playSound("sounds/playerGun.wav");
            getWorld().addObject(new Bullet(2, -90), this.getX()-35, this.getY()-50);
            getWorld().addObject(new Bullet(2, -90), this.getX()+35, this.getY()-50);
            bullets -= 2;
        } else {
            if (!reloading) {
                reloading = true;
                GameWorld.bullReload.trigger();
            }
        }
    }
    
    private void missile() {
        getWorld().addObject(new Missile(), this.getX(), this.getY()-50);
        Greenfoot.playSound("sounds/missile.wav");
    }
    
    
    // AUTOSHOOT ZONE

        
    private EnemyFighter getClosestEnemy()
    {
        List<EnemyFighter> enemies = getWorld().getObjects(EnemyFighter.class);
    
        EnemyFighter closest = null;
        double closestDistance = Double.MAX_VALUE;
    
        for (EnemyFighter e : enemies)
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
        List<EnemyFighter> enemies = getWorld().getObjects(EnemyFighter.class);
        if (enemies.isEmpty()) return;
        
        List<Bullet> allBullets = getWorld().getObjects(Bullet.class);
        
        for (EnemyFighter enemy : enemies)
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
        
        if (inssht) maintainHomingBullets();
        
        controls();
        if (reloading && !GameWorld.bullReload.coolingDown) {
            bullets = MAX_BULLETS;
            reloading = false;
        }
        if (hp <= 0) {
            death();
        }
        
        if (energy <= 0 && laserIsOn) {
            laserOff();
        }
        if (laserIsOn) {
            energy-=30;
        }
        
    }
    
    public void death() {
        Explosion ex = new Explosion(this, true);
        getWorld().addObject(ex, getX(), getY());
        getWorld().removeObject(this);
        
    }
    
    public int getHp() {
        return hp;
    }
    
    public int getMaxHp() {
        return MAX_HP;
    }
    
    private void controls() {
        
        bulletCD = (boost) ? BOOST_BULLET_CD : BULLET_CD;
        
        // Basic movements
        if (Greenfoot.isKeyDown("a")) {
            this.setLocation(this.getX()-10, this.getY());
        } else if (Greenfoot.isKeyDown("d")) {
            this.setLocation(this.getX()+10, this.getY());
        }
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
            if (key.equals("b")){
                boost = !boost;
            }
            if (key.equals("n")) {
                if (laserIsOn) {laserOff();} else {laserOn();}
            }
            if (key.equals("m")) {
                missile();
            }
            // Easter Egg: Insane Gun
            if (key.equals("e") && Greenfoot.isKeyDown("q") && Greenfoot.isKeyDown("w")) {
                inssht = !inssht;
            }
        }
    }
    
    public void damage(int dmg) {
        hp-=dmg;
    }
}