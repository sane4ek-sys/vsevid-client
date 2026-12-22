package com.example.mixin;

import com.example.module.Module;
import com.example.module.ModuleManager;
import com.example.ui.ClickGuiScreen;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftClient.class)
public class ClientTickMixin {
    private final boolean[] keys = new boolean[512];

    @Inject(method = "tick", at = @At("HEAD"))
    private void onTick(CallbackInfo ci) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.currentScreen != null) return;

        long handle = mc.getWindow().getHandle();

        boolean rShift = InputUtil.isKeyPressed(handle, GLFW.GLFW_KEY_RIGHT_SHIFT);
        if (rShift && !keys[GLFW.GLFW_KEY_RIGHT_SHIFT]) {
            mc.setScreen(new ClickGuiScreen());
        }
        keys[GLFW.GLFW_KEY_RIGHT_SHIFT] = rShift;

        for (Module m : ModuleManager.MODULES) {
            boolean pressed = InputUtil.isKeyPressed(handle, m.getKey());
            if (pressed && !keys[m.getKey()]) {
                m.toggle();
            }
            keys[m.getKey()] = pressed;
        }

        ModuleManager.onTick();
    }
}
