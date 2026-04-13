package com.narxoz.rpg.strategy;

public class NormalStrategy implements CombatStrategy {
    @Override
    public int calculateDamage(int baseDamage) {
        return baseDamage;
    }

    @Override
    public int calculateDefense(int incomingDamage) {
        return incomingDamage;
    }

    @Override
    public String getStrategyName() {
        return "Normal";
    }
}