package code.erikdev.enderrite.datagen;

import code.erikdev.enderrite.EnderriteMod;
import code.erikdev.enderrite.block.EnderriteBlocks;
import code.erikdev.enderrite.item.EnderriteItems;
import code.erikdev.enderrite.tags.ModTags;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.MultiRegistryBootstrap;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider {
    public ModRecipeProvider(BootstrapContext<Recipe<?>> recipeContext, BootstrapContext<Advancement> advancementContext) {
        super(recipeContext, advancementContext);
    }

    public static MultiRegistryBootstrap create() {
        return RecipeProvider.asBootstrap(ModRecipeProvider::new);
    }

    @Override
    protected void buildRecipes() {
        shaped(RecipeCategory.BUILDING_BLOCKS, EnderriteBlocks.ENDERRITE_BLOCK.get())
                .pattern("AAA")
                .pattern("AAA")
                .pattern("AAA")
                .define('A', EnderriteItems.ENDERRITE.get())
                .unlockedBy(getHasName(EnderriteItems.ENDERRITE.get()), has(EnderriteItems.ENDERRITE))
                .group("ENDERRITE")
                .save(output);

        shapeless(RecipeCategory.MISC, EnderriteItems.ENDERRITE.get(), 9)
                .requires(EnderriteBlocks.ENDERRITE_BLOCK)
                .unlockedBy(getHasName(EnderriteBlocks.ENDERRITE_BLOCK.get()), has(EnderriteBlocks.ENDERRITE_BLOCK))
                .group("ENDERRITE")
                .save(output);

        List<ItemLike> ENDERRITE_SMELTABLES = List.of(EnderriteItems.RAW_ENDERRITE, EnderriteBlocks.ENDERRITE_ORE);

        oreSmelting(ENDERRITE_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.MISC, EnderriteItems.ENDERRITE.get(), 0.25f, 200, "ENDERRITE");
        oreBlasting(ENDERRITE_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.MISC, EnderriteItems.ENDERRITE.get(), 0.25f, 100, "ENDERRITE");
        shaped(RecipeCategory.COMBAT, EnderriteItems.ENDERRITE_SWORD.get())
                .pattern("A")
                .pattern("A")
                .pattern("S")
                .define('A', EnderriteItems.ENDERRITE.get())
                .define('S', Items.STICK)
                .unlockedBy(getHasName(EnderriteItems.ENDERRITE.get()), has(EnderriteItems.ENDERRITE))
                .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                .group("ENDERRITE")
                .save(output);

        shaped(RecipeCategory.TOOLS, EnderriteItems.ENDERRITE_PICKAXE.get())
                .pattern("AAA")
                .pattern(" S ")
                .pattern(" S ")
                .define('A', EnderriteItems.ENDERRITE.get())
                .define('S', Items.STICK)
                .unlockedBy(getHasName(EnderriteItems.ENDERRITE.get()), has(EnderriteItems.ENDERRITE))
                .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                .group("ENDERRITE")
                .save(output);

        shaped(RecipeCategory.TOOLS, EnderriteItems.ENDERRITE_SHOVEL.get())
                .pattern("A")
                .pattern("S")
                .pattern("S")
                .define('A', EnderriteItems.ENDERRITE.get())
                .define('S', Items.STICK)
                .unlockedBy(getHasName(EnderriteItems.ENDERRITE.get()), has(EnderriteItems.ENDERRITE))
                .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                .group("ENDERRITE")
                .save(output);

        shaped(RecipeCategory.TOOLS, EnderriteItems.ENDERRITE_AXE.get())
                .pattern("AA")
                .pattern("SA")
                .pattern("S ")
                .define('A', EnderriteItems.ENDERRITE.get())
                .define('S', Items.STICK)
                .unlockedBy(getHasName(EnderriteItems.ENDERRITE.get()), has(EnderriteItems.ENDERRITE))
                .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                .group("ENDERRITE")
                .save(output);

        shaped(RecipeCategory.TOOLS, EnderriteItems.ENDERRITE_HOE.get())
                .pattern("AA")
                .pattern("S ")
                .pattern("S ")
                .define('A', EnderriteItems.ENDERRITE.get())
                .define('S', Items.STICK)
                .unlockedBy(getHasName(EnderriteItems.ENDERRITE.get()), has(EnderriteItems.ENDERRITE))
                .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                .group("ENDERRITE")
                .save(output);

        shaped(RecipeCategory.COMBAT, EnderriteItems.ENDERRITE_SPEAR.get())
                .pattern("  A")
                .pattern(" S ")
                .pattern("S  ")
                .define('A', EnderriteItems.ENDERRITE.get())
                .define('S', Items.STICK)
                .unlockedBy(getHasName(EnderriteItems.ENDERRITE.get()), has(EnderriteItems.ENDERRITE))
                .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                .group("ENDERRITE")
                .save(output);
        
        shaped(RecipeCategory.COMBAT, EnderriteItems.ENDERRITE_HELMET.get())
                .pattern("AAA")
                .pattern("ABA")
                .define('A', EnderriteItems.ENDERRITE.get())
                .define('B', Items.NETHERITE_INGOT)
                .unlockedBy(getHasName(EnderriteItems.ENDERRITE.get()), has(EnderriteItems.ENDERRITE))
                .unlockedBy(getHasName(Items.NETHERITE_INGOT), has(Items.NETHERITE_INGOT))
                .group("ENDERRITE")
                .save(output);

        shaped(RecipeCategory.COMBAT, EnderriteItems.ENDERRITE_CHESTPLATE.get())
                .pattern("A A")
                .pattern("ABA")
                .pattern("AAA")
                .define('A', EnderriteItems.ENDERRITE.get())
                .define('B', Items.NETHERITE_INGOT)
                .unlockedBy(getHasName(EnderriteItems.ENDERRITE.get()), has(EnderriteItems.ENDERRITE))
                .unlockedBy(getHasName(Items.NETHERITE_INGOT), has(Items.NETHERITE_INGOT))
                .group("ENDERRITE")
                .save(output);

        shaped(RecipeCategory.COMBAT, EnderriteItems.ENDERRITE_LEGGINGS.get())
                .pattern("AAA")
                .pattern("ABA")
                .pattern("A A")
                .define('A', EnderriteItems.ENDERRITE.get())
                .define('B', Items.NETHERITE_INGOT)
                .unlockedBy(getHasName(EnderriteItems.ENDERRITE.get()), has(EnderriteItems.ENDERRITE))
                .unlockedBy(getHasName(Items.NETHERITE_INGOT), has(Items.NETHERITE_INGOT))
                .group("ENDERRITE")
                .save(output);

        shaped(RecipeCategory.COMBAT, EnderriteItems.ENDERRITE_BOOTS.get())
                .pattern("A A")
                .pattern("ABA")
                .define('A', EnderriteItems.ENDERRITE.get())
                .define('B', Items.NETHERITE_INGOT)
                .unlockedBy(getHasName(EnderriteItems.ENDERRITE.get()), has(EnderriteItems.ENDERRITE))
                .unlockedBy(getHasName(Items.NETHERITE_INGOT), has(Items.NETHERITE_INGOT))
                .group("ENDERRITE")
                .save(output);


        woodFromLogs(EnderriteBlocks.CHORUS_WOOD, EnderriteBlocks.CHORUS_LOG);
        woodFromLogs(EnderriteBlocks.STRIPPED_CHORUS_LOG, EnderriteBlocks.STRIPPED_CHORUS_WOOD);
        planksFromLog(EnderriteBlocks.CHORUS_PLANKS, ModTags.Items.CHORUS_LOGS, 4);

        stairBuilder(EnderriteBlocks.CHORUS_STAIRS.get(), Ingredient.of(EnderriteBlocks.CHORUS_PLANKS))
                .unlockedBy(getHasName(EnderriteBlocks.CHORUS_PLANKS.get()), has(EnderriteBlocks.CHORUS_PLANKS))
                .group("CHORUS").save(output);
        slab(RecipeCategory.BUILDING_BLOCKS, EnderriteBlocks.CHORUS_SLAB.get(), EnderriteBlocks.CHORUS_PLANKS.get());

        shaped(RecipeCategory.BUILDING_BLOCKS, EnderriteBlocks.END_SLUDGE_BRICKS.get(), 4)
                .pattern("##")
                .pattern("##")
                .define('#', EnderriteBlocks.END_SLUDGE.get())
                .unlockedBy(getHasName(EnderriteBlocks.END_SLUDGE.get()), has(EnderriteBlocks.END_SLUDGE))
                .group("END_SLUDGE")
                .save(output);
        shaped(RecipeCategory.BUILDING_BLOCKS, EnderriteBlocks.PACKED_END_SLUDGE.get())
                .pattern("###")
                .pattern("###")
                .pattern("###")
                .define('#', EnderriteBlocks.END_SLUDGE.get())
                .unlockedBy(getHasName(EnderriteBlocks.END_SLUDGE.get()), has(EnderriteBlocks.END_SLUDGE))
                .group("END_SLUDGE")
                .save(output);
        stairBuilder(EnderriteBlocks.END_SLUDGE_BRICK_STAIRS.get(), Ingredient.of(EnderriteBlocks.END_SLUDGE_BRICKS.get()))
                .unlockedBy(getHasName(EnderriteBlocks.END_SLUDGE_BRICKS.get()), has(EnderriteBlocks.END_SLUDGE_BRICKS))
                .group("END_SLUDGE")
                .save(output);
        slab(RecipeCategory.BUILDING_BLOCKS, EnderriteBlocks.END_SLUDGE_BRICK_SLAB.get(), EnderriteBlocks.END_SLUDGE_BRICKS.get());
        shaped(RecipeCategory.BUILDING_BLOCKS, EnderriteBlocks.END_SLUDGE_BRICK_WALL.get(), 6)
                .pattern("###")
                .pattern("###")
                .define('#', EnderriteBlocks.END_SLUDGE_BRICKS.get())
                .unlockedBy(getHasName(EnderriteBlocks.END_SLUDGE_BRICKS.get()), has(EnderriteBlocks.END_SLUDGE_BRICKS))
                .group("END_SLUDGE")
                .save(output);

        buttonBuilder(EnderriteBlocks.CHORUS_BUTTON.get(), Ingredient.of(EnderriteBlocks.CHORUS_PLANKS.get()))
                .unlockedBy(getHasName(EnderriteBlocks.CHORUS_PLANKS.get()), has(EnderriteBlocks.CHORUS_PLANKS))
                .group("CHORUS").save(output);
        pressurePlate(EnderriteBlocks.CHORUS_PRESSURE_PLATE.get(), EnderriteBlocks.CHORUS_PLANKS.get());

        fenceBuilder(EnderriteBlocks.CHORUS_FENCE.get(), Ingredient.of(EnderriteBlocks.CHORUS_PLANKS.get()))
                .unlockedBy(getHasName(EnderriteBlocks.CHORUS_PLANKS.get()), has(EnderriteBlocks.CHORUS_PLANKS))
                .group("CHORUS").save(output);
        fenceGateBuilder(EnderriteBlocks.CHORUS_FENCE_GATE.get(), Ingredient.of(EnderriteBlocks.CHORUS_PLANKS.get()))
                .unlockedBy(getHasName(EnderriteBlocks.CHORUS_PLANKS.get()), has(EnderriteBlocks.CHORUS_PLANKS))
                .group("CHORUS").save(output);

        doorBuilder(EnderriteBlocks.CHORUS_DOOR.get(), Ingredient.of(EnderriteBlocks.CHORUS_PLANKS.get()))
                .unlockedBy(getHasName(EnderriteBlocks.CHORUS_PLANKS.get()), has(EnderriteBlocks.CHORUS_PLANKS))
                .group("CHORUS").save(output);
        trapdoorBuilder(EnderriteBlocks.CHORUS_TRAPDOOR.get(), Ingredient.of(EnderriteBlocks.CHORUS_PLANKS.get()))
                .unlockedBy(getHasName(EnderriteBlocks.CHORUS_PLANKS.get()), has(EnderriteBlocks.CHORUS_PLANKS))
                .group("CHORUS").save(output);

        shaped(RecipeCategory.MISC, EnderriteBlocks.SPORE_LANTERN.get())
                .pattern(" A ")
                .pattern("ASA")
                .pattern(" A ")
                .define('A', Items.IRON_NUGGET)
                .define('S', EnderriteBlocks.END_SPORE)
                .unlockedBy(getHasName(Items.IRON_NUGGET), has(Items.IRON_NUGGET))
                .unlockedBy(getHasName(EnderriteBlocks.END_SPORE), has(EnderriteBlocks.END_SPORE))
                .group("ENDERRITE")
                .save(output);
    }

    @Override
    protected <T extends AbstractCookingRecipe> void oreCooking(AbstractCookingRecipe.Factory<T> factory, List<ItemLike> smeltables,
                                                                RecipeCategory craftingCategory, CookingBookCategory cookingCategory, ItemLike result,
                                                                float experience, int cookingTime, String group, String fromDesc) {
        for(ItemLike itemlike : smeltables) {
            SimpleCookingRecipeBuilder.generic(Ingredient.of(itemlike), craftingCategory, cookingCategory, result, experience, cookingTime, factory).group(group).unlockedBy(getHasName(itemlike), has(itemlike))
                    .save(output, EnderriteMod.MOD_ID + ":" + getItemName(result) + fromDesc + "_" + getItemName(itemlike));
        }
    }
}
