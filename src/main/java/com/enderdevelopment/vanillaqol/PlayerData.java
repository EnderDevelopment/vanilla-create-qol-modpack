package com.enderdevelopment.vanillaqol;

import com.mojang.serialization.Codec;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.phys.Vec3;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * In-memory store of per-player data: home position, last death position.
 * Kept in memory for the lifetime of the server session.
 */
public final class PlayerData {
    private static final Map<UUID, Vec3> HOMES = new HashMap<>();
    private static final Map<UUID, Vec3> LAST_DEATHS = new HashMap<>();

    private PlayerData() {
    }

    public static void setHome(ServerPlayer player, Vec3 pos) {
        HOMES.put(player.getUUID(), pos);
    }

    public static Vec3 getHome(ServerPlayer player) {
        return HOMES.get(player.getUUID());
    }

    public static boolean hasHome(ServerPlayer player) {
        return HOMES.containsKey(player.getUUID());
    }

    public static void setLastDeath(ServerPlayer player, Vec3 pos) {
        LAST_DEATHS.put(player.getUUID(), pos);
    }

    public static Vec3 getLastDeath(ServerPlayer player) {
        return LAST_DEATHS.get(player.getUUID());
    }

    public static boolean hasLastDeath(ServerPlayer player) {
        return LAST_DEATHS.containsKey(player.getUUID());
    }

    // Codec kept for future persistence; not used at runtime yet.
    @SuppressWarnings("unused")
    private static final Codec<Vec3> POS_CODEC = Vec3.CODEC;

    @SuppressWarnings("unused")
    private static final Identifier DATA_KEY = Identifier.fromNamespaceAndPath(VanillaQolMod.MOD_ID, "player_data");
}
