package com.proximageracao.luxury.gui;

import com.proximageracao.luxury.config.Config;
import net.minecraft.client.gui.DrawContext;

/** Custom Totems: abas 2D (cutouts) / 3D. Texturas: assets/luxury/textures/totem/2d/<nome>.png */
public class TotemScreenPart {
    public static final String[] CUTOUTS = {"SPLIT", "WARDEN", "SANTA", "PENGUIN", "FINN", "BATMAN", "SASUKE", "MELIODAS", "ONI MASK"};

    public static void render(MainScreen s, DrawContext c, int mx, int my, int x0, int y0) {
        var cfg = Config.get();
        c.drawTextWithShadow(s.getTextRenderer(), "Custom Totems", x0, y0 - 10, Theme.TEXT);
        c.fill(x0 + 160, y0 - 12, x0 + 230, y0 + 4, !cfg.totem3D ? 0x88FF1744 : Theme.CARD);
        c.drawCenteredTextWithShadow(s.getTextRenderer(), "2D / " + CUTOUTS.length, x0 + 195, y0 - 8, Theme.TEXT);
        c.fill(x0 + 236, y0 - 12, x0 + 306, y0 + 4, cfg.totem3D ? 0x88FF1744 : Theme.CARD);
        c.drawCenteredTextWithShadow(s.getTextRenderer(), "3D / 48", x0 + 271, y0 - 8, Theme.TEXT);
        for (int i = 0; i < CUTOUTS.length; i++) {
            int x = x0 + (i % 3) * 80, y = y0 + 12 + (i / 3) * 70;
            boolean sel = CUTOUTS[i].equals(cfg.totem);
            c.fill(x, y, x + 76, y + 66, sel ? 0x88FF1744 : Theme.CARD);
            c.drawCenteredTextWithShadow(s.getTextRenderer(), CUTOUTS[i], x + 38, y + 54, Theme.TEXT);
        }
    }
    public static boolean click(double mx, double my, int x0, int y0) {
        if (my > y0 - 12 && my < y0 + 4) { if (mx > x0 + 160 && mx < x0 + 230) Config.get().totem3D = false; else if (mx > x0 + 236 && mx < x0 + 306) Config.get().totem3D = true; Config.save(); return true; }
        for (int i = 0; i < CUTOUTS.length; i++) {
            int x = x0 + (i % 3) * 80, y = y0 + 12 + (i / 3) * 70;
            if (mx > x && mx < x + 76 && my > y && my < y + 66) { Config.get().totem = CUTOUTS[i]; Config.save(); return true; }
        }
        return false;
    }
}
