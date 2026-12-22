package com.example.module.impl;

import com.example.module.Module;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import org.lwjgl.glfw.GLFW;

public class Criticals extends Module {
    public Criticals() {
        super("Criticals", Category.COMBAT, GLFW.GLFW_KEY_K);
    }

    @Override
    public void onTick() {
        if (mc.player != null && mc.player.isOnGround() && mc.options.attackKey.isPressed()) {
            double x = mc.player.getX();
            double y = mc.player.getY();
            double z = mc.player.getZ();
            mc.player.networkHandler.sendPacket(new PlayerMoveC2SPacket.PositionAndOnGround(x, y + 0.0625, z, false, mc.player.horizontalCollision));
            mc.player.networkHandler.sendPacket(new PlayerMoveC2SPacket.PositionAndOnGround(x, y, z, false, mc.player.horizontalCollision));
        }
    }
}
