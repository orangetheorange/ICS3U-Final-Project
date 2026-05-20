import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Player here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Player extends Actor
{
    /**
     * Act - do whatever the Player wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    
    private static final int MAX_BULLETS = 300;
    private static final int BULLET_CD = 10;
    private static final int BOOST_BULLET_CD = 5;
    
    private String mode = "bullet";
    private int bullets;
    private double bulletCD = BULLET_CD;
    private double currentCD = 0;
    public boolean boost = false;
    private boolean reloading = false;
    
    public Player() {
        bullets = MAX_BULLETS;
    }
    
    
    public int getBullets() {
        return bullets;
    }
    
    public int getMaxBullets() {
        return MAX_BULLETS;
    }
    
    
    public void shoot() {
        switch (mode) {
            case "bullet":
                if (bullets >= 2) {
                    getWorld().addObject(new Bullet(1, -90), this.getX()-35, this.getY()-50);
                    getWorld().addObject(new Bullet(1, -90), this.getX()+35, this.getY()-50);
                    bullets -= 2;
                } else {
                    if (!reloading) {
                        reloading = true;
                        MyWorld.bullReload.trigger();
                    }
                }
        }
    }
    
    public void act() {
        controls();
        if (reloading && !MyWorld.bullReload.coolingDown) {
            bullets = MAX_BULLETS;
            reloading = false;
        }
    }
    
    
    public void turretShoot() {
        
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
        }
    }
}