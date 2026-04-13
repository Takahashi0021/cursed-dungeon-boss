package com.narxoz.rpg.strategy;

public class BerserkStrategy implements CombatStrategy {
    @Override
    public int calculateDamage(int baseDamage) {
        return (int)(baseDamage * 1.5);
    }

    @Override
    public int calculateDefense(int incomingDamage) {
        return incomingDamage;
    }

    @Override
    public String getStrategyName() {
        return "Berserk";
    }
}