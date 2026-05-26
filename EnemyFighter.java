import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class EnemyFighter here.
 * 
 * @author (your name)
 * @version (a version number or a date)
 */
public class EnemyFighter extends SuperSmoothMover
{
    private int MAX_HP = 10;
    private final int speed = 4;
    private int hp;

    private boolean UI = GameWorld.enableUI();
    SuperStatBar hpBar;

    private int bulletCD = 50;
    private int currBulletCD;

    GameWorld world;
    Player player;

    public EnemyFighter()
    {
        hp = MAX_HP;
        currBulletCD = 0;

        setRotation(90);

        hpBar = new SuperStatBar(hp, MAX_HP, this, 50, 5, 10,
                Color.GREEN, Color.GRAY);
    }

    public void addedToWorld(World w)
    {
        world = (GameWorld) getWorld();
        player = world.getPlayer();

        if (UI)
        {
            w.addObject(hpBar, getX(), getY());
        }
    }

    /**
     * Act - do whatever the EnemyFighter wants to do.
     * This method is called whenever the 'Act' or 'Run' button gets pressed.
     */
    public void act()
    {
        if (getY() < getWorld().getHeight() / 4)
        {
            move(speed);
        }
        else
        {
            turnTowards(player.getX(), player.getY());
            shoot();
        }

        hpBar.update(hp);

        if (hp <= 0)
        {
            GameWorld.addScore(200);
            getWorld().removeObject(this);
        }
    }

    public void shoot()
    {
        if (currBulletCD == 0)
        {
            getWorld().addObject(new EnemyBullet(5, getRotation()), getX(), getY());
            Greenfoot.playSound("sounds/enemyGun.wav");
            currBulletCD = bulletCD;
        }
        else
        {
            currBulletCD--;
        }
    }

    public void damage(int dmg)
    {
        hp -= dmg;
    }
}