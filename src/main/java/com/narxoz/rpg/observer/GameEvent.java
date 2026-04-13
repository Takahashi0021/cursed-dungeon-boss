package com.narxoz.rpg.observer;

public class GameEvent {
    private final GameEventType type;
    private final Object source;
    private final Object data;
    private final long timestamp;

    public GameEvent(GameEventType type, Object source, Object data) {
        this.type = type;
        this.source = source;
        this.data = data;
        this.timestamp = System.currentTimeMillis();
    }

    public GameEventType getType() { return type; }
    public Object getSource() { return source; }
    public Object getData() { return data; }
    public long getTimestamp() { return timestamp; }
}