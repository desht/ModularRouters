package me.desht.modularrouters.datagen;

import me.desht.modularrouters.core.ModBlocks;
import me.desht.modularrouters.core.ModItems;
import me.desht.modularrouters.recipe.GuideBookRecipe;
import me.desht.modularrouters.recipe.PickaxeModuleRecipe;
import me.desht.modularrouters.recipe.ResetModuleRecipe;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.MultiRegistryBootstrap;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.*;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockItemTagId;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.conditions.ModLoadedCondition;

import java.util.Arrays;
import java.util.Set;

import static me.desht.modularrouters.util.MiscUtil.RL;

public class ModRecipeProvider extends RecipeProvider {
    protected ModRecipeProvider(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
        super(recipeOutput, advancementOutput);
    }

    public static MultiRegistryBootstrap create() {
        return new MultiRegistryBootstrap() {
            @Override
            public Set<ResourceKey<? extends Registry<?>>> requestedRegistries() {
                // Return the registries we are adding entries to.
                return Set.of(Registries.RECIPE, Registries.ADVANCEMENT);
            }

            @Override
            public void run(MultiRegistryBootstrap.BootstrapGetter registries) {
                // Run the recipe provider.
                new ModRecipeProvider(registries.get(Registries.RECIPE), registries.get(Registries.ADVANCEMENT)).buildRecipes();
            }
        };
    }

    private static ResourceKey<Recipe<?>> withName(String name) {
        return ResourceKey.create(Registries.RECIPE, RL(name));
    }

