package com.proximageracao.luxury;

import com.proximageracao.luxury.config.Config;
import com.proximageracao.luxury.gui.MainScreen;
import com.proximageracao.luxury.module.*;
import com.proximageracao.luxury.module.Module;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class LuxuryClient implements ClientModInitializer {
    static KeyBinding openGui;
    @Override public void onInitializeClient() {
        Config.load(); Modules.init();
        openGui = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.luxury.gui", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, "category.luxury"));
        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            while (openGui.wasPressed()) mc.setScreen(new MainScreen());
            if (mc.player == null) return;
            for (Module m : Modules.ALL) if (m.isEnabled()) m.tick();
        });
        HudRenderCallback.EVENT.register((ctx, tick) -> {
            var mc = net.minecraft.client.MinecraftClient.getInstance();
            if (mc.player == null || mc.world == null || mc.currentScreen != null) return;
            for (Module m : Modules.ALL) if (m.isEnabled()) m.render(ctx, tick.getTickDelta(true));
        });
    }
}
