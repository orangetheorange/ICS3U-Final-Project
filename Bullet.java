import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Bullet here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Bullet extends Actor
{
    /**
     * Act - do whatever the Bullet wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    private int speed;
    private int damage;
    
    // Constructor for bullet
    public Bullet(int dmg, int angle) {
        speed = 20;
        damage = dmg;
        setRotation(angle);
    }
    
    public void act()
    {
        move(speed);
        
        EnemyFighter e = (EnemyFighter)getOneIntersectingObject(EnemyFighter.class);
        if (e != null) {
            e.damage(damage);
            getWorld().removeObject(this);
            GameWorld.addScore(10);
            return;
        }
        
        if (isAtEdge()) {
            getWorld().removeObject(this);
            GameWorld.addScore(-2);
        }
    }
}
