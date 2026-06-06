import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class Fighter extends Enemy
{
    // setup speed and movement
    private final int speed = 4;
    private int currMoveCD;
    private int currPosTar;
    private boolean ready = false;

    // UI
    private boolean UI = GameWorld.enableUI();
    private SuperStatBar hpBar;

    // bullet cooldown system
    private int bulletCD = 5;
    private int currBulletCD;

    // Move only 200 steps after last movement triggered
    private final int MOVE_CD = 200;
    
    // Setup world, player and turret
    private GameWorld world;
    private Player player;
    private Turret tur;

    // Constructor
    public Fighter(Player p)
    {   
        
        // Setup HP and movement
        MAX_HP = 10;
        hp = MAX_HP;
        currMoveCD = MOVE_CD;
        currBulletCD = 0;
        
        setRotation(90);

        currPosTar = (int)(Math.random() * 800) + 100;

        // Setup UI
        hpBar = new SuperStatBar(hp, MAX_HP, this,
                50, 5, 10,
                Color.GREEN, Color.GRAY);
                
        player = p;
    }

    public void addedToWorld(World w)
    {
        // HP bar follows the enemy
        if (UI)
        {
            getWorld().addObject(hpBar, getX(), getY());
        }

        // Create its turret
        tur = new Turret(this, player);
        getWorld().addObject(tur, getX(), getY());
    }

    public void act()
    {
        
        // Move horizontally and shoot only when the fighter moves down to 1/4 of the height
        if (getY() < getWorld().getHeight() / 4)
        {
            move(speed);
        }
        else
        {
            ready = true;
            shoot();
        }

        if (ready)
        {
            // Move CD system
            if (currMoveCD == 0)
            {
                currMoveCD = MOVE_CD;
                // Random x position from 100 to 900 
                currPosTar = (int)(Math.random() * 800) + 100;
            }
            else
            {
                currMoveCD--;
                // SoftMoveTo prevents never reaching exact target x value
                softMoveTo(currPosTar, speed);
            }
        }

        // 1/5 chance of shooting the bullet, prevent constantly shooting the player leaving no gap
        if (Math.random() > 0.8)
        {
            bulletCD = 100;
        }
        else
        {
            bulletCD = 5;
        }

        // Update hp bar
        if (hpBar != null)
        {
            hpBar.update(hp);
        }
    }

    // Shoot method
    private void shoot()
    {
        // Shoot if CD is 0
        if (currBulletCD == 0)
        {
            // Add in bullets
            getWorld().addObject(
                new EnemyBullet(5, tur.getRotation()),
                getX(),
                getY()
            );
            // Credit: Pixabay
            Greenfoot.playSound("sounds/enemyGun.wav");
            // Reset CD
            currBulletCD = bulletCD;
        }
        // Otherwise decrease by 1
        else
        {
            currBulletCD--;
        }
    }
    
    // Add score energy and turret removal
    @Override
    public void die()
    {
        super.die();
        GameWorld.addScore(200);
        player.addEnergy(100);
        tur.death();
    }
}