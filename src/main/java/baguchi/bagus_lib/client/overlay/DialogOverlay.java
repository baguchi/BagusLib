package baguchi.bagus_lib.client.overlay;

import baguchi.bagus_lib.util.DialogHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.WinScreen;
import net.neoforged.neoforge.client.gui.HudLayer;

public class DialogOverlay implements HudLayer {

    @Override
    public void render(GuiGraphicsExtractor guiGraphics) {
        if (!(Minecraft.getInstance().gui.screen() instanceof WinScreen)) {
            DialogHandler.INSTANCE.renderDialogue(guiGraphics, guiGraphics.partialTicks(), Minecraft.getInstance().gui.hud.getGuiTicks());
        }
    }
}
