package game;

public class Monster {
    // INSTANCE VARIABLES (properties)
    private int health;
    private double damage;
    private int speed;
    private String special; 
    private Game game; 
    private Item itemStolen; 
    private int turnsUntilSteal = 3;
    private Item stolenItem = null;

    // CONSTRUCTOR
    public Monster(Game game){
        this.game = game; 
        // randomly generate health, damage, speed
        health = (int)(Math.random() * 80 + 1) + 20;
        
        damage = (Math.random() * 21) + 10;
        // speed: random 1-10
        speed = (int)(Math.random() * 10) + 1;
        // by default, the monster doesn't have a special move
        special = "";
    }
    // OVERLOADED CONSTRUCTOR
    public Monster(Game game, String special){
        this(game);
        this.special = special;
        if(special.equals("pfundstein")) {
            game.getGUI().displayMessage("Keep leading... to your DOOM!");
        }
    }
    
    // ACCESSOR METHODS
    public int health() { return this.health; }

    public double damage() { 
        if(special.equals("pfundstein")) {
            game.getGUI().displayMessage("INFRACTION!");
            return Math.round((damage * 1.25) * 100.0 / 100.0); 
        }
        else if(special.equals("Dobby")){
            game.getGUI().displayMessage("Do you have a sock for Dobby?");
            return Math.round((damage / 2) * 100.0 / 100.0); 
        }
        return Math.round(damage * 100.0) / 100.0; }
    
    public int speed() { return speed; }
    public String special() { return this.special; }

    // MUTATOR METHODS
    public void takeDamage(int dmg){
        health -= damage; 

         if (health <= 0 && stolenItem != null) {
        game.returnStolenItem(stolenItem);
        stolenItem = null;
        game.getGUI().displayMessage("Dobby returned your stolen item!");
    }
}
    }
    public void heal(int heal){health += heal; }
    
    public void playerTurnPassed() {
    if (!special.equals("Dobby") || health <= 0 || stolenItem != null) {
        return;
    }

    turnsUntilSteal--;

    if (turnsUntilSteal <= 0) {
        stolenItem = game.stealItem();
        turnsUntilSteal = 3;

        if (stolenItem != null) {
            game.getGUI().displayMessage("Dobby stole an item!");
        }
    }
}

    // UTILITY METHODS
    public void heal(Monster friend, int heal){
        friend.heal(heal); 
    }

    public void enrage(){
        game.getGUI().displayMessage("Let's go crazy!");
        for(Monster m : game.getMonsters()){
            m.twoFast2furious();
        }
    }

    // berserker mode
    public void twoFast2furious(){
        // lowers health to 25%, not less than 5
        health /= 4; 
        if(health <5) health = 5; 

        // damage and speed increase by 4x
        damage *= 4; 
        speed *= 4; 

        // can we post a message?
        game.getGUI().displayMessage("WRARR!"); 
    }
}