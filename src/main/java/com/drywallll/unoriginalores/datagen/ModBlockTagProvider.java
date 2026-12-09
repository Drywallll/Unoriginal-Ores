package com.drywallll.unoriginalores.datagen;

import com.drywallll.unoriginalores.UnoriginalOres;
import com.drywallll.unoriginalores.block.ModBlocks;
import com.drywallll.unoriginalores.util.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends BlockTagsProvider {

    public ModBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, UnoriginalOres.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.AMBER_BLOCK.get())
                .add(ModBlocks.AMBER_DEEPSLATE_ORE.get())
                .add(ModBlocks.AMBER_ORE.get())
                .add(ModBlocks.AQUAMARINE_BLOCK.get())
                .add(ModBlocks.AQUAMARINE_DEEPSLATE_ORE.get())
                .add(ModBlocks.AQUAMARINE_ORE.get())
                .add(ModBlocks.GARNET_BLOCK.get())
                .add(ModBlocks.GARNET_DEEPSLATE_ORE.get())
                .add(ModBlocks.GARNET_ORE.get())
                .add(ModBlocks.ONYX_BLOCK.get())
                .add(ModBlocks.ONYX_DEEPSLATE_ORE.get())
                .add(ModBlocks.ONYX_ORE.get())
                .add(ModBlocks.OPAL_BLOCK.get())
                .add(ModBlocks.OPAL_DEEPSLATE_ORE.get())
                .add(ModBlocks.OPAL_ORE.get())
                .add(ModBlocks.PEARL_BLOCK.get())
                .add(ModBlocks.PEARL_DEEPSLATE_ORE.get())
                .add(ModBlocks.PEARL_ORE.get())
                .add(ModBlocks.PERIDOT_BLOCK.get())
                .add(ModBlocks.PERIDOT_DEEPSLATE_ORE.get())
                .add(ModBlocks.PERIDOT_ORE.get())
                .add(ModBlocks.RUBY_BLOCK.get())
                .add(ModBlocks.RUBY_DEEPSLATE_ORE.get())
                .add(ModBlocks.RUBY_ORE.get())
                .add(ModBlocks.SAPPHIRE_BLOCK.get())
                .add(ModBlocks.SAPPHIRE_DEEPSLATE_ORE.get())
                .add(ModBlocks.SAPPHIRE_ORE.get())
                .add(ModBlocks.TOPAZ_BLOCK.get())
                .add(ModBlocks.TOPAZ_DEEPSLATE_ORE.get())
                .add(ModBlocks.TOPAZ_ORE.get())
                .add(ModBlocks.TOURMALINE_BLOCK.get())
                .add(ModBlocks.TOURMALINE_DEEPSLATE_ORE.get())
                .add(ModBlocks.TOURMALINE_ORE.get())
                .add(ModBlocks.TURQUOISE_BLOCK.get())
                .add(ModBlocks.TURQUOISE_DEEPSLATE_ORE.get())
                .add(ModBlocks.TURQUOISE_ORE.get());

        tag(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.AMBER_BLOCK.get())
                .add(ModBlocks.AMBER_DEEPSLATE_ORE.get())
                .add(ModBlocks.AMBER_ORE.get())
                .add(ModBlocks.AQUAMARINE_BLOCK.get())
                .add(ModBlocks.AQUAMARINE_DEEPSLATE_ORE.get())
                .add(ModBlocks.AQUAMARINE_ORE.get())
                .add(ModBlocks.GARNET_BLOCK.get())
                .add(ModBlocks.GARNET_DEEPSLATE_ORE.get())
                .add(ModBlocks.GARNET_ORE.get())
                .add(ModBlocks.ONYX_BLOCK.get())
                .add(ModBlocks.ONYX_DEEPSLATE_ORE.get())
                .add(ModBlocks.ONYX_ORE.get())
                .add(ModBlocks.OPAL_BLOCK.get())
                .add(ModBlocks.OPAL_DEEPSLATE_ORE.get())
                .add(ModBlocks.OPAL_ORE.get())
                .add(ModBlocks.PEARL_BLOCK.get())
                .add(ModBlocks.PEARL_DEEPSLATE_ORE.get())
                .add(ModBlocks.PEARL_ORE.get())
                .add(ModBlocks.PERIDOT_BLOCK.get())
                .add(ModBlocks.PERIDOT_DEEPSLATE_ORE.get())
                .add(ModBlocks.PERIDOT_ORE.get())
                .add(ModBlocks.RUBY_BLOCK.get())
                .add(ModBlocks.RUBY_DEEPSLATE_ORE.get())
                .add(ModBlocks.RUBY_ORE.get())
                .add(ModBlocks.SAPPHIRE_BLOCK.get())
                .add(ModBlocks.SAPPHIRE_DEEPSLATE_ORE.get())
                .add(ModBlocks.SAPPHIRE_ORE.get())
                .add(ModBlocks.TOPAZ_BLOCK.get())
                .add(ModBlocks.TOPAZ_DEEPSLATE_ORE.get())
                .add(ModBlocks.TOPAZ_ORE.get())
                .add(ModBlocks.TOURMALINE_BLOCK.get())
                .add(ModBlocks.TOURMALINE_DEEPSLATE_ORE.get())
                .add(ModBlocks.TOURMALINE_ORE.get())
                .add(ModBlocks.TURQUOISE_BLOCK.get())
                .add(ModBlocks.TURQUOISE_DEEPSLATE_ORE.get())
                .add(ModBlocks.TURQUOISE_ORE.get());

        tag(ModTags.Blocks.INCORRECT_FOR_AMBER_TOOL)
                .addTag(BlockTags.INCORRECT_FOR_DIAMOND_TOOL)
                .remove(ModTags.Blocks.NEEDS_AMBER_TOOL);

        tag(ModTags.Blocks.INCORRECT_FOR_AQUAMARINE_TOOL)
                .addTag(BlockTags.INCORRECT_FOR_DIAMOND_TOOL)
                .remove(ModTags.Blocks.NEEDS_AQUAMARINE_TOOL);

        tag(ModTags.Blocks.INCORRECT_FOR_GARNET_TOOL)
                .addTag(BlockTags.INCORRECT_FOR_DIAMOND_TOOL)
                .remove(ModTags.Blocks.NEEDS_GARNET_TOOL);

        tag(ModTags.Blocks.INCORRECT_FOR_ONYX_TOOL)
                .addTag(BlockTags.INCORRECT_FOR_DIAMOND_TOOL)
                .remove(ModTags.Blocks.NEEDS_ONYX_TOOL);

        tag(ModTags.Blocks.INCORRECT_FOR_OPAL_TOOL)
                .addTag(BlockTags.INCORRECT_FOR_DIAMOND_TOOL)
                .remove(ModTags.Blocks.NEEDS_OPAL_TOOL);

        tag(ModTags.Blocks.INCORRECT_FOR_PEARL_TOOL)
                .addTag(BlockTags.INCORRECT_FOR_DIAMOND_TOOL)
                .remove(ModTags.Blocks.NEEDS_PEARL_TOOL);

        tag(ModTags.Blocks.INCORRECT_FOR_PERIDOT_TOOL)
                .addTag(BlockTags.INCORRECT_FOR_DIAMOND_TOOL)
                .remove(ModTags.Blocks.NEEDS_PERIDOT_TOOL);

        tag(ModTags.Blocks.INCORRECT_FOR_RUBY_TOOL)
                .addTag(BlockTags.INCORRECT_FOR_DIAMOND_TOOL)
                .remove(ModTags.Blocks.NEEDS_RUBY_TOOL);

        tag(ModTags.Blocks.INCORRECT_FOR_SAPPHIRE_TOOL)
                .addTag(BlockTags.INCORRECT_FOR_DIAMOND_TOOL)
                .remove(ModTags.Blocks.NEEDS_SAPPHIRE_TOOL);

        tag(ModTags.Blocks.INCORRECT_FOR_TOPAZ_TOOL)
                .addTag(BlockTags.INCORRECT_FOR_DIAMOND_TOOL)
                .remove(ModTags.Blocks.NEEDS_TOPAZ_TOOL);

        tag(ModTags.Blocks.INCORRECT_FOR_TOURMALINE_TOOL)
                .addTag(BlockTags.INCORRECT_FOR_DIAMOND_TOOL)
                .remove(ModTags.Blocks.NEEDS_TOURMALINE_TOOL);

        tag(ModTags.Blocks.INCORRECT_FOR_TURQUOISE_TOOL)
                .addTag(BlockTags.INCORRECT_FOR_DIAMOND_TOOL)
                .remove(ModTags.Blocks.NEEDS_TURQUOISE_TOOL);


    }
}
