package com.vye78.vyemod;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class HudRenderer implements HudRenderCallback {

    @Override
    public void onHudRender(DrawContext drawContext, RenderTickCounter tickCounter) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.options.hudHidden) return;

        int y = 4;
        int color = 0xFFFFFFFF;

        // FPS
        if (VyeModClient.showFps) {
            drawContext.drawText(mc.textRenderer, "FPS: " + mc.getCurrentFps(), 4, y, color, true);
            y += 10;
        }

        // Ping
        if (VyeModClient.showPing) {
            PlayerListEntry entry = mc.getNetworkHandler() != null
                    ? mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid()) : null;
            int ping = entry != null ? entry.getLatency() : -1;
            drawContext.drawText(mc.textRenderer, "Ping: " + (ping >= 0 ? ping + "ms" : "N/A"), 4, y, color, true);
            y += 10;
        }

        // Coords
        if (VyeModClient.showCoords) {
            drawContext.drawText(mc.textRenderer,
                    String.format("XYZ: %d, %d, %d", mc.player.getBlockX(), mc.player.getBlockY(), mc.player.getBlockZ()),
                    4, y, color, true);
            y += 10;
        }

        // CPS
        if (VyeModClient.showCps) {
            long now = System.currentTimeMillis();
            int cps = 0;
            // gunakan hitung CPS sederhana (bisa diganti counter real di masa depan)
            drawContext.drawText(mc.textRenderer, "CPS: " + cps, 4, y, color, true);
            y += 10;
        }

        // Facing
        if (VyeModClient.showFacing) {
            String dir = mc.player.getHorizontalFacing().getName();
            drawContext.drawText(mc.textRenderer, "Facing: " + dir, 4, y, color, true);
            y += 10;
        }

        // Time
        if (VyeModClient.showTime) {
            String time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
            drawContext.drawText(mc.textRenderer, "Time: " + time, 4, y, color, true);
            y += 10;
        }

        // Keystrokes (pojok kanan bawah)
        if (VyeModClient.showKeystrokes) {
            int kx = mc.getWindow().getScaledWidth() - 80;
            int ky = mc.getWindow().getScaledHeight() - 80;
            boolean w = InputUtil.isKeyPressed(mc.getWindow().getHandle(), GLFW.GLFW_KEY_W);
            boolean a = InputUtil.isKeyPressed(mc.getWindow().getHandle(), GLFW.GLFW_KEY_A);
            boolean s = InputUtil.isKeyPressed(mc.getWindow().getHandle(), GLFW.GLFW_KEY_S);
            boolean d = InputUtil.isKeyPressed(mc.getWindow().getHandle(), GLFW.GLFW_KEY_D);
            drawKeystroke(drawContext, mc, "W", kx + 20, ky, w);
            drawKeystroke(drawContext, mc, "A", kx, ky + 20, a);
            drawKeystroke(drawContext, mc, "S", kx + 20, ky + 20, s);
            drawKeystroke(drawContext, mc, "D", kx + 40, ky + 20, d);
        }
    }

    private void drawKeystroke(DrawContext ctx, MinecraftClient mc, String key, int x, int y, boolean pressed) {
        int bg = pressed ? 0x80FFFFFF : 0x40000000;
        ctx.fill(x, y, x + 18, y + 18, bg);
        ctx.drawText(mc.textRenderer, key, x + 5, y + 5, 0xFFFFFFFF, true);
    }
}
