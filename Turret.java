import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Turret here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Turret extends SuperSmoothMover
{
    /**
     * Act - do whatever the Turret wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    
    private Enemy enemy;
    private Player player;
    
    public Turret(Enemy e, Player p) {
        enemy = e;
        player = p;
    }
    
    public void death() {
        getWorld().removeObject(this);
    }
    
    
    public void act()
    {
        
        if (player == null || player.getWorld() == null)
        {
            return;
        }
        setLocation(enemy.getX(), enemy.getY());
        
        if (player != null && enemy != null) {
            turnTowards(player);
        }
    }
}
