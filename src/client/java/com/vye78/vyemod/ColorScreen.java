package com.vye78.vyemod;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class ColorScreen extends Screen {

    private static final String[] COLOR_NAMES = {
            "§cRed", "§aGreen", "§9Blue", "§eYellow",
            "§bCyan", "§dMagenta", "§fWhite", "§7Gray"
    };

    private static final int[] COLOR_VALUES = {
            0xFF0000, 0x00FF00, 0x0000FF, 0xFFFF00,
            0x00FFFF, 0xFF00FF, 0xFFFFFF, 0x808080
    };

    public ColorScreen(Text title) {
        super(title);
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int startY = 50;

        for (int i = 0; i < COLOR_NAMES.length; i++) {
            final int color = COLOR_VALUES[i];
            int x = centerX - 160 + (i % 2) * 165;
            int y = startY + (i / 2) * 30;

            this.addDrawableChild(ButtonWidget.builder(
                    Text.literal(COLOR_NAMES[i]),
                    btn -> {
                        VyeModClient.outlineColor = color;
                        VyeModClient.saveConfig();
                    }
            ).dimensions(x, y, 155, 20).build());
        }

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("Back"),
                btn -> this.client.setScreen(new FeatureListScreen(Text.literal("VyeClient")))
        ).dimensions(centerX - 50, startY + 140, 100, 20).build());
    }
}
