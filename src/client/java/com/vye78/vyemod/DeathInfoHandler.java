package com.vye78.vyemod;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;

public class DeathInfoHandler {

    private static boolean wasDead = false;

    public static void register() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) return;
            boolean isDead = client.player.isDead();

            if (isDead && !wasDead && VyeModClient.deathInfo) {
                int x = client.player.getBlockX();
                int y = client.player.getBlockY();
                int z = client.player.getBlockZ();
                String dimension = client.player.getWorld().getRegistryKey().getValue().toString();

                client.player.sendMessage(
                        Text.literal("§c[VyeClient] §fKamu mati di §eXYZ: " + x + ", " + y + ", " + z + " §7(" + dimension + ")"),
                        false
                );
            }
            wasDead = isDead;
        });
    }
}
