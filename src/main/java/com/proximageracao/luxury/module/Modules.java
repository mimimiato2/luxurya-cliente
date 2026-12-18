package com.proximageracao.luxury.module;

import com.proximageracao.luxury.module.Module.Category;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EquipmentSlot;
import java.util.*;

/** Registro + implementacao dos modulos HUD. */
public class Modules {
    public static final List<Module> ALL = new ArrayList<>();
    public static void register(Module m) { ALL.add(m); }

    // ---- CPS (usado por Clicks e Combo) ----
    public static final Deque<Long> LEFT = new ArrayDeque<>(), RIGHT = new ArrayDeque<>();
    public static void click(boolean left) { (left ? LEFT : RIGHT).add(System.currentTimeMillis()); }
    static int cps(Deque<Long> d) { long n = System.currentTimeMillis(); while (!d.isEmpty() && n - d.peek() > 1000) d.poll(); return d.size(); }

    // ---- Combo ----
    public static int combo = 0; public static long lastHit = 0;

    static void text(DrawContext c, Module m, String s) { c.drawTextWithShadow(m.mc.textRenderer, s, (int) m.x(), (int) m.y(), 0xFFFFFFFF); }

    public static void init() {
        register(new Module("Keystrokes", "Movement, clicks and space", Category.HUD) {
            public int width() { return 60; } public int height() { return 40; }
            public void render(DrawContext c, float d) {
                var o = mc.options; int x = (int) x(), y = (int) y();
                key(c, x + 20, y, "W", o.forwardKey.isPressed()); key(c, x, y + 20, "A", o.leftKey.isPressed());
                key(c, x + 20, y + 20, "S", o.backKey.isPressed()); key(c, x + 40, y + 20, "D", o.rightKey.isPressed());
            }
            void key(DrawContext c, int x, int y, String s, boolean on) {
                c.fill(x, y, x + 18, y + 18, on ? 0xCCFF1744 : 0x88000000);
                c.drawCenteredTextWithShadow(mc.textRenderer, s, x + 9, y + 5, 0xFFFFFF);
            }
        });
        register(new Module("Clicks", "Left and right CPS", Category.HUD) {
            public void render(DrawContext c, float d) { text(c, this, cps(LEFT) + " | " + cps(RIGHT) + " CPS"); }
        });
        register(new Module("FPS", "Frame rate", Category.HUD) {
            public void render(DrawContext c, float d) { text(c, this, mc.getCurrentFps() + " FPS"); }
        });
        register(new Module("Ping", "Server latency", Category.HUD) {
            public void render(DrawContext c, float d) {
                var e = mc.getNetworkHandler() == null || mc.player == null ? null : mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid());
                text(c, this, (e == null ? 0 : e.getLatency()) + " ms");
            }
        });
        register(new Module("Armor", "Durability by slot", Category.HUD) {
            public int height() { return 64; }
            public void render(DrawContext c, float d) {
                int i = 0;
                for (EquipmentSlot s : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
                    ItemStack st = mc.player.getEquippedStack(s);
                    int y = (int) y() + i++ * 16;
                    c.drawItem(st, (int) x(), y);
                    if (st.isDamageable()) c.drawTextWithShadow(mc.textRenderer, String.valueOf(st.getMaxDamage() - st.getDamage()), (int) x() + 20, y + 4, 0xFFFFFF);
                }
            }
        });
        register(new Module("Effects", "Active effects and timers", Category.HUD) {
            public void render(DrawContext c, float d) {
                int i = 0;
                for (StatusEffectInstance e : mc.player.getStatusEffects())
                    c.drawTextWithShadow(mc.textRenderer, e.getEffectType().value().getName().getString() + " " + (e.getDuration() / 20) + "s", (int) x(), (int) y() + 10 * i++, 0xFFFFFF);
            }
        });
        register(new Module("Coordinates", "Position, heading and biome", Category.HUD) {
            public int width() { return 120; }
            public void render(DrawContext c, float d) {
                var p = mc.player;
                text(c, this, String.format("XYZ %.1f %.1f %.1f  %s", p.getX(), p.getY(), p.getZ(), p.getHorizontalFacing().asString().toUpperCase()));
            }
        });
        register(new Module("Target HUD", "Health, armor and held items", Category.COMBAT) {
            public int width() { return 110; } public int height() { return 34; }
            public void render(DrawContext c, float d) {
                if (!(mc.targetedEntity instanceof net.minecraft.entity.LivingEntity t)) return;
                int x = (int) x(), y = (int) y();
                c.fill(x, y, x + 110, y + 34, 0xAA000000);
                c.drawTextWithShadow(mc.textRenderer, t.getName().getString(), x + 4, y + 4, 0xFFFFFF);
                float pct = Math.min(1f, t.getHealth() / t.getMaxHealth());
                c.fill(x + 4, y + 18, x + 4 + (int) (102 * pct), y + 24, 0xFFFF1744);
            }
        });
        register(new Module("Now Playing", "Cover art and media controls", Category.UTILITY) {});
        register(new Module("Movement", "Sprint and sneak status", Category.HUD) {
            public void render(DrawContext c, float d) {
                String s = mc.player.isSneaking() ? "[Sneaking]" : mc.player.isSprinting() ? "[Sprinting]" : "[Walking]";
                text(c, this, s);
            }
        });
        register(new Module("Combo", "Estimated hits and distance", Category.COMBAT) {
            public void render(DrawContext c, float d) {
                if (System.currentTimeMillis() - lastHit > 3000) combo = 0;
                text(c, this, "Combo: " + combo);
            }
        });
        register(new Module("Scoreboard", "Minecraft sidebar", Category.HUD) {}); // controlado via mixin no InGameHud (ver README)
        register(new Module("Totem Counter", "Inventory total and pops", Category.COMBAT) {
            public void render(DrawContext c, float d) {
                int n = 0; for (ItemStack s : mc.player.getInventory().main) if (s.isOf(net.minecraft.item.Items.TOTEM_OF_UNDYING)) n += s.getCount();
                if (mc.player.getOffHandStack().isOf(net.minecraft.item.Items.TOTEM_OF_UNDYING)) n++;
                text(c, this, "Totems: " + n);
            }
        });
        register(new Module("Inventory HUD", "Backpack contents", Category.HUD) {
            public int width() { return 164; } public int height() { return 56; }
            public void render(DrawContext c, float d) {
                int x = (int) x(), y = (int) y(); c.fill(x, y, x + 164, y + 56, 0x88000000);
                for (int i = 9; i < 36; i++) c.drawItem(mc.player.getInventory().getStack(i), x + 2 + ((i - 9) % 9) * 18, y + 2 + ((i - 9) / 9) * 18);
            }
        });
        register(new Module("Saturation", "On the vanilla hunger bar", Category.HUD) {
            public void render(DrawContext c, float d) { text(c, this, String.format("Sat %.1f", mc.player.getHungerManager().getSaturationLevel())); }
        });
        register(new Module("Time Dial", "Local world clock", Category.HUD) {
            public void render(DrawContext c, float d) { long t = (mc.world.getTimeOfDay() + 6000) % 24000; text(c, this, String.format("%02d:%02d", t / 1000, (t % 1000) * 60 / 1000)); }
        });
        register(new Module("Latency Graph", "Last 30 seconds", Category.HUD) {
            final int[] h = new int[30]; int t;
            public int width() { return 90; } public int height() { return 30; }
            public void tick() {
                if (++t % 20 != 0 || mc.player == null || mc.getNetworkHandler() == null) return;
                var e = mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid());
                System.arraycopy(h, 1, h, 0, 29); h[29] = e == null ? 0 : e.getLatency();
            }
            public void render(DrawContext c, float d) {
                int x = (int) x(), y = (int) y(); c.fill(x, y, x + 90, y + 30, 0x88000000);
                for (int i = 0; i < 30; i++) { int v = Math.min(28, h[i] / 5); c.fill(x + i * 3, y + 30 - v, x + i * 3 + 2, y + 30, 0xFFFF1744); }
            }
        });
        register(new Module("Waypoint", "A local marker in your world", Category.UTILITY) {});
        register(new Module("Custom Totems", "Select a local totem skin", Category.VISUAL) {});
        register(new Module("Totem Pops", "Activation and particle colors", Category.VISUAL) {});
        register(new Module("3D Swords", "Custom sword models", Category.VISUAL) {});
        register(new Module("View Model", "Hand position, scale and swing", Category.VISUAL) {});
        register(new Module("Motion Blur", "Smooth motion", Category.VISUAL) {});
        register(new Module("Time Changer", "Client-side world time", Category.VISUAL) {});
        register(new Module("Drop Prevention", "Blocks accidental item drops", Category.UTILITY) {});
    }
}
