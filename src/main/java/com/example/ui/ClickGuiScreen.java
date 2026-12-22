package com.example.ui;

import com.example.module.Module;
import com.example.module.ModuleManager;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class ClickGuiScreen extends Screen {
    public ClickGuiScreen() {
        super(Text.literal("VsevidClient GUI"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);
        int x = 30;
        for (Module.Category cat : Module.Category.values()) {
            context.fill(x, 25, x + 110, 42, 0xFF8800FF);
            context.drawTextWithShadow(this.textRenderer, cat.title, x + 6, 30, 0xFFFFFF);

            int y = 44;
            for (Module m : ModuleManager.MODULES) {
                if (m.getCategory() == cat) {
                    int color = m.isEnabled() ? 0xFF00AA66 : 0xCC1A1A1A;
                    context.fill(x, y, x + 110, y + 16, color);
                    context.drawTextWithShadow(this.textRenderer, m.getName(), x + 6, y + 4, 0xFFFFFF);
                    y += 18;
                }
            }
            x += 120;
        }
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        int x = 30;
        for (Module.Category cat : Module.Category.values()) {
            int y = 44;
            for (Module m : ModuleManager.MODULES) {
                if (m.getCategory() == cat) {
                    if (mouseX >= x && mouseX <= x + 110 && mouseY >= y && mouseY <= y + 16 && button == 0) {
                        m.toggle();
                        return true;
                    }
                    y += 18;
                }
            }
            x += 120;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
