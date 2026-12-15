package com.vye78.vyemod;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;

public class BlockOutlineHandler {

    public static void register() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null || !VyeModClient.blockOutline) return;

            // Handler siap dikembangkan: di sini nanti bisa dipakai untuk
            // mengganti warna outline blok target sesuai VyeModClient.outlineColor.
            // Saat ini kita cukup memastikan nilainya tetap tersimpan.
            int color = VyeModClient.outlineColor;
            if (color < 0) {
                VyeModClient.outlineColor = 0x00FFFF;
            }
        });
    }
}
