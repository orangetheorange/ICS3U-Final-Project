import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class MyWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class MyWorld extends World
{

    /**
     * Constructor for objects of class MyWorld.
     * 
     */
    
    private boolean UI = true;
    private Player player = new Player();
    private SuperStatBar bulletBar = new SuperStatBar(player.getBullets(), player.getMaxBullets(), null, 120, 20, 0, Color.YELLOW, Color.GRAY);
    public static CooldownBox bullReload = new CooldownBox(10, new GreenfootImage("reload.png"));
    
    // Background image: https://www.wallpaperflare.com/search?wallpaper=star+citizen
    
    public MyWorld()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(1200, 800, 1); 
        GreenfootImage bgi = new GreenfootImage("background.jpg");
        bgi.scale(getWidth(), getHeight());
        setBackground(bgi);
        
        if (UI) {
            addObject(bulletBar, 140, 20);
            showText("Ammo: ", 40, 20);
            addObject(bullReload, 70, 750);
        }

        addObject(player, getWidth()/2, 700);
    }
    
    public void act() {
        bulletBar.update(player.getBullets());
    }
    
}
