package me.desht.modularrouters.client.gui.module;

import me.desht.modularrouters.client.gui.widgets.button.InfoButton;
import me.desht.modularrouters.container.Extruder2ModuleMenu;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class ExtruderModule2Screen extends AbstractModuleScreen<Extruder2ModuleMenu> {
    public ExtruderModule2Screen(Extruder2ModuleMenu container, Inventory inv, Component displayName) {
        super(container, inv, displayName);
    }

    @Override
    public void init() {
        super.init();

        addRenderableWidget(new InfoButton(leftPos + 173, topPos + 70, "extruder2.template"));

        getMouseOverHelp().addHelpRegion(leftPos + 128, topPos + 16, leftPos + 181, topPos + 69, "modularrouters.guiText.popup.extruder2.template");
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor graphics) {
        super.extractBackground(graphics);
        graphics.blit(GuiPipeline.TEXTURED, GUI_TEXTURE, leftPos + 128, topPos + 16, 202, 52, 54, 54, 256, 256, getGuiBackgroundTint().getRGB());

    }
}
