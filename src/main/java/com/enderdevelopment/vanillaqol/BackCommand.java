package com.enderdevelopment.vanillaqol;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.phys.Vec3;

/**
 * /back command: teleport to the last death position.
 */
public final class BackCommand {
    private BackCommand() {
    }

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("back")
                .requires(src -> src.getPlayer() != null)
                .executes(ctx -> goBack(ctx.getSource())));
    }

    public static void onDeath(ServerPlayer player, Vec3 deathPos) {
        PlayerData.setLastDeath(player, deathPos);
    }

    private static int goBack(CommandSourceStack source) {
        ServerPlayer player = source.getPlayer();
        if (!PlayerData.hasLastDeath(player)) {
            player.sendSystemMessage(Component.literal("No death position recorded.")
                    .withStyle(ChatFormatting.RED));
            return 0;
        }
        Vec3 pos = PlayerData.getLastDeath(player);
        player.teleportTo(pos.x, pos.y, pos.z);
        player.sendSystemMessage(Component.literal("Returned to your last death position.")
                .withStyle(ChatFormatting.GREEN));
        return 1;
    }
}
