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
    private double enemyCD = 5.0;
    private double currEnemyCD;
    private Player player = new Player();
    private SuperStatBar bulletBar, hpBar, energyBar;
    private SuperTextBox scores, ctrls, misUI;
    private static GreenfootSound bgm;

    public static CooldownBox bullReload = new CooldownBox(4, new GreenfootImage("reload.png"));
    
    // Background image: https://www.wallpaperflare.com/search?wallpaper=star+citizen
    
    
    public GameWorld()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(1000, 700, 1); 
        GreenfootImage bgi = new GreenfootImage("background.jpg");
        bgi.scale(getWidth(), getHeight());
        setBackground(bgi);
        setPaintOrder(SuperTextBox.class, SuperStatBar.class, CooldownBox.class, Turret.class, Enemy.class, Player.class, EnemyBullet.class, Bullet.class, Missile.class);            
        currEnemyCD = 0;
        kills = 0;
        timeBonus = 0;
        
        // BGM: Helldivers 2 Main Theme - "A Cup Of Liber-Tea"
        bgm = new GreenfootSound ("gameworld.mp3");
        
        bulletBar = new SuperStatBar(player.getMaxBullets(), player.getBullets(), null, 200, 20, 0, Color.YELLOW, Color.GRAY);
        hpBar = new SuperStatBar(player.getMaxHp(), player.getHp(), null, 200, 20, 0, Color.RED, Color.GRAY);
        energyBar = new SuperStatBar(player.getMaxEnergy(), player.getEnergy(), null, 200, 20, 0, Color.GREEN, Color.GRAY);
    
        // Initialize UI
        if (UI) {
            addObject(bulletBar, 180, 50);
            addObject(hpBar, 180, 20);
            addObject(energyBar, 180, 80);
            showText("Ammo: ", 40, 50);
            showText("HP: ", 40, 20);
            showText("Energy: ", 40, 80);
            addObject(bullReload, 70, 650);
            scores = new SuperTextBox("Score: " + kills, new Font("Arial", 20), 200);
            misUI = new SuperTextBox("Missiles left: " + player.getCurMis() + "/24", new Font("Arial", 20), 200);
            
            ctrls = new SuperTextBox(new String [] {"Shoot: SPACE", "Boost Toggle: B", "Laser Toggle: N"}, new Font("Arial", 20), 200);
            
            addObject(scores, 850, 30);
            addObject(ctrls, 850, 100);
            addObject(misUI, 850, 170);
            
        }

        addObject(player, getWidth()/2, 600);
        bgm.playLoop();
    }
    
    public void act() {
        refresh();
        spawnEnemy();
        
    }
    
    public void started () {
        bgm.playLoop();
    }
    
    public void stopped (){
        bgm.pause();
    }
    
    public static void stopBgm() {
        bgm.pause();
    }
    
    public static void playMusic() {
        bgm.playLoop();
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
            scores.update("Score: " + kills);
            misUI.update("Missiles left: " + player.getCurMis() + "/24");
            bulletBar.update(player.getBullets());
            hpBar.update(player.getHp());
            energyBar.update(player.getEnergy());
        }
    }
    
    private void spawnEnemy() {
        if (currEnemyCD == 0) {
            for (int i = 0; i < ((!player.isIns()) ? ((int) (Math.random() * 3) + 1) : 8); i++) {
                addObject(new Fighter(player), 100 + (int) (800 * Math.random()), -50);
            }
            enemyCD = (!player.isIns()) ? ((int) (Math.random() * 3)) + 2 - Math.min(timeBonus/10000, 2) : 0.05;
            currEnemyCD = enemyCD * 60;
        } else {
            currEnemyCD--;
        }
    }
}
