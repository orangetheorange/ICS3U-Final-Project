import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class GameOver here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class GameOver extends World
{
    
    private SuperTextBox backToMenu;
    private static GreenfootSound bgm;

    /**
     * Constructor for objects of class GameOver.
     * 
     */
    public GameOver(int score, int timeBonus)
    {    
        
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(1000, 700, 1);
        GreenfootImage bgi = new GreenfootImage("gameover.png");
        bgi.scale(getWidth(), getHeight());
        setBackground(bgi);
        
        // CREDIT: Keiichi Okabe - Weight of the World/English Version from NieR Automata 
        bgm = new GreenfootSound ("gameworld.mp3");
        
        backToMenu = new SuperTextBox("Go Back To Main Menu",
                                       new Font ("Comic Sans MS", false, true, 20),
                                       400);
        addObject (backToMenu, 500, 600);
        backToMenu.toggleCentered();
        
        
        showText("Score: " + score, getWidth()/2, 450);
        showText("+ Survival Time Bonus: " + timeBonus, getWidth()/2, 490);
        GreenfootImage bg = getBackground();

        bg.setFont(new Font(true, false, 48));
        bg.setColor(Color.WHITE);
        bg.drawString("Final Score: " + (score + timeBonus),
                      getWidth()/2 - 200, 550);
                      
        GameWorld.stopBgm();
        bgm.playLoop();
    }
    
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
    
    public void act (){
        // mouseClicked(startButton) — true ONLY on the frame the user
        // clicked the start button. Switch to GameWorld when that happens.
        if (Greenfoot.mouseClicked(backToMenu)){
            bgm.pause();
            Greenfoot.setWorld (new MainMenu());
            MainMenu.resumeMusic();
        }
    }
}
