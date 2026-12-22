package com.example.module.impl;

import com.example.module.Module;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.glfw.GLFW;

public class KillAura extends Module {
    public float range = 6.0f;

    public KillAura() {
        super("KillAura", Category.COMBAT, GLFW.GLFW_KEY_R);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null || mc.interactionManager == null) return;
        if (mc.player.getAttackCooldownProgress(0.5f) < 1.0f) return;

        for (Entity entity : mc.world.getEntities()) {
            if (entity instanceof LivingEntity target && target != mc.player && target.isAlive()) {
                if (mc.player.distanceTo(target) <= range) {
                    rotateTo(target);
                    mc.interactionManager.attackEntity(mc.player, target);
                    mc.player.swingHand(Hand.MAIN_HAND);
                }
            }
        }
    }

    private void rotateTo(Entity target) {
        double dx = target.getX() - mc.player.getX();
        double dy = (target.getY() + target.getEyeHeight(target.getPose())) - mc.player.getEyeY();
        double dz = target.getZ() - mc.player.getZ();
        double dist = Math.sqrt(dx * dx + dz * dz);

        float yaw = (float) (MathHelper.atan2(dz, dx) * (180.0 / Math.PI)) - 90.0f;
        float pitch = (float) -(MathHelper.atan2(dy, dist) * (180.0 / Math.PI));

        mc.player.setYaw(yaw);
        mc.player.setPitch(pitch);
    }
}
