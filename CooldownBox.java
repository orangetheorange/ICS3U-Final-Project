import greenfoot.*;

public class CooldownBox extends utils
{
    private int timer;
    private GreenfootImage img;
    private int curr;
    public static boolean coolingDown;
    private GreenfootImage frame;
    
    // Constructor without a custom size
    public CooldownBox(int sec, GreenfootImage image) {
        timer = sec * 60;
        image.scale(80, 80);
        img = image;
        frame = new GreenfootImage(img);
        frame.setColor(Color.WHITE);
        frame.drawRect(0, 0, frame.getWidth() - 1, frame.getHeight() - 1);
        setImage(frame);
    }
    
    
    // Constructor with indicated size
    public CooldownBox(int sec, GreenfootImage image, int size) {
        timer = sec;
        image.scale(size, size);
        img = image;
        
        frame.setColor(Color.WHITE);
        frame.drawRect(0, 0, frame.getWidth() - 1, frame.getHeight() - 1);
        setImage(frame);
    }
    
    public void act() {
        update();
    }

    
    // AI GENERATED - ANIMATION PROGRAM
    
    // START cooldown
    public void trigger()
    {
        curr = timer;
        coolingDown = true;
    }

    // UPDATE animation
    public void update()
    {
        // ALWAYS create a fresh frame
        frame = new GreenfootImage(img);
    
        if (!coolingDown)
        {
            // draw border even when ready
            frame.setColor(Color.WHITE);
            frame.drawRect(0, 0, frame.getWidth() - 1, frame.getHeight() - 1);
    
            setImage(frame);
            return;
        }
    
        curr--;
    
        if (curr <= 0)
        {
            curr = 0;
            coolingDown = false;
    
            frame.setColor(Color.WHITE);
            frame.drawRect(0, 0, frame.getWidth() - 1, frame.getHeight() - 1);
    
            setImage(frame);
            return;
        }
    
        double percent = (double) curr / timer;
    
        int overlayHeight = (int)(frame.getHeight() * percent);
    
        frame.setColor(new Color(40, 40, 40, 180));
    
        frame.fillRect(
            0,
            0,
            frame.getWidth(),
            overlayHeight
        );
    
        // draw border LAST so it stays visible
        frame.setColor(Color.WHITE);
        frame.drawRect(0, 0, frame.getWidth() - 1, frame.getHeight() - 1);
    
        setImage(frame);
    }
}