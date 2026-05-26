import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class MyWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class GameWorld extends World
{

    /**
     * Constructor for objects of class MyWorld.
     * 
     */
    
    private static boolean UI = true;
    private static int kills;
    private static int timeBonus = 0;
    private int enemyCD = 5;
    private int currEnemyCD;
    private Player player = new Player();
    private SuperStatBar bulletBar = new SuperStatBar(player.getBullets(), player.getMaxBullets(), null, 200, 20, 0, Color.YELLOW, Color.GRAY);
    private SuperStatBar hpBar = new SuperStatBar(player.getHp(), player.getMaxHp(), null, 200, 20, 0, Color.RED, Color.GRAY);
    public static CooldownBox bullReload = new CooldownBox(4, new GreenfootImage("reload.png"));
    
    // Background image: https://www.wallpaperflare.com/search?wallpaper=star+citizen
    
    
    public GameWorld()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(1000, 700, 1); 
        GreenfootImage bgi = new GreenfootImage("background.jpg");
        bgi.scale(getWidth(), getHeight());
        setBackground(bgi);
        setPaintOrder(SuperStatBar.class, CooldownBox.class, EnemyFighter.class, Player.class, EnemyBullet.class, Bullet.class, Missile.class);            
        currEnemyCD = 0;
        kills = 0;
        timeBonus = 0;
        
        if (UI) {
            addObject(bulletBar, 180, 50);
            addObject(hpBar, 180, 20);
            showText("Ammo: ", 40, 50);
            showText("HP: ", 40, 20);
            addObject(bullReload, 70, 650);
        }

        addObject(player, getWidth()/2, 600);
    }
    
    public void act() {
        refresh();
        spawnEnemy();
        
    }
    
    
    public static boolean enableUI() {
        return UI;
    }
    
    public Player getPlayer() {
        return player;
    }
    
    public static void addScore(int score) {
        kills+=score;
    }
    
    public static int getScore() {
        return kills;
    }
    
    public static int getTimeBonus() {
        return timeBonus;
    }
    
    private void refresh() {
        timeBonus++;
        if (UI) {
            showText("Score: " + kills, 900, 20);
            showText("Time Bonus: " + timeBonus, 900, 50);
            bulletBar.update(player.getBullets());
            hpBar.update(player.getHp());
        }
    }
    
    private void spawnEnemy() {
        if (currEnemyCD == 0) {
            for (int i = 0; i < (int) (Math.random() * 3) + 1; i++) {
                addObject(new EnemyFighter(), 100 + (int) (800 * Math.random()), -50);
            }
            enemyCD = ((int) (Math.random() * 3)) + 2;
            currEnemyCD = enemyCD * 60;
        } else {
            currEnemyCD--;
        }
    }
}
