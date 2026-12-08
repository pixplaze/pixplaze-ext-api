package com.pixplaze.api.ext.data.sync.event;

import java.util.UUID;

public record PlayerChatSyncEvent(
        long serverId,
        String playerName,
        UUID playerUuid,
        long timestamp,
        Type type
) implements SynchronizationEvent {
    public PlayerChatSyncEvent(
            long serverId,
            String playerName,
            UUID playerUuid
    ) {
        this(
                serverId,
                playerName,
                playerUuid,
                System.currentTimeMillis(),
                Type.PLAYER_CHAT
        );
    }

    @Override
    public Object identity() {
        return this;
    }
}
