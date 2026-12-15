package com.vye78.vyemod;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class FeatureListScreen extends Screen {

    public FeatureListScreen(Text title) {
        super(title);
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int startY = 40;

        // Tombol FPS Counter
        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("FPS Counter: " + (VyeModClient.showFps ? "§aON" : "§cOFF")),
                btn -> {
                    VyeModClient.showFps = !VyeModClient.showFps;
                    btn.setMessage(Text.literal("FPS Counter: " + (VyeModClient.showFps ? "§aON" : "§cOFF")));
                }
        ).dimensions(centerX - 100, startY, 200, 20).build());

        // Tombol Ping Counter
        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("Ping Counter: " + (VyeModClient.showPing ? "§aON" : "§cOFF")),
                btn -> {
                    VyeModClient.showPing = !VyeModClient.showPing;
                    btn.setMessage(Text.literal("Ping Counter: " + (VyeModClient.showPing ? "§aON" : "§cOFF")));
                }
        ).dimensions(centerX - 100, startY + 30, 200, 20).build());

        // Tombol Coords Counter
        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("Coords Counter: " + (VyeModClient.showCoords ? "§aON" : "§cOFF")),
                btn -> {
                    VyeModClient.showCoords = !VyeModClient.showCoords;
                    btn.setMessage(Text.literal("Coords Counter: " + (VyeModClient.showCoords ? "§aON" : "§cOFF")));
                }
        ).dimensions(centerX - 100, startY + 60, 200, 20).build());

        // Tombol ke halaman FPS Boost
        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("§6FPS Boost (Optimization Integration)"),
                btn -> this.client.setScreen(new BoostScreen(Text.literal("FPS Boost")))
        ).dimensions(centerX - 100, startY + 100, 200, 20).build());

        // Tombol tutup
        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("Close"),
                btn -> this.close()
        ).dimensions(centerX - 50, startY + 140, 100, 20).build());
    }
}
