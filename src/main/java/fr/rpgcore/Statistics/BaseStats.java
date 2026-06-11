package fr.rpgcore.Statistics;

public enum BaseStats {

    HEALTH(20),
    STRENGTH(100),
    INTELLIGENCE(100),
    BASE_DAMAGE(1),
    CRIT_CHANCE(0),
    CRIT_DAMAGE(100),
    SPEED(100),
    DEFENSE(0);

    private double value;
    BaseStats(double value) {
        this.value = value;
    }

    public double getValue() {
        return value;
    }
}
