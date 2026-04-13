package com.narxoz.rpg;

import com.narxoz.rpg.combatant.Hero;
import com.narxoz.rpg.combatant.DungeonBoss;
import com.narxoz.rpg.engine.DungeonEngine;
import com.narxoz.rpg.engine.EncounterResult;
import com.narxoz.rpg.observer.BattleLogger;
import com.narxoz.rpg.observer.AchievementTracker;
import com.narxoz.rpg.observer.PartySupport;

public class Main {
    public static void main(String[] args) {
        Hero hero = new Hero("Sir Galahad", 120, 25, 15);
        DungeonBoss boss = new DungeonBoss("Shadow Dragon", 300, 30, 20);

        DungeonEngine engine = new DungeonEngine(hero, boss);

        BattleLogger logger = new BattleLogger();
        AchievementTracker achievements = new AchievementTracker();
        PartySupport party = new PartySupport();

        engine.registerObserver(logger);
        engine.registerObserver(achievements);
        engine.registerObserver(party);

        EncounterResult result = engine.runEncounter();

        System.out.println("\n=== ENCOUNTER SUMMARY ===");
        System.out.println("Victory: " + result.isVictory());
        System.out.println("Rounds: " + result.getRoundsFought());
        System.out.println("Hero HP: " + result.getFinalHeroHp());
        System.out.println("Boss HP: " + result.getFinalBossHp());
    }
}