    @Override
    protected void buildRecipes() {
        shaped(ModBlocks.MODULAR_ROUTER.get(), 4, Items.IRON_INGOT,
                "IBI/BMB/IBI",
                'I', Tags.Items.INGOTS_IRON,
                'M', ModItems.BLANK_MODULE.get(),
                'B', Items.IRON_BARS
        ).save(output);

        shaped(ModItems.BLANK_MODULE.get(), 6, Items.REDSTONE,
                " R /PPP/GGG",
                'R', Tags.Items.DUSTS_REDSTONE,
                'P', Items.PAPER,
                'G', Tags.Items.NUGGETS_GOLD
        ).save(output);

        shaped(ModItems.BLANK_UPGRADE.get(), 4, Items.LAPIS_LAZULI,
                "PPG/PLG/ PG",
                'P', Items.PAPER,
                'L', Tags.Items.GEMS_LAPIS,
                'G', Tags.Items.NUGGETS_GOLD
        ).save(output);

        shapeless(ModItems.AUGMENT_CORE.get(), 4, ModItems.BLANK_MODULE.get(),
                ModItems.BLANK_MODULE.get(), ModItems.BLANK_UPGRADE.get()
        ).save(output);

        // augments
        shaped(ModItems.REGULATOR_AUGMENT.get(), ModItems.AUGMENT_CORE.get(),
                " Q /CMC/ Q ",
                'Q', Tags.Items.GEMS_QUARTZ,
                'M', ModItems.AUGMENT_CORE.get(),
                'C', Items.COMPARATOR
        ).save(output);

        shapeless(ModItems.MIMIC_AUGMENT.get(), ModItems.AUGMENT_CORE.get(),
                ModItems.AUGMENT_CORE.get(), Tags.BlockItems.OBSIDIANS, Tags.Items.DUSTS_REDSTONE, Tags.Items.DUSTS_GLOWSTONE
        ).save(output);

        shaped(ModItems.REDSTONE_AUGMENT.get(), ModItems.AUGMENT_CORE.get(),
                " T /RMR/ T ",
                'M', ModItems.AUGMENT_CORE.get(),
                'R', Tags.Items.DUSTS_REDSTONE,
                'T', Items.REDSTONE_TORCH
        ).save(output);

        shapeless(ModItems.XP_VACUUM_AUGMENT.get(), ModItems.AUGMENT_CORE.get(),
                ModItems.AUGMENT_CORE.get(), Items.SOUL_SAND
        ).save(output);

        shaped(ModItems.RANGE_DOWN_AUGMENT.get(), 4, ModItems.AUGMENT_CORE.get(),
                " S /QMQ/ Q ",
                'M', ModItems.AUGMENT_CORE.get(),
                'Q', Tags.Items.GEMS_QUARTZ,
                'S', Tags.Items.RODS_WOODEN
        ).save(output);

        shapeless(ModItems.RANGE_DOWN_AUGMENT.get(), ModItems.AUGMENT_CORE.get(),
                ModItems.RANGE_UP_AUGMENT.get()
        ).save(output, withName("range_down_from_up"));

        shaped(ModItems.RANGE_UP_AUGMENT.get(), 4, ModItems.AUGMENT_CORE.get(),
                " Q /QMQ/ S ",
                'S', Tags.Items.RODS_WOODEN,
                'Q', Tags.Items.GEMS_QUARTZ,
                'M', ModItems.AUGMENT_CORE.get()
        ).save(output);

        shapeless(ModItems.RANGE_UP_AUGMENT.get(), ModItems.AUGMENT_CORE.get(),
                ModItems.RANGE_DOWN_AUGMENT.get()
        ).save(output, withName("range_up_from_down"));

        shaped(ModItems.PUSHING_AUGMENT.get(), ModItems.AUGMENT_CORE.get(),
                "PMP",
                'P', Items.PISTON,
                'M', ModItems.AUGMENT_CORE.get()
        ).save(output);

        shapeless(ModItems.PICKUP_DELAY_AUGMENT.get(), ModItems.AUGMENT_CORE.get(),
                ModItems.AUGMENT_CORE.get(), Tags.Items.SLIME_BALLS
        ).save(output);

        shapeless(ModItems.FAST_PICKUP_AUGMENT.get(), ModItems.AUGMENT_CORE.get(),
                ModItems.AUGMENT_CORE.get(), Items.FISHING_ROD
        ).save(output);

        shapeless(ModItems.FILTER_ROUND_ROBIN_AUGMENT.get(), ModItems.AUGMENT_CORE.get(),
                ModItems.AUGMENT_CORE.get(), Items.CLOCK
        ).save(output);

        shapeless(ModItems.STACK_AUGMENT.get(), ModItems.AUGMENT_CORE.get(),
                ModItems.AUGMENT_CORE.get(), ModItems.STACK_UPGRADE.get()
        ).save(output);

        // modules
        SpecialRecipeBuilder.special(PickaxeModuleRecipe.ExtruderModule1Recipe::new)
                .save(output, RL("extruder_module_1").toString());

        shaped(ModItems.FLUID_MODULE.get(), ModItems.BLANK_MODULE.get(),
                " C /GMG",
                'G', Tags.BlockItems.GLASS_BLOCKS,
                'C', Items.CAULDRON,
                'M', ModItems.BLANK_MODULE.get()
        ).save(output);

        shapeless(ModItems.FLUID_MODULE_2.get(), ModItems.FLUID_MODULE.get(),
                ModItems.FLUID_MODULE.get(), Items.PRISMARINE_SHARD
        ).save(output);

        shapeless(ModItems.FLUID_MODULE_2.get(), 4, ModItems.FLUID_MODULE.get(),
                ModItems.FLUID_MODULE.get(), ModItems.FLUID_MODULE.get(),
                ModItems.FLUID_MODULE.get(), ModItems.FLUID_MODULE.get(),
                Items.PRISMARINE_SHARD
        ).save(output, withName("fluid_module_2_x4"));

        shapeless(ModItems.SENDER_MODULE_1.get(), ModItems.BLANK_MODULE.get(),
                ModItems.BLANK_MODULE.get(), Items.BOW, ItemTags.ARROWS
        ).save(output);

        shapeless(ModItems.SENDER_MODULE_3.get(), ModItems.BLANK_MODULE.get(),
                ModItems.SENDER_MODULE_2.get(), Items.END_STONE, Items.ENDER_CHEST
        ).save(output);

        shaped(ModItems.DISTRIBUTOR_MODULE.get(), ModItems.BLANK_MODULE.get(),
                " S /SMS",
                'M', ModItems.BLANK_MODULE.get(),
                'S', ModItems.SENDER_MODULE_2.get()
        ).save(output);

        shapeless(ModItems.SENDER_MODULE_2.get(), ModItems.BLANK_MODULE.get(),
                ModItems.SENDER_MODULE_1.get(), Tags.Items.ENDER_PEARLS
        ).save(output);

        SpecialRecipeBuilder.special(PickaxeModuleRecipe.BreakerModuleRecipe::new)
                .save(output, RL("breaker_module").toString());

        shapeless(ModItems.DROPPER_MODULE.get(), ModItems.BLANK_MODULE.get(),
                ModItems.BLANK_MODULE.get(), Items.DROPPER
        ).save(output);

        shapeless(ModItems.EXTRUDER_MODULE_2.get(), ModItems.BLANK_MODULE.get(),
                ModItems.BLANK_MODULE.get(), Tags.BlockItems.CHESTS_WOODEN
        ).save(output);

        shapeless(ModItems.FLINGER_MODULE.get(), ModItems.BLANK_MODULE.get(),
                ModItems.DROPPER_MODULE.get(), Items.GUNPOWDER
        ).save(output);

        shapeless(ModItems.DETECTOR_MODULE.get(), ModItems.BLANK_MODULE.get(),
                ModItems.BLANK_MODULE.get(), Items.COMPARATOR
        ).save(output);

        shapeless(ModItems.PLACER_MODULE.get(), ModItems.BLANK_MODULE.get(),
                ModItems.BLANK_MODULE.get(), Items.DISPENSER, Items.DIRT
        ).save(output);

        shaped(ModItems.PLAYER_MODULE.get(), ModItems.BLANK_MODULE.get(),
                " H /SZP/ C ",
                'C', Items.DIAMOND_CHESTPLATE,
                'P', ModItems.PULLER_MODULE_2.get(),
                'Z', Items.WITHER_SKELETON_SKULL,
                'H', Items.DIAMOND_HELMET,
                'S', ModItems.SENDER_MODULE_3.get()
        ).save(output);

        shapeless(ModItems.PULLER_MODULE_1.get(), ModItems.BLANK_MODULE.get(),
                ModItems.BLANK_MODULE.get(), Items.STICKY_PISTON
        ).save(output);

        shapeless(ModItems.SENDER_MODULE_2.get(), 4, ModItems.BLANK_MODULE.get(),
                ModItems.SENDER_MODULE_1.get(),
                ModItems.SENDER_MODULE_1.get(),
                ModItems.SENDER_MODULE_1.get(),
                ModItems.SENDER_MODULE_1.get(),
                Tags.Items.ENDER_PEARLS
        ).save(output, ResourceKey.create(Registries.RECIPE, RL("sender_module_2_x4")));

        shapeless(ModItems.PULLER_MODULE_2.get(), 4, ModItems.BLANK_MODULE.get(),
                ModItems.PULLER_MODULE_1.get(), ModItems.PULLER_MODULE_1.get(),
                ModItems.PULLER_MODULE_1.get(), ModItems.PULLER_MODULE_1.get(),
                Tags.Items.ENDER_PEARLS
        ).save(output, ResourceKey.create(Registries.RECIPE, RL("puller_module_2_x4")));

        shapeless(ModItems.VACUUM_MODULE.get(), ModItems.BLANK_MODULE.get(),
                ModItems.BLANK_MODULE.get(), Items.HOPPER, Items.ENDER_EYE
        ).save(output);

        shaped(ModItems.ACTIVATOR_MODULE.get(), ModItems.BLANK_MODULE.get(),
                "RLR/DMD/RQR",
                'Q', Tags.Items.GEMS_QUARTZ,
                'D', Items.DISPENSER,
                'R', Tags.Items.DUSTS_REDSTONE,
                'M', ModItems.BLANK_MODULE.get(),
                'L', Items.LEVER
        ).save(output);

        shapeless(ModItems.PULLER_MODULE_2.get(), ModItems.BLANK_MODULE.get(),
                ModItems.PULLER_MODULE_1.get(), Tags.Items.ENDER_PEARLS
        ).save(output);

        shapeless(ModItems.VOID_MODULE.get(), ModItems.BLANK_MODULE.get(),
                ModItems.BLANK_MODULE.get(), Items.LAVA_BUCKET
        ).save(output);

        shapeless(ModItems.SENDER_MODULE_1.get(), ModItems.BLANK_MODULE.get(),
                ModItems.BLANK_MODULE.get(), Items.PISTON
        ).save(output, withName("sender_module_1_alt"));

        // upgrades
        shaped(ModItems.MUFFLER_UPGRADE.get(), 4, ModItems.BLANK_UPGRADE.get(),
                " W /WBW/ W ",
                'W', ItemTags.WOOL,
                'B', ModItems.BLANK_UPGRADE.get()
        ).save(output);

        shaped(ModItems.SECURITY_UPGRADE.get(), ModItems.BLANK_UPGRADE.get(),
                " Q /NBN/ R ",
                'B', ModItems.BLANK_UPGRADE.get(),
                'N', Tags.Items.NUGGETS_GOLD,
                'R', Tags.Items.DUSTS_REDSTONE,
                'Q', Tags.Items.GEMS_QUARTZ
        ).save(output);

        shaped(ModItems.SPEED_UPGRADE.get(), 3, ModItems.BLANK_UPGRADE.get(),
                "RIR/NBN/GZG",
                'I', Tags.Items.INGOTS_GOLD,
                'G', Tags.Items.GUNPOWDERS,
                'R', Tags.Items.DUSTS_REDSTONE,
                'B', ModItems.BLANK_UPGRADE.get(),
                'N', Tags.Items.NUGGETS_GOLD,
                'Z', Tags.Items.RODS_BLAZE
        ).save(output);

        shaped(ModItems.BLAST_UPGRADE.get(), ModItems.BLANK_UPGRADE.get(),
                "IOI/OBO/IOI",
                'O', Tags.BlockItems.OBSIDIANS,
                'I', Items.IRON_BARS,
                'B', ModItems.BLANK_UPGRADE.get()
        ).save(output);

        shapeless(ModItems.CAMOUFLAGE_UPGRADE.get(), ModItems.BLANK_UPGRADE.get(),
                ModItems.BLANK_UPGRADE.get(), Tags.Items.DYES_RED, Tags.Items.DYES_GREEN, Tags.Items.DYES_BLUE
        ).save(output);

        shaped(ModItems.FLUID_UPGRADE.get(), 3, ModItems.BLANK_UPGRADE.get(),
                " U /GBG",
                'G', Tags.BlockItems.GLASS_BLOCKS,
                'U', Items.BUCKET,
                'B', ModItems.BLANK_UPGRADE.get()
        ).save(output);

        shaped(ModItems.SYNC_UPGRADE.get(), 16, ModItems.BLANK_UPGRADE.get(),
                "RST/RBR",
                'S', Tags.BlockItems.STONES,
                'T', Items.REDSTONE_TORCH,
                'B', ModItems.BLANK_UPGRADE.get(),
                'R', Tags.Items.DUSTS_REDSTONE
        ).save(output);

        shapeless(ModItems.STACK_UPGRADE.get(), ModItems.BLANK_UPGRADE.get(),
                ModItems.BLANK_UPGRADE.get(), ItemTags.STONE_BRICKS, Tags.Items.BRICKS
        ).save(output);

        shaped(ModItems.ENERGY_OUTPUT_MODULE.get(), ModItems.BLANK_MODULE.get(),
                " R /GBG/ Q ",
                'R', Tags.BlockItems.STORAGE_BLOCKS_REDSTONE,
                'B', ModItems.BLANK_MODULE.get(),
                'G', Tags.Items.INGOTS_GOLD,
                'Q', Tags.Items.GEMS_QUARTZ
        ).save(output);

        shapeless(ModItems.ENERGY_DISTRIBUTOR_MODULE.get(), ModItems.BLANK_MODULE.get(),
                ModItems.ENERGY_OUTPUT_MODULE.get(), ModItems.DISTRIBUTOR_MODULE.get()
        ).save(output);

        shaped(ModItems.ENERGY_UPGRADE.get(), ModItems.BLANK_UPGRADE.get(),
                "QRQ/ B /QGQ",
                'R', Tags.BlockItems.STORAGE_BLOCKS_REDSTONE,
                'B', ModItems.BLANK_UPGRADE.get(),
                'G', Tags.Items.INGOTS_GOLD,
                'Q', Tags.Items.GEMS_QUARTZ
        ).save(output);

        // filters
        shaped(ModItems.BULK_ITEM_FILTER.get(), ModItems.BLANK_MODULE.get(),
                "IGI/MDM/IGI",
                'G', Tags.BlockItems.GLASS_BLOCKS,
                'D', Tags.Items.GEMS_DIAMOND,
                'I', Tags.Items.INGOTS_IRON,
                'M', ModItems.BLANK_MODULE.get()
        ).save(output);

        shapeless(ModItems.MOD_FILTER.get(), ModItems.BULK_ITEM_FILTER.get(),
                ModItems.BULK_ITEM_FILTER.get(), Items.REPEATER, Items.REDSTONE_TORCH
        ).save(output);

        shapeless(ModItems.TAG_FILTER.get(), ModItems.BULK_ITEM_FILTER.get(),
                ModItems.BULK_ITEM_FILTER.get(), Items.PAPER, tag(Tags.Items.DYES_BLACK)
        ).save(output);

        shaped(ModItems.INSPECTION_FILTER.get(), ModItems.BULK_ITEM_FILTER.get(),
                "EBE/ P ",
                'B', ModItems.BULK_ITEM_FILTER.get(),
                'P', Items.PAPER,
                'E', Items.SPIDER_EYE
        ).save(output);

        shapeless(ModItems.REGEX_FILTER.get(), ModItems.BULK_ITEM_FILTER.get(),
                ModItems.BULK_ITEM_FILTER.get(), Items.COMPARATOR
        ).save(output);

        SpecialRecipeBuilder.special(ResetModuleRecipe::new)
                .save(output, withName("reset_module"));

        SpecialRecipeBuilder.special(GuideBookRecipe::new)
                .save(output.withConditions(new ModLoadedCondition("patchouli")), withName("guide_book"));
    }

