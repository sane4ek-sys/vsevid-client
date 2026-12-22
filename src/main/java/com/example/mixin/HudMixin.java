package com.example.mixin;

import com.example.module.Module;
import com.example.module.ModuleManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public class HudMixin {
    @Inject(method = "render", at = @At("RETURN"))
    private void onRender(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.options.hudHidden) return;

        context.drawTextWithShadow(mc.textRenderer, "VsevidClient", 6, 6, 0xFFAA00FF);

        int y = 20;
        for (Module m : ModuleManager.MODULES) {
            if (m.isEnabled()) {
                context.drawTextWithShadow(mc.textRenderer, "• " + m.getName(), 6, y, 0xFF00FFAA);
                y += 12;
            }
        }
    }
}
