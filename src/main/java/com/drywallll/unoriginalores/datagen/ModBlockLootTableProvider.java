package com.drywallll.unoriginalores.datagen;

import com.drywallll.unoriginalores.block.ModBlocks;
import com.drywallll.unoriginalores.item.ModItems;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.Set;

public class ModBlockLootTableProvider extends BlockLootSubProvider {

    protected ModBlockLootTableProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {
        //Blocks
        dropSelf(ModBlocks.AMBER_BLOCK.get());
        dropSelf(ModBlocks.AQUAMARINE_BLOCK.get());
        dropSelf(ModBlocks.GARNET_BLOCK.get());
        dropSelf(ModBlocks.ONYX_BLOCK.get());
        dropSelf(ModBlocks.OPAL_BLOCK.get());
        dropSelf(ModBlocks.PEARL_BLOCK.get());
        dropSelf(ModBlocks.PERIDOT_BLOCK.get());
        dropSelf(ModBlocks.RUBY_BLOCK.get());
        dropSelf(ModBlocks.SAPPHIRE_BLOCK.get());
        dropSelf(ModBlocks.TOPAZ_BLOCK.get());
        dropSelf(ModBlocks.TOURMALINE_BLOCK.get());
        dropSelf(ModBlocks.TURQUOISE_BLOCK.get());

        //Regular Ores
        add(ModBlocks.AMBER_ORE.get(), block -> createOreDrop(ModBlocks.AMBER_ORE.get(), ModItems.AMBER.get()));
        add(ModBlocks.AQUAMARINE_ORE.get(), block -> createOreDrop(ModBlocks.AQUAMARINE_ORE.get(), ModItems.AQUAMARINE.get()));
        add(ModBlocks.GARNET_ORE.get(), block -> createOreDrop(ModBlocks.AMBER_ORE.get(), ModItems.AMBER.get()));
        add(ModBlocks.ONYX_ORE.get(), block -> createOreDrop(ModBlocks.ONYX_ORE.get(), ModItems.ONYX.get()));
        add(ModBlocks.OPAL_ORE.get(), block -> createOreDrop(ModBlocks.OPAL_ORE.get(), ModItems.OPAL.get()));
        add(ModBlocks.PEARL_ORE.get(), block -> createOreDrop(ModBlocks.PEARL_ORE.get(), ModItems.PEARL.get()));
        add(ModBlocks.PERIDOT_ORE.get(), block -> createOreDrop(ModBlocks.PERIDOT_ORE.get(), ModItems.PERIDOT.get()));
        add(ModBlocks.RUBY_ORE.get(), block -> createOreDrop(ModBlocks.RUBY_ORE.get(), ModItems.RUBY.get()));
        add(ModBlocks.SAPPHIRE_ORE.get(), block -> createOreDrop(ModBlocks.SAPPHIRE_ORE.get(), ModItems.SAPPHIRE.get()));
        add(ModBlocks.TOPAZ_ORE.get(), block -> createOreDrop(ModBlocks.TOPAZ_ORE.get(), ModItems.TOPAZ.get()));
        add(ModBlocks.TOURMALINE_ORE.get(), block -> createOreDrop(ModBlocks.AMBER_ORE.get(), ModItems.AMBER.get()));
        add(ModBlocks.TURQUOISE_ORE.get(), block -> createOreDrop(ModBlocks.TURQUOISE_ORE.get(), ModItems.TURQUOISE.get()));
        
        //Deepslate ores
        add(ModBlocks.AMBER_DEEPSLATE_ORE.get(), block -> createOreDrop(ModBlocks.AMBER_DEEPSLATE_ORE.get(), ModItems.AMBER.get()));
        add(ModBlocks.AQUAMARINE_DEEPSLATE_ORE.get(), block -> createOreDrop(ModBlocks.AQUAMARINE_DEEPSLATE_ORE.get(), ModItems.AQUAMARINE.get()));
        add(ModBlocks.GARNET_DEEPSLATE_ORE.get(), block -> createOreDrop(ModBlocks.AMBER_DEEPSLATE_ORE.get(), ModItems.AMBER.get()));
        add(ModBlocks.ONYX_DEEPSLATE_ORE.get(), block -> createOreDrop(ModBlocks.ONYX_DEEPSLATE_ORE.get(), ModItems.ONYX.get()));
        add(ModBlocks.OPAL_DEEPSLATE_ORE.get(), block -> createOreDrop(ModBlocks.OPAL_DEEPSLATE_ORE.get(), ModItems.OPAL.get()));
        add(ModBlocks.PEARL_DEEPSLATE_ORE.get(), block -> createOreDrop(ModBlocks.PEARL_DEEPSLATE_ORE.get(), ModItems.PEARL.get()));
        add(ModBlocks.PERIDOT_DEEPSLATE_ORE.get(), block -> createOreDrop(ModBlocks.PERIDOT_DEEPSLATE_ORE.get(), ModItems.PERIDOT.get()));
        add(ModBlocks.RUBY_DEEPSLATE_ORE.get(), block -> createOreDrop(ModBlocks.RUBY_DEEPSLATE_ORE.get(), ModItems.RUBY.get()));
        add(ModBlocks.SAPPHIRE_DEEPSLATE_ORE.get(), block -> createOreDrop(ModBlocks.SAPPHIRE_DEEPSLATE_ORE.get(), ModItems.SAPPHIRE.get()));
        add(ModBlocks.TOPAZ_DEEPSLATE_ORE.get(), block -> createOreDrop(ModBlocks.TOPAZ_DEEPSLATE_ORE.get(), ModItems.TOPAZ.get()));
        add(ModBlocks.TOURMALINE_DEEPSLATE_ORE.get(), block -> createOreDrop(ModBlocks.AMBER_DEEPSLATE_ORE.get(), ModItems.AMBER.get()));
        add(ModBlocks.TURQUOISE_DEEPSLATE_ORE.get(), block -> createOreDrop(ModBlocks.TURQUOISE_DEEPSLATE_ORE.get(), ModItems.TURQUOISE.get()));
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }
}
