package com.narxoz.rpg.combatant;

import com.narxoz.rpg.strategy.CombatStrategy;
import com.narxoz.rpg.strategy.HeroStrategy;

public class Hero {
    private String name;
    private int currentHp;
    private int maxHp;
    private int baseDamage;
    private int baseDefense;
    private CombatStrategy strategy;

    public Hero(String name, int maxHp, int baseDamage, int baseDefense) {
        this.name = name;
        this.maxHp = maxHp;
        this.currentHp = maxHp;
        this.baseDamage = baseDamage;
        this.baseDefense = baseDefense;
        this.strategy = new HeroStrategy(1.0, 1.0, "Hero Default");
    }

    public String getName() { return name; }
    public int getCurrentHp() { return currentHp; }
    public int getMaxHp() { return maxHp; }
    public boolean isAlive() { return currentHp > 0; }

    public void setStrategy(CombatStrategy strategy) {
        this.strategy = strategy;
    }

    public int attack() {
        return strategy.calculateDamage(baseDamage);
    }

    public void takeDamage(int damage) {
        int reducedDamage = strategy.calculateDefense(damage);
        currentHp = Math.max(0, currentHp - reducedDamage);
    }

    public void heal(int amount) {
        currentHp = Math.min(maxHp, currentHp + amount);
    }
}