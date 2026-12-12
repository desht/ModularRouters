package me.desht.modularrouters.core.client;

import me.desht.modularrouters.ModularRouters;
import me.desht.modularrouters.client.gui.ModularRouterScreen;
import me.desht.modularrouters.client.gui.filter.BulkItemFilterScreen;
import me.desht.modularrouters.client.gui.filter.ModFilterScreen;
import me.desht.modularrouters.client.gui.filter.TagFilterScreen;
import me.desht.modularrouters.client.gui.module.*;
import me.desht.modularrouters.core.ModMenuTypes;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;

public class ModMenuScreens {
    public static final DependentDeferredRegister.MenuScreen MENU_SCREENS
            = DependentDeferredRegister.createMenuScreens(ModularRouters.MODID);

    static {
        MENU_SCREENS.registerScreen(ModMenuTypes.ROUTER_MENU, ModularRouterScreen::new);

        MENU_SCREENS.registerScreen(ModMenuTypes.BASE_MODULE_MENU, SimpleModuleScreen::new);
        MENU_SCREENS.registerScreen(ModMenuTypes.ACTIVATOR_MENU, ActivatorModuleScreen::new);
        MENU_SCREENS.registerScreen(ModMenuTypes.BREAKER_MENU, BreakerModuleScreen::new);
        MENU_SCREENS.registerScreen(ModMenuTypes.DETECTOR_MENU, DetectorModuleScreen::new);
        MENU_SCREENS.registerScreen(ModMenuTypes.ENERGY_DISTRIBUTOR_MENU, EnergyDistributorModuleScreen::new);
        MENU_SCREENS.registerScreen(ModMenuTypes.DISTRIBUTOR_MENU, DistributorModuleScreen::new);
        MENU_SCREENS.registerScreen(ModMenuTypes.EXTRUDER2_MENU, ExtruderModule2Screen::new);
        MENU_SCREENS.registerScreen(ModMenuTypes.FLINGER_MENU, FlingerModuleScreen::new);
        MENU_SCREENS.registerScreen(ModMenuTypes.FLUID_MENU, FluidModuleScreen::new);
        MENU_SCREENS.registerScreen(ModMenuTypes.PLAYER_MENU, PlayerModuleScreen::new);
        MENU_SCREENS.registerScreen(ModMenuTypes.VACUUM_MENU, VacuumModuleScreen::new);

        MENU_SCREENS.registerScreen(ModMenuTypes.BULK_FILTER_MENU, BulkItemFilterScreen::new);
        MENU_SCREENS.registerScreen(ModMenuTypes.MOD_FILTER_MENU, ModFilterScreen::new);
        MENU_SCREENS.registerScreen(ModMenuTypes.TAG_FILTER_MENU, TagFilterScreen::new);
    }
}

