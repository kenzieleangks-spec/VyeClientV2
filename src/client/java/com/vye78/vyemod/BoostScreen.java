package com.vye78.vyemod;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class BoostScreen extends Screen {

    public BoostScreen(Text title) {
        super(title);
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int y = 40;

        String[] mods = {"sodium", "immediatelyfast", "entityculling", "lithium", "ferritecore"};
        String[] names = {"Sodium", "ImmediatelyFast", "Entity Culling", "Lithium", "FerriteCore"};

        for (int i = 0; i < mods.length; i++) {
            boolean installed = isModLoaded(mods[i]);
            String status = installed ? "§aInstalled" : "§cNot Installed";
            this.addDrawableChild(ButtonWidget.builder(
                    Text.literal(names[i] + ": " + status),
                    btn -> {}
            ).dimensions(centerX - 120, y, 240, 20).build());
            y += 25;
        }

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("§7Install the mods above for real boost"),
                btn -> {}
        ).dimensions(centerX - 120, y + 10, 240, 20).build());

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("Back"),
                btn -> this.client.setScreen(new FeatureListScreen(Text.literal("VyeClient")))
        ).dimensions(centerX - 50, y + 45, 100, 20).build());
    }

    private boolean isModLoaded(String modId) {
        return FabricLoader.getInstance().isModLoaded(modId);
    }
}
