package com.vye78.vyemod;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.render.RenderTickCounter;

public class HudRenderer implements HudRenderCallback {

    @Override
    public void onHudRender(DrawContext drawContext, RenderTickCounter tickCounter) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.options.hudHidden) return;

        int y = 4;
        int color = 0xFFFFFFFF;

        if (VyeModClient.showFps) {
            drawContext.drawText(mc.textRenderer, "FPS: " + mc.getCurrentFps(), 4, y, color, true);
            y += 10;
        }

        if (VyeModClient.showPing) {
            PlayerListEntry entry = mc.getNetworkHandler() != null
                    ? mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid()) : null;
            int ping = entry != null ? entry.getLatency() : -1;
            drawContext.drawText(mc.textRenderer, "Ping: " + (ping >= 0 ? ping + "ms" : "N/A"), 4, y, color, true);
            y += 10;
        }

        if (VyeModClient.showCoords) {
            drawContext.drawText(mc.textRenderer,
                    String.format("XYZ: %d, %d, %d", mc.player.getBlockX(), mc.player.getBlockY(), mc.player.getBlockZ()),
                    4, y, color, true);
        }
    }
}
