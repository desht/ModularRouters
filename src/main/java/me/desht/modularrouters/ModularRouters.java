package me.desht.modularrouters;

import me.desht.modularrouters.config.ConfigHolder;
import me.desht.modularrouters.core.*;
import me.desht.modularrouters.datagen.*;
import me.desht.modularrouters.integration.IntegrationHandler;
import me.desht.modularrouters.network.NetworkHandler;
import me.desht.modularrouters.util.ModNameCache;
import me.desht.modularrouters.util.WildcardedRLMatcher;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.common.util.Lazy;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(ModularRouters.MODID)
public class ModularRouters {
    public static final String MODID = "modularrouters";
    public static final String MODNAME = "Modular Routers";

    public static final Logger LOGGER = LogManager.getLogger(MODNAME);

    private static final Lazy<WildcardedRLMatcher> dimensionBlacklist = Lazy.of(() ->
            new WildcardedRLMatcher(ConfigHolder.common.module.dimensionBlacklist.get())
    );

    public ModularRouters(ModContainer container, IEventBus modBus) {
        ConfigHolder.init(container, modBus);

        modBus.addListener(this::commonSetup);
        modBus.addListener(this::registerCaps);
        modBus.addListener(NetworkHandler::register);

        IntegrationHandler.onModConstruction(modBus);

        registerDeferred(modBus);
    }

    private static void registerDeferred(IEventBus modBus) {
        ModBlocks.BLOCKS.register(modBus);
        ModItems.ITEMS.register(modBus);
        ModBlockEntities.BLOCK_ENTITIES.register(modBus);
        ModMenuTypes.MENUS.register(modBus);
        ModSounds.SOUNDS.register(modBus);
        ModRecipes.RECIPES.register(modBus);
        ModCreativeModeTabs.TABS.register(modBus);
        ModDataComponents.COMPONENTS.register(modBus);
    }

    private void registerCaps(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(Capabilities.Item.BLOCK,
                ModBlockEntities.MODULAR_ROUTER.get(),
                (be, _) -> be.getBuffer());

        event.registerBlockEntity(Capabilities.Fluid.BLOCK,
                ModBlockEntities.MODULAR_ROUTER.get(),
                (be, _) -> be.getFluidHandler());

        event.registerBlockEntity(Capabilities.Energy.BLOCK,
                ModBlockEntities.MODULAR_ROUTER.get(),
                (be, _) -> be.getEnergyStorage());
    }

    public static WildcardedRLMatcher getDimensionBlacklist() {
        return dimensionBlacklist.get();
    }

    public static void clearDimensionBlacklist() {
        dimensionBlacklist.invalidate();
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        LOGGER.info(MODNAME + " is loading!");

        event.enqueueWork(() -> {
            IntegrationHandler.onCommonSetup();
            ModNameCache.init();
        });
    }

    @EventBusSubscriber
    public static class DataGenerators {
        @SubscribeEvent
        public static void gatherRegistries(GatherDataRegistryEntriesEvent event) {
            event.add(ModRecipeProvider.create());
            event.add(Registries.LOOT_TABLE, new ModLootTableProvider());
        }

        @SubscribeEvent
        public static void gatherData(GatherDataEvent.Client event) {
            event.addProvider(ModBlockTagsProvider::new);
            event.addProvider(ModItemTagsProvider::new);
            event.addProvider(ModEntityTypeTagsProvider::new);
            event.addProvider(ModModelProvider::new);
        }
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MODID, path);
    }
}
