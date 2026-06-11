package fr.rpgcore.Player;

import fr.rpgcore.Statistics.BaseStats;
import fr.rpgcore.Statistics.Stats;

public class PlayerData {

    public static PlayerData ZERO() {return new PlayerData(0, 0, 0, 0, 0, 0);}
    public static PlayerData BASE() {return new PlayerData(1, 0, 0, 0, 0, 0);}
    public static PlayerData TEST() {return new PlayerData(10, 10, 1, 10, 1, 1);}

    private int level;
    private int strengthPoints;
    private int intelligencePoints;
    private int vitalityPoints;
    private int agilityPoints;
    private int dexterityPoint;

    public PlayerData(int level, int strengthPoints, int intelligencePoints, int vitalityPoints, int agilityPoints, int dexterityPoint) {
        this.level = level;
        this.strengthPoints = strengthPoints;
        this.intelligencePoints = intelligencePoints;
        this.vitalityPoints = vitalityPoints;
        this.agilityPoints = agilityPoints;
        this.dexterityPoint = dexterityPoint;
    }

    public Stats toBasePlayerStats() {
        final double health = BaseStats.HEALTH.getValue() + level * 2 + vitalityPoints * 5;
        final double strength = BaseStats.STRENGTH.getValue() + level + strengthPoints * 10;
        final double intelligence = BaseStats.INTELLIGENCE.getValue() + intelligencePoints * 12.5;
        final double base_damage = BaseStats.BASE_DAMAGE.getValue();
        final double crit_chance = BaseStats.CRIT_CHANCE.getValue() + dexterityPoint;
        final double crit_damage = BaseStats.CRIT_DAMAGE.getValue() + dexterityPoint * 5;
        final double speed = BaseStats.SPEED.getValue() + agilityPoints * 15;
        final double defense = BaseStats.DEFENSE.getValue() + level * 2 + vitalityPoints;

        return new Stats(health, strength, intelligence, base_damage, crit_chance, crit_damage, speed, defense);
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public int getStrengthPoints() {
        return strengthPoints;
    }

    public void setStrengthPoints(int strengthPoints) {
        this.strengthPoints = strengthPoints;
    }

    public int getIntelligencePoints() {
        return intelligencePoints;
    }

    public void setIntelligencePoints(int intelligencePoints) {
        this.intelligencePoints = intelligencePoints;
    }

    public int getVitalityPoints() {
        return vitalityPoints;
    }

    public void setVitalityPoints(int vitalityPoints) {
        this.vitalityPoints = vitalityPoints;
    }

    public int getAgilityPoints() {
        return agilityPoints;
    }

    public void setAgilityPoints(int agilityPoints) {
        this.agilityPoints = agilityPoints;
    }

    public int getDexterityPoint() {
        return dexterityPoint;
    }

    public void setDexterityPoint(int dexterityPoint) {
        this.dexterityPoint = dexterityPoint;
    }
}
