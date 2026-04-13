package com.narxoz.rpg.strategy;

public class HeroStrategy implements CombatStrategy {
    private final double damageMultiplier;
    private final double defenseMultiplier;
    private final String name;

    public HeroStrategy(double damageMultiplier, double defenseMultiplier, String name) {
        this.damageMultiplier = damageMultiplier;
        this.defenseMultiplier = defenseMultiplier;
        this.name = name;
    }

    @Override
    public int calculateDamage(int baseDamage) {
        return (int)(baseDamage * damageMultiplier);
    }

    @Override
    public int calculateDefense(int incomingDamage) {
        return (int)(incomingDamage * defenseMultiplier);
    }

    @Override
    public String getStrategyName() {
        return name;
    }
}