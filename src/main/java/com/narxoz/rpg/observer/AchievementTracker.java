package com.narxoz.rpg.observer;

import java.util.HashSet;
import java.util.Set;

public class AchievementTracker implements GameObserver {
    private Set<String> unlockedAchievements = new HashSet<>();

    @Override
    public void onEvent(GameEvent event) {
        if (event.getType() == GameEventType.BOSS_PHASE_CHANGED) {
            String phase = (String) event.getData();
            if (phase.equals("Defensive") && !unlockedAchievements.contains("TURTLE")) {
                unlockedAchievements.add("TURTLE");
                System.out.println("[ACHIEVEMENT] TURTLE - Boss went defensive!");
            }
            if (phase.equals("Berserk") && !unlockedAchievements.contains("BERSERKER")) {
                unlockedAchievements.add("BERSERKER");
                System.out.println("[ACHIEVEMENT] BERSERKER - Boss went berserk!");
            }
        }

        if (event.getType() == GameEventType.HERO_LOW_HP) {
            if (!unlockedAchievements.contains("NEAR_DEATH")) {
                unlockedAchievements.add("NEAR_DEATH");
                System.out.println("[ACHIEVEMENT] NEAR_DEATH - Hero survived at critical health!");
            }
        }

        if (event.getType() == GameEventType.BOSS_DEFEATED) {
            if (!unlockedAchievements.contains("DRAGON_SLAYER")) {
                unlockedAchievements.add("DRAGON_SLAYER");
                System.out.println("[ACHIEVEMENT] DRAGON_SLAYER - Boss defeated!");
            }
        }
    }
}