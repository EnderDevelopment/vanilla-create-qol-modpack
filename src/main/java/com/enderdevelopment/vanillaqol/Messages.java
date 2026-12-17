package com.enderdevelopment.vanillaqol;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

/**
 * Small helper for consistent chat messages across the mod.
 */
public final class Messages {
    private Messages() {
    }

    public static Component prefix(String key) {
        return Component.translatable(Identifier.fromNamespaceAndPath(VanillaQolMod.MOD_ID, key).toString())
                .withStyle(ChatFormatting.GOLD);
    }

    public static Component error(String key) {
        return Component.translatable(Identifier.fromNamespaceAndPath(VanillaQolMod.MOD_ID, key).toString())
                .withStyle(ChatFormatting.RED);
    }
}
