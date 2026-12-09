package com.drywallll.unoriginalores.datagen;

import com.drywallll.unoriginalores.block.ModBlocks;
import com.drywallll.unoriginalores.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder {

    public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        List<ItemLike> AMBER_SMELTABLES = List.of(ModBlocks.AMBER_DEEPSLATE_ORE, ModBlocks.AMBER_ORE);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.AMBER_BLOCK.get())
                .pattern("BBB")
                .pattern("BBB")
                .pattern("BBB")
                .define('B', ModItems.AMBER.get())
                .unlockedBy("has_amber", has(ModItems.AMBER.get()))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.AMBER.get(), 9)
                .requires(ModBlocks.AMBER_BLOCK.get())
                .unlockedBy("has_amber_block", has(ModBlocks.AMBER_BLOCK.get()))
                .save(recipeOutput);

        oreSmelting(recipeOutput, AMBER_SMELTABLES, RecipeCategory.MISC, ModItems.AMBER.get(), 0.25f, 200, "amber");
        oreBlasting(recipeOutput, AMBER_SMELTABLES, RecipeCategory.MISC, ModItems.AMBER.get(), 0.25f, 200, "amber");

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.AMBER_SHOVEL.get())
                .pattern(" B ")
                .pattern(" X ")
                .pattern(" X ")
                .define('B', ModItems.AMBER.get())
                .define('X', Items.STICK)
                .unlockedBy("has_amber", has(ModItems.AMBER.get()))
                .save(recipeOutput);

        grappleHookRecipe(recipeOutput, ModItems.RUBY, ModItems.RUBY_GRAPPLE_HOOK);
        grappleHookRecipe(recipeOutput, ModItems.AMBER, ModItems.AMBER_GRAPPLE_HOOK);
        grappleHookRecipe(recipeOutput, ModItems.SAPPHIRE, ModItems.SAPPHIRE_GRAPPLE_HOOK);
        grappleHookRecipe(recipeOutput, ModItems.TOPAZ, ModItems.TOPAZ_GRAPPLE_HOOK);
        grappleHookRecipe(recipeOutput, ModItems.GARNET, ModItems.GARNET_GRAPPLE_HOOK);
        grappleHookRecipe(recipeOutput, ModItems.AQUAMARINE, ModItems.AQUAMARINE_GRAPPLE_HOOK);
        grappleHookRecipe(recipeOutput, ModItems.PEARL, ModItems.PEARL_GRAPPLE_HOOK);
        grappleHookRecipe(recipeOutput, ModItems.PERIDOT, ModItems.PERIDOT_GRAPPLE_HOOK);
        grappleHookRecipe(recipeOutput, ModItems.ONYX, ModItems.ONYX_GRAPPLE_HOOK);
        grappleHookRecipe(recipeOutput, ModItems.OPAL, ModItems.OPAL_GRAPPLE_HOOK);
        grappleHookRecipe(recipeOutput, ModItems.TURQUOISE, ModItems.TURQUOISE_GRAPPLE_HOOK);
        grappleHookRecipe(recipeOutput, ModItems.TOURMALINE, ModItems.TOURMALINE_GRAPPLE_HOOK);
    }

    private static void grappleHookRecipe(RecipeOutput recipeOutput, ItemLike gem, ItemLike grappleHook) {
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, grappleHook)
                .pattern(" XX")
                .pattern(" XX")
                .pattern("X  ")
                .define('X', gem)
                .unlockedBy("has_gem", has(gem))
                .save(recipeOutput);
    }
}
