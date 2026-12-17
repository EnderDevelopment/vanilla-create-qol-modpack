package com.enderdevelopment.vanillaqol;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.PlayerSpawnFinder;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.storage.LevelData;
import net.minecraft.world.phys.Vec3;

/**
 * /spawn command: teleport to the world spawn point.
 */
public final class SpawnCommand {
    private SpawnCommand() {
    }

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("spawn")
                .requires(src -> src.getPlayer() != null)
                .executes(ctx -> goToSpawn(ctx.getSource())));
    }

    private static int goToSpawn(CommandSourceStack source) {
        ServerPlayer player = source.getPlayer();
        ServerLevel overworld = source.getServer().overworld();
        LevelData.RespawnData respawn = overworld.getLevelData().getRespawnData();
        Vec3 spawn = PlayerSpawnFinder.findSpawn(overworld, respawn.pos()).join();
        player.teleportTo(spawn.x, spawn.y, spawn.z);
        player.sendSystemMessage(Component.translatable(
                Identifier.fromNamespaceAndPath(VanillaQolMod.MOD_ID, "spawn_tp").toString())
                .withStyle(ChatFormatting.GREEN));
        return 1;
    }
}
