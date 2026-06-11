package fr.rpgcore.Combat;

public class HealthComponent {
    private double health;
    private double maxHealth;
    private double defense;

    public HealthComponent(double maxHealth, double defense) {
        this.health = maxHealth;
        this.maxHealth = maxHealth;
        this.defense = defense;
    }


    public double getHealth() {
        return health;
    }

    public void setHealth(double health) {
        this.health = health;
    }

    public double getMaxHealth() {
        return maxHealth;
    }

    public void setMaxHealth(double maxHealth) {
        this.maxHealth = maxHealth;
    }


    public double getDefense() {
        return defense;
    }

    public void setDefense(double defense) {
        this.defense = defense;
    }

    public void damage(double amount) { // COUNT THE DEFENSE
        double damage_reduction = defense / (defense + 100);
        double final_damage = amount * (1 - damage_reduction);
        health -= final_damage;
    }

    public void heal(double amount) { // DOESN'T COUNT THE DEFENSE
        if(amount + health > maxHealth) {
            health = maxHealth;
        } else {
            health += amount;
        }
    }
}
