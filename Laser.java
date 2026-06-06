import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class laser here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Laser extends SuperSmoothMover
{
    /**
     * Act - do whatever the laser wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    private Actor a;
    private static int DMG_INTERV = 1;
    private int currInterv;
    
    public Laser(Actor actor) {
        setRotation(90);
        a = actor;
        currInterv = DMG_INTERV;
    }
    
    public void act()
    {
        
        // From chatgpt: Check if object belongs to a certain class
        if (a instanceof Player) {
            setLocation(a.getX(), a.getY() - 520);
            if (currInterv == 0) {
                Enemy e = (Enemy)getOneIntersectingObject(Enemy.class);
                if (e != null) {
                    e.damage(2);
                }
                currInterv = DMG_INTERV;
            } else {
                currInterv--;
            }
        } else if (a instanceof Enemy) {
            setLocation(a.getX(), a.getY() + 520);
            if (currInterv == 0) {
                Player p = (Player)getOneIntersectingObject(Player.class);
                if (p != null) {
                    p.damage(2);
                }
                currInterv = DMG_INTERV;
            } else {
                currInterv--;
            }
        }
        
        
    }
}
