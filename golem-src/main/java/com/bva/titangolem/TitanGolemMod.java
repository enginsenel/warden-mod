package com.bva.titangolem;

import com.mojang.brigadier.Command;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.server.command.CommandManager;
import net.minecraft.text.Text;

public class TitanGolemMod implements ModInitializer {
    @Override
    public void onInitialize() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
            dispatcher.register(CommandManager.literal("titangolem")
                .requires(source -> source.hasPermissionLevel(2))
                .executes(context -> {
                    var source = context.getSource();
                    var server = source.getServer();
                    var commandManager = server.getCommandManager();

                    String summon = "summon minecraft:iron_golem ~ ~ ~ {CustomName:'{\"text\":\"Titan Golem\",\"color\":\"aqua\",\"bold\":true}',CustomNameVisible:1b,Health:200.0f,Attributes:[{Name:\"minecraft:max_health\",Base:200.0d},{Name:\"minecraft:attack_damage\",Base:30.0d},{Name:\"minecraft:movement_speed\",Base:0.32d},{Name:\"minecraft:knockback_resistance\",Base:1.0d}]}";

                    commandManager.executeWithPrefix(source, summon);
                    source.sendFeedback(() -> Text.literal("Titan Golem çağrıldı!"), false);
                    return Command.SINGLE_SUCCESS;
                })
            )
        );
    }
}
