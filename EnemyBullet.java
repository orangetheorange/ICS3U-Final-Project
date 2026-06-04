import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Bullet here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class EnemyBullet extends SuperSmoothMover
{
    /**
     * Act - do whatever the Bullet wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    private int speed;
    private int damage;
    
    // Constructor for bullet
    public EnemyBullet(int dmg, int angle) {
        speed = 10;
        damage = dmg;
        setRotation(angle);
    }
    
    public void act()
    {
        move(speed);
        
        Player p = (Player)getOneIntersectingObject(Player.class);
        if (p != null) {
            p.damage(damage);
            getWorld().removeObject(this);
            return;
        }
        
        if (isAtEdge()) {
            getWorld().removeObject(this);
        }
    }
}
