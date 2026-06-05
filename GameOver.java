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
        
        bgm = new GreenfootSound ("gameover.mp3");
        
        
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
    
}
