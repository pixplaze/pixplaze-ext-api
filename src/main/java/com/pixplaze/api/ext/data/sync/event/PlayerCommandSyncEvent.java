package com.pixplaze.api.ext.data.sync.event;

import java.util.UUID;

public record PlayerCommandSyncEvent(
        long serverId,
        UUID playerUuid,
        String command,
        long timestamp,
        Type type
) implements SynchronizationEvent {
    public PlayerCommandSyncEvent(
            long serverId,
            UUID playerUuid,
            String command
    ) {
        this(serverId, playerUuid, command, System.currentTimeMillis(), Type.PLAYER_COMMAND);
    }

    @Override
    public Object identity() {
        return this;
    }
}
