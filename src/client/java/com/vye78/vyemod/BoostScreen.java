package com.vye78.vyemod;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class BoostScreen extends Screen {

    // Simpan setting lama sebelum Kill Lag
    private static Integer oldRenderDistance = null;
    private static Integer oldSimDistance = null;
    private static Boolean oldClouds = null;
    private static Boolean oldEntityShadows = null;
    private static Integer oldGraphicsMode = null;
    private static Integer oldParticles = null;

    public BoostScreen(Text title) {
        super(title);
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int y = 35;

        // Tombol KILL LAG
        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("§c§lKILL LAG §7(Cepatkan FPS)"),
                btn -> killLag()
        ).dimensions(centerX - 120, y, 240, 24).build());
        y += 32;

        // Tombol Restore
        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("§aRestore Setting"),
                btn -> restoreSettings()
        ).dimensions(centerX - 120, y, 240, 20).build());
        y += 32;

        // Status mod optimasi
        String[] mods = {"sodium", "immediatelyfast", "entityculling", "lithium", "ferritecore", "moreculling", "renderscale", "scalablelux"};
        String[] names = {"Sodium", "ImmediatelyFast", "Entity Culling", "Lithium", "FerriteCore", "MoreCulling", "RenderScale", "ScalableLux"};

        for (int i = 0; i < mods.length; i++) {
            boolean installed = FabricLoader.getInstance().isModLoaded(mods[i]);
            String status = installed ? "§aTerpasang" : "§cTidak Ada";
            this.addDrawableChild(ButtonWidget.builder(
                    Text.literal(names[i] + ": " + status),
                    btn -> {}
            ).dimensions(centerX - 120, y, 240, 18).build());
            y += 20;
        }

        // Tombol Back
        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("Back"),
                btn -> this.client.setScreen(new FeatureListScreen(Text.literal("VyeClient")))
        ).dimensions(centerX - 50, this.height - 30, 100, 20).build());
    }

    private void killLag() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc == null || mc.options == null) return;

        // Simpan setting lama kalau belum disimpan
        if (oldRenderDistance == null) {
            oldRenderDistance = mc.options.getViewDistance().getValue();
            oldSimDistance = mc.options.getSimulationDistance().getValue();
            oldClouds = mc.options.getClouds().getValue();
            oldEntityShadows = mc.options.getEntityShadows().getValue();
            oldGraphicsMode = mc.options.getGraphicsMode().getValue();
            oldParticles = mc.options.getParticles().getValue();
        }

        // Terapkan setting anti-lag
        mc.options.getViewDistance().setValue(4);
        mc.options.getSimulationDistance().setValue(4);
        mc.options.getClouds().setValue(false);
        mc.options.getEntityShadows().setValue(false);
        mc.options.getGraphicsMode().setValue(net.minecraft.client.option.GraphicsMode.FAST);
        mc.options.getParticles().setValue(net.minecraft.client.option.ParticleStatus.MINIMAL);

        mc.options.write();

        if (mc.player != null) {
            mc.player.sendMessage(Text.literal("§c[VyeClient] §fKill Lag aktif! Render distance diturunkan ke 4."), false);
        }
    }

    private void restoreSettings() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc == null || mc.options == null || oldRenderDistance == null) return;

        mc.options.getViewDistance().setValue(oldRenderDistance);
        mc.options.getSimulationDistance().setValue(oldSimDistance);
        mc.options.getClouds().setValue(oldClouds);
        mc.options.getEntityShadows().setValue(oldEntityShadows);
        mc.options.getGraphicsMode().setValue(net.minecraft.client.option.GraphicsMode.byId(oldGraphicsMode));
        mc.options.getParticles().setValue(net.minecraft.client.option.ParticleStatus.byId(oldParticles));

        mc.options.write();

        oldRenderDistance = null;
        oldSimDistance = null;
        oldClouds = null;
        oldEntityShadows = null;
        oldGraphicsMode = null;
        oldParticles = null;

        if (mc.player != null) {
            mc.player.sendMessage(Text.literal("§a[VyeClient] §fSetting dikembalikan ke semula."), false);
        }
    }
}
