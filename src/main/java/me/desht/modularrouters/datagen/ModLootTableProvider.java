package me.desht.modularrouters.datagen;

import me.desht.modularrouters.core.ModBlocks;
import me.desht.modularrouters.core.ModDataComponents;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.CopyComponentsFunction;
import net.minecraft.world.level.storage.loot.functions.CopyNameFunction;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.ExplosionCondition;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import java.util.List;
import java.util.Set;

public class ModLootTableProvider extends LootTableProvider {
    public ModLootTableProvider() {
        super(Set.of(), List.of(new LootTableProvider.SubProviderEntry(ModularRoutersBlockLoot::new, LootContextParamSets.BLOCK)));
    }

    public static class ModularRoutersBlockLoot extends BlockLootSubProvider {
        public ModularRoutersBlockLoot(LootTableSubProvider.Context ctx) {
            super(Set.of(), FeatureFlags.DEFAULT_FLAGS, ctx);
        }

        @Override
        protected Iterable<Block> getKnownBlocks() {
            return List.of(ModBlocks.MODULAR_ROUTER.get());
        }

        @Override
        protected void generate() {
            Block router = ModBlocks.MODULAR_ROUTER.get();
            LootPool.Builder builder = LootPool.lootPool()
                    .when(ExplosionCondition.survivesExplosion())
                    .setRolls(ContextIntProviders.exactly(1))
                    .add(LootItem.lootTableItem(router)
                            .apply(CopyNameFunction.copyName(LootContext.BlockEntityTarget.BLOCK_ENTITY))
                            .apply(CopyComponentsFunction.copyComponentsFromBlockEntity(LootContextParams.BLOCK_ENTITY)
                                    .include(ModDataComponents.REDSTONE_BEHAVIOUR.get())
                                    .include(ModDataComponents.SAVED_MODULES.get())
                                    .include(ModDataComponents.SAVED_UPGRADES.get())
                            )
                    );
            add(router, LootTable.lootTable().withPool(builder));
        }
    }
}
