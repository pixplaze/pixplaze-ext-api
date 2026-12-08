package com.pixplaze.api.ext.data.sync.event;

public record ServerStartupSyncEvent(
        long serverId,
        long timestamp,
        Type type
) implements SynchronizationEvent {
    public ServerStartupSyncEvent(long serverId) {
        this(serverId, System.currentTimeMillis(), Type.SERVER_STARTUP);
    }

    @Override
    public Object identity() {
        return serverId;
    }
}
