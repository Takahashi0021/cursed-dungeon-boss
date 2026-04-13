package com.narxoz.rpg.engine;

import com.narxoz.rpg.combatant.Hero;
import com.narxoz.rpg.combatant.DungeonBoss;
import com.narxoz.rpg.observer.EventPublisher;
import com.narxoz.rpg.observer.GameObserver;
import com.narxoz.rpg.observer.GameEvent;
import com.narxoz.rpg.observer.GameEventType;

public class DungeonEngine {
    private Hero hero;
    private DungeonBoss boss;
    private EventPublisher eventPublisher;
    private int roundCount;

    public DungeonEngine(Hero hero, DungeonBoss boss) {
        this.hero = hero;
        this.boss = boss;
        this.eventPublisher = new EventPublisher();
        this.roundCount = 0;
        this.boss.setEventPublisher(this.eventPublisher);
    }

    public void registerObserver(GameObserver observer) {
        eventPublisher.registerObserver(observer);
    }

    public void unregisterObserver(GameObserver observer) {
        eventPublisher.unregisterObserver(observer);
    }

    public EncounterResult runEncounter() {
        eventPublisher.notifyObservers(new GameEvent(
                GameEventType.COMBAT_STARTED,
                this,
                null
        ));

        while (hero.isAlive() && boss.isAlive()) {
            roundCount++;

            int heroDamage = hero.attack();
            boss.takeDamage(heroDamage);

            if (!boss.isAlive()) {
                eventPublisher.notifyObservers(new GameEvent(
                        GameEventType.BOSS_DEFEATED,
                        this,
                        null
                ));
                break;
            }

            int bossDamage = boss.attack();
            int oldHeroHp = hero.getCurrentHp();
            hero.takeDamage(bossDamage);
            int damageTaken = oldHeroHp - hero.getCurrentHp();

            eventPublisher.notifyObservers(new GameEvent(
                    GameEventType.HERO_DAMAGED,
                    this,
                    damageTaken
            ));

            double heroHpPercentage = (double) hero.getCurrentHp() / hero.getMaxHp();
            if (heroHpPercentage < 0.3 && heroHpPercentage > 0) {
                eventPublisher.notifyObservers(new GameEvent(
                        GameEventType.HERO_LOW_HP,
                        this,
                        hero.getCurrentHp()
                ));
            }

            if (!hero.isAlive()) {
                eventPublisher.notifyObservers(new GameEvent(
                        GameEventType.HERO_DIED,
                        this,
                        null
                ));
                break;
            }
        }

        eventPublisher.notifyObservers(new GameEvent(
                GameEventType.COMBAT_ENDED,
                this,
                null
        ));

        return new EncounterResult(
                boss.isAlive() == false,
                roundCount,
                hero.getCurrentHp(),
                boss.getCurrentHp()
        );
    }
}