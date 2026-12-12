package me.desht.modularrouters.core.client;

import me.desht.modularrouters.ModularRouters;
import me.desht.modularrouters.client.render.blockentity.ModularRouterBER;
import me.desht.modularrouters.core.ModBlockEntities;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;

public class ModBlockEntityRenderers {
    public static final DependentDeferredRegister.BlockEntityRenderers BLOCK_ENTITY_RENDERERS
            = DependentDeferredRegister.createBlockEntityRenderers(ModularRouters.MODID);

    static {
        BLOCK_ENTITY_RENDERERS.registerRenderer(ModBlockEntities.MODULAR_ROUTER, ModularRouterBER::new);
    }
}
