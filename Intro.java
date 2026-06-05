import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Intro here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */


public class Intro extends World
{
    private SuperTextBox story, startButton;
    
    
    // CHATGPT generated intro paragraph:
    String[] introStory = {
    "EARTH DEFENSE COMMAND",
    "",
    "The outer colonies have fallen and the fleet has suffered",
    "catastrophic losses across every front.",
    "",
    "Enemy forces continue to emerge in overwhelming numbers,",
    "showing no signs of slowing their advance.",
    "",
    "You are assigned to an experimental interceptor operating",
    "independently behind the collapsing defensive lines.",
    "",
    "No reinforcements are available.",
    "No extraction has been planned.",
    "",
    "Your mission is to engage hostile forces and inflict",
    "maximum casualties for as long as combat operations permit.",
    "",
    "The outcome of this war has already been decided.",
    "What remains is how much the enemy will pay for victory."
};

    /**
     * Constructor for objects of class Intro.
     * 
     */
    public Intro()
    {    
        // initialize background
        super(1000, 700, 1);
        GreenfootImage bgi = new GreenfootImage("intro.png");
        bgi.scale(getWidth(), getHeight());
        setBackground(bgi);
        
        story = new SuperTextBox(introStory,
                                       new Font ("Comic Sans MS", false, true, 20),
                                       800);
        addObject (story, 500, 300);
        story.toggleCentered();
        
        startButton = new SuperTextBox("Start Game",
                                       new Font ("Comic Sans MS", false, true, 24),
                                       200);
        addObject (startButton, 500, 600);
        startButton.toggleCentered();
    }
    
    public void act (){
        // mouseClicked(startButton) — true ONLY on the frame the user
        // clicked the start button. Switch to GameWorld when that happens.
        if (Greenfoot.mouseClicked(startButton)){
            MainMenu.pauseMusic();
            Greenfoot.setWorld (new GameWorld());
        }
    }
}
