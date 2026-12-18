package com.proximageracao.luxury.module;

import com.proximageracao.luxury.config.Config;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public abstract class Module {
    public final String name, description; public final Category category;
    public enum Category { HUD, COMBAT, VISUAL, UTILITY }
    protected final MinecraftClient mc = MinecraftClient.getInstance();

    protected Module(String name, String description, Category c) { this.name = name; this.description = description; this.category = c; }

    public boolean isEnabled() { return Config.get().enabled.getOrDefault(name, false); }
    public void setEnabled(boolean b) { Config.get().enabled.put(name, b); Config.save(); }
    public void toggle() { setEnabled(!isEnabled()); }

    public float x() { return Config.get().hudX.getOrDefault(name, 6f); }
    public float y() { return Config.get().hudY.getOrDefault(name, 6f); }
    public void setPos(float x, float y) { Config.get().hudX.put(name, x); Config.get().hudY.put(name, y); }

    /** Largura/altura para o modo Edit HUD */
    public int width() { return 80; }
    public int height() { return 12; }

    public void tick() {}
    public void render(DrawContext ctx, float delta) {}
}
