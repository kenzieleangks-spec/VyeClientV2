package com.vye78.vyemod;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class VyeModClient implements ClientModInitializer {

    public static final String MOD_ID = "vyemod";

    // Keybind: Shift Kanan (GLFW_KEY_RIGHT_SHIFT)
    public static final KeyBinding OPEN_GUI = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.vyemod.open_gui",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_RIGHT_SHIFT,
            "category.vyemod"
    ));

    // Toggle fitur HUD
    public static boolean showFps = true;
    public static boolean showPing = true;
    public static boolean showCoords = true;

    @Override
    public void onInitializeClient() {
        // Buka GUI saat Shift Kanan ditekan
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (OPEN_GUI.wasPressed()) {
                if (client.currentScreen == null && client.player != null) {
                    client.setScreen(new FeatureListScreen(Text.literal("VyeClient")));
                }
            }
        });

        // Daftarkan HUD
        HudRenderCallback.EVENT.register(new HudRenderer());
    }
}
