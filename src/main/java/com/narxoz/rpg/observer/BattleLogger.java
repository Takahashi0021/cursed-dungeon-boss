package com.narxoz.rpg.observer;

public class BattleLogger implements GameObserver {
    @Override
    public void onEvent(GameEvent event) {
        switch (event.getType()) {
            case COMBAT_STARTED:
                System.out.println("[LOG] Battle begun!");
                break;
            case BOSS_DAMAGED:
                System.out.println("[LOG] Boss took " + event.getData() + " damage!");
                break;
            case HERO_DAMAGED:
                System.out.println("[LOG] Hero took " + event.getData() + " damage!");
                break;
            case BOSS_PHASE_CHANGED:
                System.out.println("[LOG] Boss phase changed to: " + event.getData());
                break;
            case HERO_LOW_HP:
                System.out.println("[LOG] HERO IS IN DANGER! HP below 30%!");
                break;
            case BOSS_DEFEATED:
                System.out.println("[LOG] VICTORY! Boss has been defeated!");
                break;
            case HERO_DIED:
                System.out.println("[LOG] DEFEAT! Hero has fallen!");
                break;
            case COMBAT_ENDED:
                System.out.println("[LOG] Combat concluded.");
                break;
        }
    }
}