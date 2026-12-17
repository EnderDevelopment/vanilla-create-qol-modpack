package com.enderdevelopment.vanillaqol;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.phys.Vec3;

/**
 * /home and /sethome commands.
 */
public final class HomeCommand {
    private HomeCommand() {
    }

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("home")
                .requires(src -> src.getPlayer() != null)
                .executes(ctx -> teleportHome(ctx.getSource())));

        dispatcher.register(Commands.literal("sethome")
                .requires(src -> src.getPlayer() != null)
                .executes(ctx -> setHome(ctx.getSource())));
    }

    private static int setHome(CommandSourceStack source) {
        ServerPlayer player = source.getPlayer();
        Vec3 pos = player.position();
        PlayerData.setHome(player, pos);
        player.sendSystemMessage(Component.literal("Home set at "
                + (int) pos.x + ", " + (int) pos.y + ", " + (int) pos.z).withStyle(net.minecraft.ChatFormatting.GREEN));
        return 1;
    }

    private static int teleportHome(CommandSourceStack source) {
        ServerPlayer player = source.getPlayer();
        if (!PlayerData.hasHome(player)) {
            player.sendSystemMessage(Messages.error("no_home"));
            return 0;
        }
        Vec3 home = PlayerData.getHome(player);
        player.teleportTo(home.x, home.y, home.z);
        player.sendSystemMessage(Component.literal("Teleported home.").withStyle(net.minecraft.ChatFormatting.GREEN));
        return 1;
    }
}
