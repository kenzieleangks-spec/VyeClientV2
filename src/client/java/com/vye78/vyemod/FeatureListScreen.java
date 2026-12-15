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
        int startY = 20;
        int gap = 22;

        // Kolom Kiri: HUD
        this.addDrawableChild(toggleBtn(centerX - 155, startY, "FPS", VyeModClient.showFps, v -> VyeModClient.showFps = v));
        this.addDrawableChild(toggleBtn(centerX - 155, startY + gap, "Ping", VyeModClient.showPing, v -> VyeModClient.showPing = v));
        this.addDrawableChild(toggleBtn(centerX - 155, startY + gap * 2, "Coords", VyeModClient.showCoords, v -> VyeModClient.showCoords = v));
        this.addDrawableChild(toggleBtn(centerX - 155, startY + gap * 3, "CPS", VyeModClient.showCps, v -> VyeModClient.showCps = v));
        this.addDrawableChild(toggleBtn(centerX - 155, startY + gap * 4, "Keystrokes", VyeModClient.showKeystrokes, v -> VyeModClient.showKeystrokes = v));
        this.addDrawableChild(toggleBtn(centerX - 155, startY + gap * 5, "Facing", VyeModClient.showFacing, v -> VyeModClient.showFacing = v));
        this.addDrawableChild(toggleBtn(centerX - 155, startY + gap * 6, "Time", VyeModClient.showTime, v -> VyeModClient.showTime = v));

        // Kolom Kanan: Utility
        this.addDrawableChild(toggleBtn(centerX + 5, startY, "Night Vision", VyeModClient.nightVision, v -> VyeModClient.nightVision = v));
        this.addDrawableChild(toggleBtn(centerX + 5, startY + gap, "Block Outline", VyeModClient.blockOutline, v -> VyeModClient.blockOutline = v));
        this.addDrawableChild(toggleBtn(centerX + 5, startY + gap * 2, "Death Info", VyeModClient.deathInfo, v -> VyeModClient.deathInfo = v));

        // Tombol halaman FPS Boost
        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("§6FPS Boost"),
                btn -> this.client.setScreen(new BoostScreen(Text.literal("FPS Boost")))
        ).dimensions(centerX + 5, startY + gap * 3, 150, 20).build());

        // Tombol warna Block Outline
        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("§bWarna Outline"),
                btn -> this.client.setScreen(new ColorScreen(Text.literal("Block Outline Color")))
        ).dimensions(centerX + 5, startY + gap * 4, 150, 20).build());

        // Tombol Close
        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("Close"),
                btn -> {
                    VyeModClient.saveConfig();
                    this.close();
                }
        ).dimensions(centerX - 50, this.height - 30, 100, 20).build());
    }

    private ButtonWidget toggleBtn(int x, int y, String name, boolean current, java.util.function.Consumer<Boolean> setter) {
        return ButtonWidget.builder(
                Text.literal(name + ": " + (current ? "§aON" : "§cOFF")),
                btn -> {
                    boolean newVal = !getCurrent(name);
                    setter.accept(newVal);
                    btn.setMessage(Text.literal(name + ": " + (newVal ? "§aON" : "§cOFF")));
                    VyeModClient.saveConfig();
                }
        ).dimensions(x, y, 150, 20).build();
    }

    private boolean getCurrent(String name) {
        return switch (name) {
            case "FPS" -> VyeModClient.showFps;
            case "Ping" -> VyeModClient.showPing;
            case "Coords" -> VyeModClient.showCoords;
            case "CPS" -> VyeModClient.showCps;
            case "Keystrokes" -> VyeModClient.showKeystrokes;
            case "Facing" -> VyeModClient.showFacing;
            case "Time" -> VyeModClient.showTime;
            case "Night Vision" -> VyeModClient.nightVision;
            case "Block Outline" -> VyeModClient.blockOutline;
            case "Death Info" -> VyeModClient.deathInfo;
            default -> false;
        };
    }
}
