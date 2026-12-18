package com.proximageracao.luxury.gui;

import com.proximageracao.luxury.config.Config;
import net.minecraft.client.gui.DrawContext;

/** 3D Swords: lista de modelos globais + preview (1a/3a pessoa). Modelos JSON: assets/luxury/models/item/sword/<nome>.json */
public class SwordScreenPart {
    public static final String[] MODELS = {"ORIGINAL", "BAYONET", "BUTTERFLY", "KARAMBIT", "KATANA", "STILETTO", "HUNTSMAN", "BOWIE", "DAGGER", "CRESCENT"};

    public static void render(MainScreen s, DrawContext c, int mx, int my, int x0, int y0) {
        c.drawTextWithShadow(s.getTextRenderer(), "3D Swords   Global model: " + Config.get().swordModel, x0, y0 - 10, Theme.TEXT);
        for (int i = 0; i < MODELS.length; i++) {
            int y = y0 + 8 + i * 17; boolean sel = MODELS[i].equals(Config.get().swordModel);
            c.fill(x0, y, x0 + 220, y + 15, sel ? 0x88FF1744 : Theme.CARD);
            c.drawCenteredTextWithShadow(s.getTextRenderer(), MODELS[i], x0 + 110, y + 4, Theme.TEXT);
        }
        c.fill(x0 + 230, y0 + 8, x0 + 330, y0 + 170, Theme.CARD);
        c.drawCenteredTextWithShadow(s.getTextRenderer(), "MODEL PREVIEW", x0 + 280, y0 + 12, Theme.ACCENT);
        // TODO: renderizar o modelo girando com DrawContext.drawItem + matrizes (ver README)
    }
    public static boolean click(double mx, double my, int x0, int y0) {
        for (int i = 0; i < MODELS.length; i++) { int y = y0 + 8 + i * 17; if (mx > x0 && mx < x0 + 220 && my > y && my < y + 15) { Config.get().swordModel = MODELS[i]; Config.save(); return true; } }
        return false;
    }
}
