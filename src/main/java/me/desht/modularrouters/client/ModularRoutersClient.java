package me.desht.modularrouters.client;

import it.unimi.dsi.fastutil.ints.IntList;
import me.desht.modularrouters.ModularRouters;
import me.desht.modularrouters.block.tile.ICamouflageable;
import me.desht.modularrouters.client.gui.MouseOverHelp;
import me.desht.modularrouters.client.gui.filter.FilterScreenFactory;
import me.desht.modularrouters.client.gui.filter.InspectionFilterScreen;
import me.desht.modularrouters.client.gui.filter.RegexFilterScreen;
import me.desht.modularrouters.client.model.ModelBakeEventHandler;
import me.desht.modularrouters.client.render.ModRenderPipelines;
import me.desht.modularrouters.client.render.ModuleTargetRenderer;
import me.desht.modularrouters.core.ModBlocks;
import me.desht.modularrouters.core.ModItems;
import me.desht.modularrouters.core.client.ModBlockEntityRenderers;
import me.desht.modularrouters.core.client.ModItemModelProperties;
import me.desht.modularrouters.core.client.ModItemTintSources;
import me.desht.modularrouters.core.client.ModMenuScreens;
import me.desht.modularrouters.network.messages.RouterSettingsMessage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderPassLayouts;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.client.event.RegisterRenderPipelinesEvent;
import net.neoforged.neoforge.client.extensions.common.IClientBlockExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.client.network.event.RegisterClientPayloadHandlersEvent;
import net.neoforged.neoforge.common.NeoForge;

import java.util.List;

@Mod(value = ModularRouters.MODID, dist = Dist.CLIENT)
public class ModularRoutersClient {
    public ModularRoutersClient(ModContainer container, IEventBus modBus) {
        modBus.addListener(this::onClientSetup);
        modBus.addListener(this::registerBlockColorHandlers);
        modBus.addListener(this::registerRenderPipelines);
        modBus.addListener(this::registerClientNetwork);
        modBus.addListener(this::registerClientExtensions);
        modBus.addListener(KeyBindings::registerKeyBindings);
        modBus.addListener(ModelBakeEventHandler::onModelBake);
        ModuleTargetRenderer.addEventListeners();

        NeoForge.EVENT_BUS.register(MouseOverHelp.class);

        ModBlockEntityRenderers.BLOCK_ENTITY_RENDERERS.register(modBus);
        ModMenuScreens.MENU_SCREENS.register(modBus);
        ModItemTintSources.TINT_SOURCES.register(modBus);
        ModItemModelProperties.SELECT_TYPES.register(modBus);

        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    private void registerRenderPipelines(RegisterRenderPipelinesEvent event) {
        event.registerStaticPipeline(ModRenderPipelines.DEBUG_QUADS_NO_DEPTH, RenderPassLayouts.COLOR_DEPTH);
        event.registerStaticPipeline(ModRenderPipelines.LINES_NO_DEPTH, RenderPassLayouts.COLOR_DEPTH);
    }

    private void onClientSetup(FMLClientSetupEvent event) {
        FilterScreenFactory.registerGuiHandler(ModItems.INSPECTION_FILTER.get(), InspectionFilterScreen::new);
        FilterScreenFactory.registerGuiHandler(ModItems.REGEX_FILTER.get(), RegexFilterScreen::new);
    }

    private void registerBlockColorHandlers(RegisterColorHandlersEvent.BlockTintSources event) {
        // empty list: see COLOR_TINT_EXT
        event.register(List.of(), ModBlocks.MODULAR_ROUTER.get(), ModBlocks.TEMPLATE_FRAME.get());
    }

    private void registerClientExtensions(RegisterClientExtensionsEvent event) {
        event.registerBlock(COLOR_TINT_EXT, ModBlocks.MODULAR_ROUTER.get(), ModBlocks.TEMPLATE_FRAME.get());
    }

    public void registerClientNetwork(final RegisterClientPayloadHandlersEvent event) {
        event.register(RouterSettingsMessage.TYPE, RouterSettingsMessage::handleData);
    }

    public static final IClientBlockExtensions COLOR_TINT_EXT = new IClientBlockExtensions() {
        @Override
        public void collectDynamicTintValues(BlockState state, BlockAndTintGetter level, BlockPos pos, IntList tintValues) {
            if (level.getBlockEntity(pos) instanceof ICamouflageable c && c.getCamouflage() instanceof BlockState camoState) {
                for (var tintSource : Minecraft.getInstance().getBlockColors().getTintSources(camoState)) {
                    tintValues.add(tintSource.colorInWorld(camoState, level, pos));
                }
            }
        }
    };
}
