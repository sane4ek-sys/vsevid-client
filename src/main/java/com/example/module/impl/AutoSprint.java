package com.example.module.impl;

import com.example.module.Module;
import org.lwjgl.glfw.GLFW;

public class AutoSprint extends Module {
    public AutoSprint() {
        super("AutoSprint", Category.MOVEMENT, GLFW.GLFW_KEY_N);
    }

    @Override
    public void onTick() {
        if (mc.player != null && mc.options.forwardKey.isPressed()) {
            mc.player.setSprinting(true);
        }
    }
}
