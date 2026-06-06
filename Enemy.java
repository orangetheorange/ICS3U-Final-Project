public abstract class Enemy extends SuperSmoothMover
{
    
    // Instance ints
    protected int hp;
    protected int MAX_HP;
    protected int speed;

    // Declare actors
    protected GameWorld world;
    protected Player player;

    // UI
    protected SuperStatBar hpBar;

    // Damage handling
    public void damage(int dmg)
    {
        hp -= dmg;
        // Check for death
        if (hp <= 0)
        {
            die();
        }
    }
    
    // base die methods, need to add in energy, scoring and extras in the subclass
    public void die()
    {
        
        // Create explosion first
        Explosion ex = new Explosion(this, false);
        getWorld().addObject(ex, getX(), getY());

        // Remove HP bar
        if (hpBar != null)
            getWorld().removeObject(hpBar);
        
        // Self destruction
        getWorld().removeObject(this);
    }
}