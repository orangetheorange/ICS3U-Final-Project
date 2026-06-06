import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.List;

/**
 * Write a description of class Bullet here.
 * 
 * @Or4ngy (your name) 
 * @0.9a (a version number or a date)
 */
public class Bullet extends SuperSmoothMover
{
    /**
     * Act - do whatever the Bullet wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    
    // instance vars
    private int speed;
    private int damage;
    private boolean ins;
    private Enemy enemy;
    
    // Constructor for bullet
    public Bullet(int dmg, int angle) {
        speed = 20;
        damage = dmg;
        // Initialize rotation to face up
        setRotation(angle);
    }
    
    // Constructor for insane shooting
    public Bullet(int dmg, int angle, boolean insane, int spd, Enemy e) {
        speed = spd;
        damage = dmg;
        setRotation(angle);
        ins = insane;
        // Setup for autotrack
        enemy = e;
    }

    
    public void act()
    {
        
        // Move to its rotation
        move(speed);
        
        // AUTOSHOOT ZONE
        // CREDIT: ChatGPT + Claude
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
        // AUTOSHOOT ZONE    

        
        // From 45 Minutes Shooter
        // Check if an enemy is intersecting
        Enemy e = (Enemy) getOneIntersectingObject(Enemy.class);
        if (e != null) {
            // Cause damage, then remove self and gain score
            e.damage(damage);
            getWorld().removeObject(this);
            GameWorld.addScore(10);
            return;
        }
        
        // Remove itself and gain penalty if at edge
        if (isAtEdge()) {
            getWorld().removeObject(this);
            GameWorld.addScore(-5);
        }
            
            
    }
    
    // AUTOSHOOT ZONE
    public boolean isHoming()
    {
        return ins;
    }
    public Enemy getTarget()
    {
        return enemy;
    }
    // AUTOSHOOT ZONE
}
