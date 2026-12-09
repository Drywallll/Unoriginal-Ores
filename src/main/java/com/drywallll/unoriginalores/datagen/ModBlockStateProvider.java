package com.drywallll.unoriginalores.datagen;

import com.drywallll.unoriginalores.block.ModBlocks;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;

public class ModBlockStateProvider extends BlockStateProvider {

    public ModBlockStateProvider(PackOutput output, String modid, ExistingFileHelper exFileHelper) {
        super(output, modid, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        blockWithItem(ModBlocks.AMBER_BLOCK);
        blockWithItem(ModBlocks.AMBER_ORE);
        blockWithItem(ModBlocks.AMBER_DEEPSLATE_ORE);
        blockWithItem(ModBlocks.AQUAMARINE_BLOCK);
        blockWithItem(ModBlocks.AQUAMARINE_ORE);
        blockWithItem(ModBlocks.AQUAMARINE_DEEPSLATE_ORE);
        blockWithItem(ModBlocks.GARNET_BLOCK);
        blockWithItem(ModBlocks.GARNET_ORE);
        blockWithItem(ModBlocks.GARNET_DEEPSLATE_ORE);
        blockWithItem(ModBlocks.ONYX_BLOCK);
        blockWithItem(ModBlocks.ONYX_ORE);
        blockWithItem(ModBlocks.ONYX_DEEPSLATE_ORE);
        blockWithItem(ModBlocks.OPAL_BLOCK);
        blockWithItem(ModBlocks.OPAL_ORE);
        blockWithItem(ModBlocks.OPAL_DEEPSLATE_ORE);
        blockWithItem(ModBlocks.PEARL_BLOCK);
        blockWithItem(ModBlocks.PEARL_ORE);
        blockWithItem(ModBlocks.PEARL_DEEPSLATE_ORE);
        blockWithItem(ModBlocks.PERIDOT_BLOCK);
        blockWithItem(ModBlocks.PERIDOT_ORE);
        blockWithItem(ModBlocks.PERIDOT_DEEPSLATE_ORE);
        blockWithItem(ModBlocks.RUBY_BLOCK);
        blockWithItem(ModBlocks.RUBY_ORE);
        blockWithItem(ModBlocks.RUBY_DEEPSLATE_ORE);
        blockWithItem(ModBlocks.SAPPHIRE_BLOCK);
        blockWithItem(ModBlocks.SAPPHIRE_ORE);
        blockWithItem(ModBlocks.SAPPHIRE_DEEPSLATE_ORE);
        blockWithItem(ModBlocks.TOPAZ_BLOCK);
        blockWithItem(ModBlocks.TOPAZ_ORE);
        blockWithItem(ModBlocks.TOPAZ_DEEPSLATE_ORE);
        blockWithItem(ModBlocks.TOURMALINE_BLOCK);
        blockWithItem(ModBlocks.TOURMALINE_ORE);
        blockWithItem(ModBlocks.TOURMALINE_DEEPSLATE_ORE);
        blockWithItem(ModBlocks.TURQUOISE_BLOCK);
        blockWithItem(ModBlocks.TURQUOISE_ORE);
        blockWithItem(ModBlocks.TURQUOISE_DEEPSLATE_ORE);
    }

    private void blockWithItem(DeferredBlock<?> deferredBlock) {
        simpleBlockWithItem(deferredBlock.get(), cubeAll(deferredBlock.get()));
    }
}
