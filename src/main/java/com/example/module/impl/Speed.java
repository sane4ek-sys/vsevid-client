package com.example.module.impl;

import com.example.module.Module;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;

public class Speed extends Module {
    public Speed() {
        super("Speed", Category.MOVEMENT, GLFW.GLFW_KEY_V);
    }

    @Override
    public void onTick() {
        if (mc.player == null) return;
        if (mc.player.forwardSpeed != 0 || mc.player.sidewaysSpeed != 0) {
            if (mc.player.isOnGround()) {
                mc.player.jump();
            }
            Vec3d vel = mc.player.getVelocity();
            mc.player.setVelocity(vel.x * 1.15, vel.y, vel.z * 1.15);
        }
    }
}
