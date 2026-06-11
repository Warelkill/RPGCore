package fr.rpgcore.Statistics;

public class Stats {

    public static Stats ZERO()  {
        return new Stats(0, 0, 0, 0, 0, 0, 0, 0);
    }
    public static Stats HEALTH()  {return new Stats(1, 0, 0, 0, 0, 0, 0, 0);}
    public static Stats STRENGTH()  {return new Stats(0, 1, 0, 0, 0, 0, 0, 0);}
    public static Stats INTELLIGENCE()  {return new Stats(0, 0, 1, 0, 0, 0, 0, 0);}
    public static Stats BASE_DAMAGE()  {return new Stats(0, 0, 0, 1, 0, 0, 0, 0);}
    public static Stats CRIT_CHANCE()  {return new Stats(0, 0, 0, 0, 1, 0, 0, 0);}
    public static Stats CRIT_DAMAGE()  {return new Stats(0, 0, 0, 0, 0, 1, 0, 0);}
    public static Stats SPEED()  {return new Stats(0, 0, 0, 0, 0, 0, 1, 0);}
    public static Stats DEFENSE()  {return new Stats(0, 0, 0, 0, 0, 0, 0, 1);}

    private double health;
    private double strength;
    private double intelligence;
    private double base_damage;
    private double crit_chance;
    private double crit_damage;
    private double speed;
    private double defense;

    public Stats(double health, double strength, double intelligence, double base_damage, double crit_chance, double crit_damage, double speed, double defense) {
        this.health = health;
        this.strength = strength;
        this.intelligence = intelligence;
        this.base_damage = base_damage;
        this.crit_chance = crit_chance;
        this.crit_damage = crit_damage;
        this.speed = speed;
        this.defense = defense;
    }

    public void merge(Stats ps) {
        this.health += ps.health;
        this.strength += ps.strength;
        this.intelligence += ps.intelligence;
        this.base_damage += ps.base_damage;
        this.crit_chance += ps.crit_chance;
        this.crit_damage += ps.crit_damage;
        this.speed += ps.speed;
        this.defense += ps.defense;
    }

    public static Stats merge(Stats... statsList) {

        double health = 0;
        double strength = 0;
        double intelligence = 0;
        double baseDamage = 0;
        double critChance = 0;
        double critDamage = 0;
        double speed = 0;
        double defense = 0;

        for (Stats stats : statsList) {
            health += stats.health;
            strength += stats.strength;
            intelligence += stats.intelligence;
            baseDamage += stats.base_damage;
            critChance += stats.crit_chance;
            critDamage += stats.crit_damage;
            speed += stats.speed;
            defense += stats.defense;
        }

        return new Stats(
                health,
                strength,
                intelligence,
                baseDamage,
                critChance,
                critDamage,
                speed,
                defense
        );
    }

    public Stats mul(double coef) {
        return new Stats(
                (float) (this.health * coef),
                (float) (this.strength * coef),
                (float) (this.intelligence * coef),
                (float) (this.base_damage * coef),
                (float) (this.crit_chance * coef),
                (float) (this.crit_damage * coef),
                (float) (this.speed * coef),
                (float) (this.defense * coef)
        );
    }

    public Stats mul(Stats stats, double coef) {
        return new Stats(
                (float) (stats.health * coef),
                (float) (stats.strength * coef),
                (float) (stats.intelligence * coef),
                (float) (stats.base_damage * coef),
                (float) (stats.crit_chance * coef),
                (float) (stats.crit_damage * coef),
                (float) (stats.speed * coef),
                (float) (stats.defense * coef)
        );
    }

    public double getHealth() {
        return health;
    }

    public void setHealth(double health) {
        this.health = health;
    }

    public double getStrength() {
        return strength;
    }

    public void setStrength(double strength) {
        this.strength = strength;
    }

    public double getIntelligence() {
        return intelligence;
    }

    public void setIntelligence(double intelligence) {
        this.intelligence = intelligence;
    }

    public double getBase_damage() {
        return base_damage;
    }

    public void setBase_damage(double base_damage) {
        this.base_damage = base_damage;
    }

    public double getCritChance() {
        return crit_chance;
    }

    public void setCritChance(double crit_chance) {
        this.crit_chance = crit_chance;
    }

    public double getCritDamage() {
        return crit_damage;
    }

    public void setCritDamage(double crit_damage) {
        this.crit_damage = crit_damage;
    }

    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public double getDefense() {
        return defense;
    }

    public void setDefense(double defense) {
        this.defense = defense;
    }

    public String toString() {
        return "health : " + this.health + ", "
                + "strength : " + this.strength + ", "
                + "intelligence : " + this.intelligence + ", "
                + "base_damage : " + this.base_damage + ", "
                + "crit_chance : " + this.crit_chance + ", "
                + "crit_damage : " + this.crit_damage + ", "
                + "speed : " + this.speed + ", "
                + "defense : " + this.defense;
    }
}
