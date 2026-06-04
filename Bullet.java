import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.List;

/**
 * Write a description of class Bullet here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Bullet extends SuperSmoothMover
{
    /**
     * Act - do whatever the Bullet wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    private int speed;
    private int damage;
    private boolean ins;
    private EnemyFighter enemy;
    
    // Constructor for bullet
    public Bullet(int dmg, int angle) {
        speed = 20;
        damage = dmg;
        setRotation(angle);
    }
    
    public Bullet(int dmg, int angle, boolean insane, int spd, EnemyFighter e) {
        speed = spd;
        damage = dmg;
        setRotation(angle);
        ins = insane;
        enemy = e;
    }

    
    public void act()
    {
        move(speed);
        
        // AUTOSHOOT ZONE
        
        if (ins)
        {
            if (enemy != null)
            {
                if (enemy.getWorld() == null)
                {
                    enemy = null; // enemy is dead, fly straight
                }
                else
                {
                    int desiredAngle = (int) Math.toDegrees(
                        Math.atan2(enemy.getY() - getY(),
                                   enemy.getX() - getX())
                    );
                    
                    int currentAngle = getRotation();
                    int difference = desiredAngle - currentAngle;
                    
                    while (difference > 180) difference -= 360;
                    while (difference < -180) difference += 360;
                    
                    int maxTurn = 10;
                    
                    if (Math.abs(difference) <= maxTurn)
                        setRotation(desiredAngle);
                    else if (difference > 0)
                        turn(maxTurn);
                    else
                        turn(-maxTurn);
                }
            }
        }
        
        EnemyFighter e = (EnemyFighter) getOneIntersectingObject(EnemyFighter.class);
        if (e != null) {
            e.damage(damage);
            getWorld().removeObject(this);
            GameWorld.addScore(10);
            return;
        }
        
        if (isAtEdge()) {
            getWorld().removeObject(this);
            GameWorld.addScore(-5);
        }
            
        // AUTOSHOOT ZONE    
            
    }
    
    // AUTOSHOOT ZONE
    public boolean isHoming()
    {
        return ins;
    }
    public EnemyFighter getTarget()
    {
        return enemy;
    }
    // AUTOSHOOT ZONE
}
