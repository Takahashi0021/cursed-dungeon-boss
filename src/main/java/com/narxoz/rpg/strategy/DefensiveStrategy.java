package com.narxoz.rpg.strategy;

public class DefensiveStrategy implements CombatStrategy {
    @Override
    public int calculateDamage(int baseDamage) {
        return (int)(baseDamage * 0.7);
    }

    @Override
    public int calculateDefense(int incomingDamage) {
        return (int)(incomingDamage * 0.5);
    }

    @Override
    public String getStrategyName() {
        return "Defensive";
    }
}