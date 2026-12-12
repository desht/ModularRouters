package me.desht.modularrouters.core.client;

import com.mojang.serialization.MapCodec;
import me.desht.modularrouters.ModularRouters;
import me.desht.modularrouters.client.item.ModuleTintSource;
import net.minecraft.client.color.item.ItemTintSource;
import net.minecraft.client.core.registries.ClientRegistries;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItemTintSources {
    public static final DeferredRegister<MapCodec<? extends ItemTintSource>> TINT_SOURCES
            = DeferredRegister.create(ClientRegistries.ITEM_TINT_SOURCE_TYPE, ModularRouters.MODID);

    static {
        TINT_SOURCES.register("module_tint", () -> ModuleTintSource.CODEC);
    }
}
