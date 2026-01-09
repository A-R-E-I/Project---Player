package javaPack;

public class player 
{
    private static int numPlayers = 0;
    private int x;
    private int y;
    private int z;
    private int direction;
    private int hp;
    private String name;
    
    public player()
    {
        numPlayers = numPlayers + 1;
        x = 0;
        y = 0;
        z = 0;
        hp = 20;
        direction = 1;
        name = "P" + numPlayers;
    }
    
    public player(String name, int x, int y, int z)
    {
        numPlayers = numPlayers + 1;
        this.name = name;
        this.x = x;
        this.y = y;
        this.z = z;
        hp = 20;
        direction = 1;
    }
    
    public player(String name, int x, int y, int z, int health, int direction)
    {
        numPlayers = numPlayers + 1;
        this.name = name;
        this.x = x;
        this.y = y;
        this.z = z;
        if (health < 0) 
        {	
        	hp = 0;
        }
        else 
        {
        	hp = health;
        }
        
        if (direction < 1 || direction > 6) 
        {	
        	this.direction = 1;
        }
        else 
        {
        	this.direction = direction;
        }
    }
    
    public static int getNumPlayers() 
    {
    	return numPlayers;
    }
    
    public String getName() 
    {
    	return name;
    }
    
    public int getX() 
    {
    	return x;
    }
    
    public int getY() 
    {
    	return y;
    }
    
    public int getZ() 
    {
    	return z;
    }
    
    public int getHp() 
    {
    	return hp;
    }
    
    public int getDirection() 
    {
    	return direction;
    }
    
    public String toString() 
    {
    	return "Name: " + name + "\nHealth: " + hp + "\nCoordinates: X " + x + " Y " + y + " Z " + z + "\nDirection: " + direction;
    }
    
    public void setHp(int hp)
    {
        if (hp < 0) 
        {	
        	this.hp = 0;
        }
        else 
        {
        	this.hp = hp;
        }
    }
    
    public void setDirection(int direction)
    {
        if (direction >= 1 && direction <= 6)
        {
            this.direction = direction;
        }
    }
    public void move(int direction, int units)
    {
        switch (direction)
        {
            case 1: 
            {
            	y = y + units; 
            	break;
            }
            case 2: 
            {
            	y = y - units; 
            	break;
            }
            case 3: 
            {
            	z = z + units; 
            	break;
            }
            case 4: 
            {
            	z = z - units; 
            	break;
            }
            case 5: 
            {
            	x = x + units; 
            	break;
            }
            case 6: 
            {
            	x = x - units; 
            	break;
            }
        }
    }
    
    public void teleport(int x, int y, int z) 
    {
    	this.x = x; this.y = y; this.z = z;
    }
    
    public void teleport(player player) 
    {
    	x = player.x; y = player.y; z = player.z;
    }
    
    public void attack(player player, int damage)
    {
        player.hp = player.hp - damage;
        if (player.hp < 0) player.hp = 0;
        {
        	hp = hp + (damage / 2);
        }
    }
    
    public double getDistance(int x, int y, int z) 
    {
    	return Math.round(Math.sqrt((this.x - x) * (this.x - x) + (this.y - y) * (this.y - y) + (this.z - z) * (this.z - z)));
    }
    
    public double getDistance(player player) 
    {
    	return Math.round(Math.sqrt((x - player.x) * (x - player.x) + (y - player.y) * (y - player.y) + (z - player.z) * (z - player.z)));
    }
}