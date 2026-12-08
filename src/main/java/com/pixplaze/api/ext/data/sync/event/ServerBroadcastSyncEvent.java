package com.pixplaze.api.ext.data.sync.event;

public record ServerBroadcastSyncEvent(
        long serverId,
        String message,
        long timestamp,
        Type type
) implements SynchronizationEvent {
    public ServerBroadcastSyncEvent(
            long serverId,
            String message
    ) {
        this(
                serverId,
                message,
                System.currentTimeMillis(),
                Type.SERVER_BROADCAST
        );
    }

    @Override
    public Object identity() {
        return this;
    }
}
