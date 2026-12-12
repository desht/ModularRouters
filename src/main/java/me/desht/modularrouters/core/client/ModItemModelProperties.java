package me.desht.modularrouters.core.client;

import me.desht.modularrouters.ModularRouters;
import me.desht.modularrouters.client.item.DistributorModeProperty;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.item.properties.select.SelectItemModelProperty;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItemModelProperties {
    public static final DeferredRegister<SelectItemModelProperty.Type<?,?>> SELECT_TYPES
            = DeferredRegister.create(ClientRegistries.SELECT_ITEM_MODEL_PROPERTY_TYPE, ModularRouters.MODID);

    static {
        SELECT_TYPES.register("distributor_mode", () -> DistributorModeProperty.TYPE);
    }
}