    private <T extends ItemLike> ShapedRecipeBuilder shaped(T result, T required, String pattern, Object... keys) {
        return shaped(result, 1, required, pattern, keys);
    }

    private <T extends ItemLike> ShapedRecipeBuilder shaped(T result, int count, T required, String pattern, Object... keys) {
        ShapedRecipeBuilder b = shaped(RecipeCategory.MISC, result, count);
        Arrays.stream(pattern.split("/")).forEach(b::pattern);
        for (int i = 0; i < keys.length; i += 2) {
            Object v = keys[i + 1];
            switch (v) {
                case BlockItemTagId tagId -> b.define((Character) keys[i], tagId.item());
                case TagKey<?> ignored ->
                    //noinspection unchecked
                        b.define((Character) keys[i], (TagKey<Item>) v);
                case ItemLike itemLike -> b.define((Character) keys[i], itemLike);
                case Ingredient ingredient -> b.define((Character) keys[i], ingredient);
                case null, default -> throw new IllegalArgumentException("bad type for recipe ingredient " + v);
            }
        }
        b.unlockedBy("has_" + safeName(required), has(required));
        return b;
    }

    private <T extends ItemLike> ShapelessRecipeBuilder shapeless(T result, T required, Object... ingredients) {
        return shapeless(result, 1, required, ingredients);
    }

    private <T extends ItemLike> ShapelessRecipeBuilder shapeless(T result, int count, T required, Object... ingredients) {
        ShapelessRecipeBuilder b = shapeless(RecipeCategory.MISC, result, count);
        for (Object v : ingredients) {
            switch (v) {
                case BlockItemTagId tagId -> b.requires(tagId.item());
                case TagKey<?> ignored ->
                    //noinspection unchecked
                        b.requires((TagKey<Item>) v);
                case ItemLike itemLike -> b.requires(itemLike);
                case Ingredient ingredient -> b.requires(ingredient);
                case null, default -> throw new IllegalArgumentException("bad type for recipe ingredient " + v);
            }
        }
        b.unlockedBy("has_" + safeName(required), has(required));
        return b;
    }

    private <T extends ItemLike> String safeName(T required) {
        Identifier key = BuiltInRegistries.ITEM.getKey(required.asItem());
        return key.getPath().replace('/', '_');
    }
}
