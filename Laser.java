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
    Player p;
    private static int DMG_INTERV = 1;
    private int currInterv;
    
    public Laser(Player player) {
        setRotation(90);
        p = player;
        currInterv = DMG_INTERV;
    }
    
    public void act()
    {
        setLocation(p.getX(), p.getY() - 520);
        if (currInterv == 0) {
            EnemyFighter e = (EnemyFighter)getOneIntersectingObject(EnemyFighter.class);
            if (e != null) {
                e.damage(2);
            }
            currInterv = DMG_INTERV;
        } else {
            currInterv--;
        }
    }
}
