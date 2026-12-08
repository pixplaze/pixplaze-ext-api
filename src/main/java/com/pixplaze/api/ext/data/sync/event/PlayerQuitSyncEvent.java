package com.pixplaze.api.ext.data.sync.event;

import com.pixplaze.api.ext.data.player.MinecraftPlayerListInfo;
import com.pixplaze.api.ext.data.sync.key.PlayerPresenceKey;

import java.util.UUID;

public record PlayerQuitSyncEvent(
        long serverId,
        String playerName,
        UUID playerUuid,
        MinecraftPlayerListInfo list,
        PlayerPresenceKey identity,
        long timestamp,
        Type type
) implements SynchronizationEvent {

    public PlayerQuitSyncEvent(
            long serverId,
            String playerName,
            UUID playerUuid,
            MinecraftPlayerListInfo list
    ) {
        this(
                serverId,
                playerName,
                playerUuid,
                list,
                new PlayerPresenceKey(playerUuid),
                System.currentTimeMillis(),
                Type.PLAYER_QUIT
        );
    }
}
