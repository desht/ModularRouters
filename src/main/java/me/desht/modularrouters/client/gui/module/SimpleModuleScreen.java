package me.desht.modularrouters.client.gui.module;

import me.desht.modularrouters.container.ModuleMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class SimpleModuleScreen extends AbstractModuleScreen<ModuleMenu> {
    public SimpleModuleScreen(ModuleMenu container, Inventory inventory, Component displayName) {
        super(container, inventory, displayName);
    }
}
