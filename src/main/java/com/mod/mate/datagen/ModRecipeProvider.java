package com.mod.mate.datagen;

import com.mod.mate.registry.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;
import net.neoforged.neoforgespi.locating.ForgeFeature;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder {

    public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider);
    }

    @Override
    protected void buildRecipes(RecipeOutput output) {
        // This is where we define our recipes
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.MATE_STRAW.get())
                .pattern(" # ")
                .pattern(" # ")
                .pattern("#  ")
                .define('#', Items.IRON_NUGGET)
                .unlockedBy("has_iron_nugget", has(Items.IRON_NUGGET))
                .save(output);

        // This is where we define our recipes
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.MATE_CUP_EMPTY.get())
                .pattern("X X")
                .pattern("# #")
                .pattern("###")
                .define('#', ItemTags.PLANKS)
                .define('X', Items.IRON_NUGGET)
                .unlockedBy("has_iron_nugget", has(Items.IRON_NUGGET))
                .save(output);

        // This is where we define our recipes
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.MATE_CUP_FULL.get())
                .pattern(" S ")
                .pattern(" L ")
                .pattern(" C ")
                .define('S', ModItems.MATE_STRAW.get())
                .define('L', ModItems.MATE_LEAF.get())
                .define('C', ModItems.MATE_CUP_EMPTY.get())
                .unlockedBy("has_iron_nugget", has(Items.IRON_NUGGET))
                .save(output);
    }
}
