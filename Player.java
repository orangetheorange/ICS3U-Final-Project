import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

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
    
    private static final int MAX_BULLETS = 200;
    private static final int BULLET_CD = 10;
    private static final int BOOST_BULLET_CD = 5;
    private static final int MAX_HP = 300;
    private static final int MAX_ENERGY = 2000;

    private Laser laser = new Laser(this);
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
    }
    
    
    public int getBullets() {
        return bullets;
    }
    
    public int getMaxBullets() {
        return MAX_BULLETS;
    }
    
    public void laserOn() {
        getWorld().addObject(laser, getX(), getY()-520);
        laserIsOn = true;
    }
    
    public void laserOff() {
        getWorld().removeObject(laser);
        laserIsOn = false;

    }
    
    
    public void shoot() {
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
    
    public void act() {
        controls();
        if (reloading && !GameWorld.bullReload.coolingDown) {
            bullets = MAX_BULLETS;
            reloading = false;
        }
        if (hp <= 0) {
            death();
        }
    }
    
    public void death() {
        Greenfoot.setWorld(new GameOver(GameWorld.getScore(), GameWorld.getTimeBonus()));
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
        }
    }
    
    public void damage(int dmg) {
        hp-=dmg;
    }
}