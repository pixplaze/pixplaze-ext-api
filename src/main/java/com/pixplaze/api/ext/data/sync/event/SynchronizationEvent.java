package com.pixplaze.api.ext.data.sync.event;

public interface SynchronizationEvent {
    enum Type {
        PLAYER_JOIN,
        PLAYER_QUIT,
        PLAYER_CHAT,
        PLAYER_COMMAND,
        SERVER_STARTUP,
        SERVER_SHUTDOWN,
        SERVER_BROADCAST
    }

    long serverId();
    Type type();
    long timestamp();
    Object identity();
}
