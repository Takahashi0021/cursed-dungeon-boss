package com.narxoz.rpg.observer;

public class PartySupport implements GameObserver {
    private boolean inspired = false;

    @Override
    public void onEvent(GameEvent event) {
        if (event.getType() == GameEventType.HERO_LOW_HP && !inspired) {
            inspired = true;
            System.out.println("[PARTY] 'Don't give up! We believe in you!' - Party inspiration bonus active!");
        }

        if (event.getType() == GameEventType.BOSS_PHASE_CHANGED) {
            String phase = (String) event.getData();
            if (phase.equals("Berserk")) {
                System.out.println("[PARTY] 'Stay behind me! I'll protect you!' - Party takes defensive positions!");
            }
        }
    }

    public boolean isInspired() {
        return inspired;
    }
}