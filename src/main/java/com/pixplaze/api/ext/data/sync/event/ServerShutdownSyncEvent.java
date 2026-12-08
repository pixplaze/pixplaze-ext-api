package com.pixplaze.api.ext.data.sync.event;

public record ServerShutdownSyncEvent(
        long serverId,
        Type type,
        long timestamp
) implements SynchronizationEvent {
    public ServerShutdownSyncEvent(long serverId) {
        this(serverId, Type.SERVER_SHUTDOWN, System.currentTimeMillis());
    }

    @Override
    public Object identity() {
        return serverId;
    }
}
