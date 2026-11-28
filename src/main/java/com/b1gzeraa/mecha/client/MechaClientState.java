package com.b1gzeraa.mecha.client;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/** Client-side visual state for the local transformation key. */
public final class MechaClientState {
    private static final Set<UUID> ACTIVE_PLAYERS = new HashSet<>();

    private MechaClientState() {}

    public static void toggle(UUID playerId) {
        if (!ACTIVE_PLAYERS.add(playerId)) {
            ACTIVE_PLAYERS.remove(playerId);
        }
    }

    public static boolean isActive(UUID playerId) {
        return ACTIVE_PLAYERS.contains(playerId);
    }
}
