package com.example.realmspack;

import com.mojang.brigadier.Command;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public final class ModCommands {
    private ModCommands() {
    }

    public static void init() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
                dispatcher.register(Commands.literal("realms").executes(context -> {
                    context.getSource().sendSuccess(() -> Component.literal("== The Four Realms ==")
                            .withStyle(ChatFormatting.GOLD), false);
                    context.getSource().sendSuccess(() -> Component.literal("Sylvandar - the Verdant Realm of wild forests")
                            .withStyle(ChatFormatting.GREEN), false);
                    context.getSource().sendSuccess(() -> Component.literal("Lunareth - the Moonlit Realm of arcane dreams")
                            .withStyle(ChatFormatting.AQUA), false);
                    context.getSource().sendSuccess(() -> Component.literal("Thalassar - the Drowned Realm of endless tides")
                            .withStyle(ChatFormatting.BLUE), false);
                    context.getSource().sendSuccess(() -> Component.literal("Umbrath - the Shadow Realm of dark pacts")
                            .withStyle(ChatFormatting.DARK_PURPLE), false);
                    return Command.SINGLE_SUCCESS;
                })));
    }
}
