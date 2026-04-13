package com.narxoz.rpg.combatant;

import com.narxoz.rpg.strategy.CombatStrategy;
import com.narxoz.rpg.strategy.NormalStrategy;
import com.narxoz.rpg.strategy.DefensiveStrategy;
import com.narxoz.rpg.strategy.BerserkStrategy;
import com.narxoz.rpg.observer.EventPublisher;
import com.narxoz.rpg.observer.GameEvent;
import com.narxoz.rpg.observer.GameEventType;

public class DungeonBoss {
    private String name;
    private int currentHp;
    private int maxHp;
    private int baseDamage;
    private int baseDefense;
    private CombatStrategy strategy;
    private EventPublisher eventPublisher;

    public DungeonBoss(String name, int maxHp, int baseDamage, int baseDefense) {
        this.name = name;
        this.maxHp = maxHp;
        this.currentHp = maxHp;
        this.baseDamage = baseDamage;
        this.baseDefense = baseDefense;
        this.strategy = new NormalStrategy();
        this.eventPublisher = new EventPublisher();
    }

    public void setEventPublisher(EventPublisher publisher) {
        this.eventPublisher = publisher;
    }

    public String getName() { return name; }
    public int getCurrentHp() { return currentHp; }
    public int getMaxHp() { return maxHp; }
    public boolean isAlive() { return currentHp > 0; }

    public void setStrategy(CombatStrategy strategy) {
        this.strategy = strategy;
        eventPublisher.notifyObservers(new GameEvent(
                GameEventType.BOSS_PHASE_CHANGED,
                this,
                strategy.getStrategyName()
        ));
    }

    public int attack() {
        return strategy.calculateDamage(baseDamage);
    }

    public void takeDamage(int damage) {
        int reducedDamage = strategy.calculateDefense(damage);
        int oldHp = currentHp;
        currentHp = Math.max(0, currentHp - reducedDamage);

        eventPublisher.notifyObservers(new GameEvent(
                GameEventType.BOSS_DAMAGED,
                this,
                reducedDamage
        ));

        checkPhaseChange(oldHp);
    }

    private void checkPhaseChange(int oldHp) {
        double hpPercentage = (double) currentHp / maxHp;

        if (hpPercentage <= 0.66 && hpPercentage > 0.33 && !(strategy instanceof DefensiveStrategy)) {
            setStrategy(new DefensiveStrategy());
        } else if (hpPercentage <= 0.33 && !(strategy instanceof BerserkStrategy)) {
            setStrategy(new BerserkStrategy());
        }
    }
}