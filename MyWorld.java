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
    
    // Background image: https://www.wallpaperflare.com/search?wallpaper=star+citizen
    
    public MyWorld()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(1200, 600, 1); 
        GreenfootImage bgi = new GreenfootImage("background.jpg");
        bgi.scale(getWidth(), getHeight());
        setBackground(bgi);
        
        addObject(new Player(), getWidth()/2, 500);
    }
}
