import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class explosion here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Explosion extends Actor
{
    private int lasting = 100;
    private Actor target;
    private boolean go;
    /**
     * Act - do whatever the explosion wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    
    public Explosion(Actor t, boolean p) {
        target = t;
        Greenfoot.playSound("sounds/explosion.wav");
        go = p;
        if (go) {
            lasting = 200;
            
        }
    }
    

    public void act()
    {
        if (lasting == 0) {
            getWorld().removeObject(this);
            if (go) {
                Greenfoot.setWorld(new GameOver(GameWorld.getScore(), GameWorld.getTimeBonus()));
            }
        } else {
            lasting--;
            
        }
    }
}
