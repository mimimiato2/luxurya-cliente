package com.proximageracao.luxury.gui;

import com.proximageracao.luxury.config.Config;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;

/** Wallpapers: coloque PNGs em assets/luxury/textures/gui/bg/<nome>.png (16:9). Local GIF: config/luxury/background.gif */
public class BackgroundManager {
    public static final String[] NAMES = {"Coast", "Shinobi", "Moonrise", "Heaven", "Crimson", "Rio", "Faith", "Grin", "Scarface"};

    public static void draw(DrawContext c, int x, int y, int w, int h) {
        c.fill(x, y, x + w, y + h, 0xFF0C0C10);
        int i = Config.get().backgroundIndex;
        if (i >= 0 && i < NAMES.length) {
            Identifier id = Identifier.of("luxury", "textures/gui/bg/" + NAMES[i].toLowerCase() + ".png");
            if (MinecraftClient.getInstance().getResourceManager().getResource(id).isPresent())
                c.drawTexture(id, x, y, 0, 0, w, h, w, h);
        }
        int a = (int) (Config.get().backgroundShade / 100f * 255);
        c.fill(x, y, x + w, y + h, (Math.min(255, a + 100) << 24));
    }

    public static void renderPicker(MainScreen s, DrawContext c, int mx, int my, int x0, int y0) {
        c.drawTextWithShadow(s.getTextRenderer(), "Backgrounds", x0, y0 - 10, Theme.TEXT);
        for (int i = 0; i <= NAMES.length; i++) {
            int x = x0 + (i % 5) * 92, y = y0 + 8 + (i / 5) * 62;
            boolean sel = i == Config.get().backgroundIndex;
            c.fill(x, y, x + 88, y + 56, Theme.CARD);
            if (sel) c.drawBorder(x, y, 88, 56, Theme.ACCENT);
            c.drawCenteredTextWithShadow(s.getTextRenderer(), i < NAMES.length ? NAMES[i] : "+ Local GIF", x + 44, y + 44, sel ? Theme.ACCENT : Theme.TEXT);
        }
        // slider "Background shade"
        int sy = y0 + 140; c.fill(x0, sy, x0 + 400, sy + 4, 0xFF444450);
        int kx = x0 + Config.get().backgroundShade * 4; c.fill(x0, sy, kx, sy + 4, Theme.ACCENT); c.fill(kx - 3, sy - 3, kx + 3, sy + 7, Theme.TEXT);
        c.drawTextWithShadow(s.getTextRenderer(), "Background shade  " + Config.get().backgroundShade, x0, sy - 14, Theme.TEXT);
    }

    public static boolean click(double mx, double my, int x0, int y0) {
        for (int i = 0; i <= NAMES.length; i++) {
            int x = x0 + (i % 5) * 92, y = y0 + 8 + (i / 5) * 62;
            if (mx > x && mx < x + 88 && my > y && my < y + 56) { Config.get().backgroundIndex = i; Config.save(); return true; }
        }
        int sy = y0 + 140;
        if (my > sy - 6 && my < sy + 10 && mx >= x0 && mx <= x0 + 400) { Config.get().backgroundShade = (int) ((mx - x0) / 4); Config.save(); return true; }
        return false;
    }
}
