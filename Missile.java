import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.List;

/**
 * Write a description of class missile here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Missile extends SuperSmoothMover
{
    private int speed = 20;
    private int damage = 300;
    
    
    public Missile() {
        setRotation(-90);
    }
    
    // AI GENERATED - FIND CLOSEST ENEMY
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
    // CREDIT: CHATGPT
    
    
    /**
     * Act - do whatever the missile wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
        
        // AI GENERATED - LIMIT TURN SPEED TOWARDS
        EnemyFighter target = getClosestEnemy();

        
        if (target != null)
        {
            int desiredAngle = (int) Math.toDegrees(
                Math.atan2(target.getY() - getY(),
                           target.getX() - getX())
            );
        
            int currentAngle = getRotation();
        
            int difference = desiredAngle - currentAngle;
        
            // Normalize to -180 to 180
            while (difference > 180) difference -= 360;
            while (difference < -180) difference += 360;
        
            int maxTurn = 2;
        
            if (Math.abs(difference) <= maxTurn)
            {
                setRotation(desiredAngle);
            }
            else if (difference > 0)
            {
                turn(maxTurn);
            }
            else
            {
                turn(-maxTurn);
            }
        }
        
        // CREDITS: CHATGPT
        
        EnemyFighter e = (EnemyFighter)getOneIntersectingObject(EnemyFighter.class);
        if (e != null) {
            e.damage(damage);
            getWorld().removeObject(this);
            GameWorld.addScore(50);
            return;
        }
        
        move(speed);
        if (isAtEdge()) {
            getWorld().removeObject(this);
            GameWorld.addScore(-5);
        }
    }
}
