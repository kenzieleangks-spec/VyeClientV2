package com.vye78.vyemod;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.io.File;
import java.io.FileWriter;
import java.nio.file.Files;
import java.util.List;

public class VyeModClient implements ClientModInitializer {

    public static final String MOD_ID = "vyemod";

    public static final KeyBinding OPEN_GUI = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.vyemod.open_gui",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_RIGHT_SHIFT,
            "category.vyemod"
    ));

    // Toggle Fitur
    public static boolean showFps = true;
    public static boolean showPing = true;
    public static boolean showCoords = true;
    public static boolean showCps = true;
    public static boolean showKeystrokes = true;
    public static boolean showFacing = true;
    public static boolean showTime = true;
    public static boolean nightVision = false;
    public static boolean blockOutline = true;
    public static boolean deathInfo = true;

    // Warna Block Outline (default Cyan 0x00FFFF)
    public static int outlineColor = 0x00FFFF;

    private static File configFile;

    @Override
    public void onInitializeClient() {
        configFile = new File(MinecraftClient.getInstance().runDirectory, "config/vyemod.txt");
        loadConfig();

        // Keybind buka GUI + efek Night Vision
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (OPEN_GUI.wasPressed()) {
                if (client.currentScreen == null && client.player != null) {
                    client.setScreen(new FeatureListScreen(Text.literal("VyeClient")));
                }
            }

            if (client.player != null && nightVision) {
                client.player.addStatusEffect(
                        new StatusEffectInstance(
                                StatusEffects.NIGHT_VISION,
                                300, 0, false, false, false));
            }
        });

        // Daftarkan HUD
        HudRenderCallback.EVENT.register(new HudRenderer());

        // Daftarkan handler Death Info & Block Outline
        DeathInfoHandler.register();
        BlockOutlineHandler.register();
    }

    public static void saveConfig() {
        try {
            if (configFile == null) return;
            configFile.getParentFile().mkdirs();
            try (FileWriter fw = new FileWriter(configFile)) {
                fw.write("showFps=" + showFps + "\n");
                fw.write("showPing=" + showPing + "\n");
                fw.write("showCoords=" + showCoords + "\n");
                fw.write("showCps=" + showCps + "\n");
                fw.write("showKeystrokes=" + showKeystrokes + "\n");
                fw.write("showFacing=" + showFacing + "\n");
                fw.write("showTime=" + showTime + "\n");
                fw.write("nightVision=" + nightVision + "\n");
                fw.write("blockOutline=" + blockOutline + "\n");
                fw.write("deathInfo=" + deathInfo + "\n");
                fw.write("outlineColor=" + outlineColor + "\n");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void loadConfig() {
        try {
            if (configFile == null || !configFile.exists()) return;
            List<String> lines = Files.readAllLines(configFile.toPath());
            for (String line : lines) {
                String[] p = line.split("=", 2);
                if (p.length < 2) continue;
                String k = p[0].trim();
                String v = p[1].trim();
                switch (k) {
                    case "showFps" -> showFps = Boolean.parseBoolean(v);
                    case "showPing" -> showPing = Boolean.parseBoolean(v);
                    case "showCoords" -> showCoords = Boolean.parseBoolean(v);
                    case "showCps" -> showCps = Boolean.parseBoolean(v);
                    case "showKeystrokes" -> showKeystrokes = Boolean.parseBoolean(v);
                    case "showFacing" -> showFacing = Boolean.parseBoolean(v);
                    case "showTime" -> showTime = Boolean.parseBoolean(v);
                    case "nightVision" -> nightVision = Boolean.parseBoolean(v);
                    case "blockOutline" -> blockOutline = Boolean.parseBoolean(v);
                    case "deathInfo" -> deathInfo = Boolean.parseBoolean(v);
                    case "outlineColor" -> outlineColor = Integer.parseInt(v);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    }
