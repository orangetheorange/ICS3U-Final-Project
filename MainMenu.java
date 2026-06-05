import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class MainMenu here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class MainMenu extends World
{

    private SuperTextBox startButton;
    private static GreenfootSound bgm;
    /**
     * Constructor for objects of class MainMenu.
     * 
     */
    public MainMenu()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(1000, 700, 1);
        GreenfootImage bgi = new GreenfootImage("menu.png");
        bgi.scale(getWidth(), getHeight());
        setBackground(bgi);
        
        // Create BGM music
        
        // Credits: Johan Söderqvist - Under No Flag
        bgm = new GreenfootSound ("mainmenu.mp3");
        
        // Create start button in the middle
        startButton = new SuperTextBox("Start Game",
                                       new Font ("Comic Sans MS", false, true, 24),
                                       200);
        addObject (startButton, 500, 400);
        startButton.toggleCentered();
    }
    
    // Following borrowed from 45 minutes shooter V4:
    /**
     * started() — runs when the user clicks "Run" in Greenfoot. Begins
     * the background music.
     */
    
    public void started () {
        bgm.playLoop();
    }

    /**
     * stopped() — runs when the user clicks "Pause". We pause the music
     * so it doesn't keep playing through a paused game.
     */
    public void stopped (){
        bgm.pause();
    }

    /**
     * Static music controls — let other Worlds (specifically GameWorld)
     * pause/resume this BGM without needing a reference to a StartWorld.
     */
    public static void pauseMusic(){
        bgm.pause();
    }

    public static void resumeMusic(){
        bgm.playLoop();
    }

    /**
     * act() — runs every frame while the title screen is up. We just watch
     * for the user to click the Start button.
     */
    public void act (){
        // mouseClicked(startButton) — true ONLY on the frame the user
        // clicked the start button. Switch to GameWorld when that happens.
        if (Greenfoot.mouseClicked(startButton)){
            Greenfoot.setWorld (new Intro());
        }
    }
}
