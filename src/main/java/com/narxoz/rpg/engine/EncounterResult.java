package com.narxoz.rpg.engine;

public class EncounterResult {
    private final boolean victory;
    private final int roundsFought;
    private final int finalHeroHp;
    private final int finalBossHp;

    public EncounterResult(boolean victory, int roundsFought, int finalHeroHp, int finalBossHp) {
        this.victory = victory;
        this.roundsFought = roundsFought;
        this.finalHeroHp = finalHeroHp;
        this.finalBossHp = finalBossHp;
    }

    public boolean isVictory() { return victory; }
    public int getRoundsFought() { return roundsFought; }
    public int getFinalHeroHp() { return finalHeroHp; }
    public int getFinalBossHp() { return finalBossHp; }
}