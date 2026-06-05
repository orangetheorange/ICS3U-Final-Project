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
    private int currMoveCD;
    private int currPosTar;
    private boolean ready = false;

    private boolean UI = GameWorld.enableUI();
    SuperStatBar hpBar;

    private int bulletCD = 5;
    private int currBulletCD;
    
    private final int MOVE_CD = 200;

    GameWorld world;
    Player player;
    private Turret tur;

    public EnemyFighter()
    {
        hp = MAX_HP;
        currMoveCD = MOVE_CD;

        currBulletCD = 0;

        setRotation(90);
        
        currPosTar = (int) (Math.random() * 800) + 100;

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
        
        tur = new Turret(this, player);
        getWorld().addObject(tur, getX(), getY());
        
        
    }

    /**
     * Act - do whatever the EnemyFighter wants to do.
     * This method is called whenever the 'Act' or 'Run' button gets pressed.
     */
    public void act()
    {
        

        
        if (ready) {
            if (currMoveCD == 0) {
                currMoveCD = MOVE_CD;
                currPosTar = (int) (Math.random() * 800) + 100;
            } else {
                currMoveCD--;
                softMoveTo(currPosTar, speed);
    
            }
        }
            
        
        if (Math.random() > 0.8) {
            bulletCD = 100;
        } else {
            bulletCD = 5;
        }
        
        
        if (getY() < getWorld().getHeight() / 4)
        {
            move(speed);
        }
        else
        {
            shoot();
            ready = true;
        }

        hpBar.update(hp);

        if (hp <= 0)
        {
            
            Explosion ex = new Explosion(this, false);
            getWorld().addObject(ex, getX(), getY());
            
            GameWorld.addScore(200);
            tur.death();
            player.addEnergy(100);
            getWorld().removeObject(this);
        }
    }

    public void shoot()
    {
        if (currBulletCD == 0)
        {
            getWorld().addObject(new EnemyBullet(5, tur.getRotation()), getX(), getY());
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