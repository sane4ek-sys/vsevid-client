package com.example.module.impl;

import com.example.module.Module;
import org.lwjgl.glfw.GLFW;

public class FullBright extends Module {
    public FullBright() {
        super("FullBright", Category.RENDER, GLFW.GLFW_KEY_B);
    }

    @Override
    public void onTick() {
        if (mc.options != null) {
            mc.options.getGamma().setValue(16.0);
        }
    }

    @Override
    public void onDisable() {
        if (mc.options != null) {
            mc.options.getGamma().setValue(1.0);
        }
    }
}
