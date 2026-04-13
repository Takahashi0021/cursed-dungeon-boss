package com.narxoz.rpg.strategy;

public interface CombatStrategy {
    int calculateDamage(int baseDamage);
    int calculateDefense(int incomingDamage);
    String getStrategyName();
}