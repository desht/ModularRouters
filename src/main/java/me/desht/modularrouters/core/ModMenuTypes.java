package me.desht.modularrouters.core;

import me.desht.modularrouters.ModularRouters;
import me.desht.modularrouters.container.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.network.ExtendedMenuSupplier;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModMenuTypes {
    public static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(Registries.MENU, ModularRouters.MODID);

    public static final DeferredHolder<MenuType<?>, MenuType<RouterMenu>> ROUTER_MENU
            = register("modular_router", RouterMenu::new);

    public static final DeferredHolder<MenuType<?>, MenuType<ModuleMenu>> BASE_MODULE_MENU
            = register("module_basic", ModuleMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<ModuleMenu>> ACTIVATOR_MENU
            = register("module_activator", ModuleMenuFactories::createActivatorMenu);
    public static final DeferredHolder<MenuType<?>, MenuType<ModuleMenu>> BREAKER_MENU
            = register("module_breaker", ModuleMenuFactories::createBreakerMenu);
    public static final DeferredHolder<MenuType<?>, MenuType<ModuleMenu>> DETECTOR_MENU
            = register("module_detector", ModuleMenuFactories::createDetectorMenu);
    public static final DeferredHolder<MenuType<?>, MenuType<ModuleMenu>> DISTRIBUTOR_MENU
            = register("module_distributor", ModuleMenuFactories::createDistributorMenu);
    public static final DeferredHolder<MenuType<?>, MenuType<ModuleMenu>> ENERGY_DISTRIBUTOR_MENU
            = register("moduleenergy_distributor", ModuleMenuFactories::createEnergyDistributorMenu);
    public static final DeferredHolder<MenuType<?>, MenuType<Extruder2ModuleMenu>> EXTRUDER2_MENU
            = register("module_extruder_2", ModuleMenuFactories::createExtruder2Menu);
    public static final DeferredHolder<MenuType<?>, MenuType<ModuleMenu>> FLINGER_MENU
            = register("module_flinger", ModuleMenuFactories::createFlingerMenu);
    public static final DeferredHolder<MenuType<?>, MenuType<ModuleMenu>> FLUID_MENU
            = register("module_fluid", ModuleMenuFactories::createFluidMenu);
    public static final DeferredHolder<MenuType<?>, MenuType<ModuleMenu>> PLAYER_MENU
            = register("module_player", ModuleMenuFactories::createPlayerMenu);
    public static final DeferredHolder<MenuType<?>, MenuType<ModuleMenu>> VACUUM_MENU
            = register("module_vacuum", ModuleMenuFactories::createVacuumMenu);

    public static final DeferredHolder<MenuType<?>, MenuType<BulkItemFilterMenu>> BULK_FILTER_MENU
            = register("bulk_item_filter", BulkItemFilterMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<ModFilterMenu>> MOD_FILTER_MENU
            = register("mod_filter", ModFilterMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<TagFilterMenu>> TAG_FILTER_MENU
            = register("tag_filter", TagFilterMenu::new);

    private static <C extends AbstractContainerMenu, T extends MenuType<C>> DeferredHolder<MenuType<?>, MenuType<C>> register(String name, ExtendedMenuSupplier<? extends C> xms) {
        //noinspection unchecked
        return MENUS.register(name, () -> (T) IMenuTypeExtension.create(xms));
    }
}