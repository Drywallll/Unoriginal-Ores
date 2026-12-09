package com.drywallll.unoriginalores.datagen;
//This entire file might not even be needed due to the lack of item tags
import com.drywallll.unoriginalores.UnoriginalOres;
import com.drywallll.unoriginalores.block.ModBlocks;
import com.drywallll.unoriginalores.item.ModItems;
import com.drywallll.unoriginalores.util.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends ItemTagsProvider {

    public ModItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, UnoriginalOres.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(ItemTags.SWORDS)
                .add(ModItems.AMBER_SWORD.get())
                .add(ModItems.AQUAMARINE_SWORD.get())
                .add(ModItems.GARNET_SWORD.get())
                .add(ModItems.ONYX_SWORD.get())
                .add(ModItems.OPAL_SWORD.get())
                .add(ModItems.PEARL_SWORD.get())
                .add(ModItems.PERIDOT_SWORD.get())
                .add(ModItems.RUBY_SWORD.get())
                .add(ModItems.SAPPHIRE_SWORD.get())
                .add(ModItems.TOPAZ_SWORD.get())
                .add(ModItems.TOURMALINE_SWORD.get())
                .add(ModItems.TURQUOISE_SWORD.get());

        tag(ItemTags.PICKAXES)
                .add(ModItems.AMBER_PICKAXE.get())
                .add(ModItems.AQUAMARINE_PICKAXE.get())
                .add(ModItems.GARNET_PICKAXE.get())
                .add(ModItems.ONYX_PICKAXE.get())
                .add(ModItems.OPAL_PICKAXE.get())
                .add(ModItems.PEARL_PICKAXE.get())
                .add(ModItems.PERIDOT_PICKAXE.get())
                .add(ModItems.RUBY_PICKAXE.get())
                .add(ModItems.SAPPHIRE_PICKAXE.get())
                .add(ModItems.TOPAZ_PICKAXE.get())
                .add(ModItems.TOURMALINE_PICKAXE.get())
                .add(ModItems.TURQUOISE_PICKAXE.get());

        tag(ItemTags.AXES)
                .add(ModItems.AMBER_AXE.get())
                .add(ModItems.AQUAMARINE_AXE.get())
                .add(ModItems.GARNET_AXE.get())
                .add(ModItems.ONYX_AXE.get())
                .add(ModItems.OPAL_AXE.get())
                .add(ModItems.PEARL_AXE.get())
                .add(ModItems.PERIDOT_AXE.get())
                .add(ModItems.RUBY_AXE.get())
                .add(ModItems.SAPPHIRE_AXE.get())
                .add(ModItems.TOPAZ_AXE.get())
                .add(ModItems.TOURMALINE_AXE.get())
                .add(ModItems.TURQUOISE_AXE.get());

        tag(ItemTags.SHOVELS)
                .add(ModItems.AMBER_SHOVEL.get())
                .add(ModItems.AQUAMARINE_SHOVEL.get())
                .add(ModItems.GARNET_SHOVEL.get())
                .add(ModItems.ONYX_SHOVEL.get())
                .add(ModItems.OPAL_SHOVEL.get())
                .add(ModItems.PEARL_SHOVEL.get())
                .add(ModItems.PERIDOT_SHOVEL.get())
                .add(ModItems.RUBY_SHOVEL.get())
                .add(ModItems.SAPPHIRE_SHOVEL.get())
                .add(ModItems.TOPAZ_SHOVEL.get())
                .add(ModItems.TOURMALINE_SHOVEL.get())
                .add(ModItems.TURQUOISE_SHOVEL.get());

        tag(ItemTags.HOES)
                .add(ModItems.AMBER_HOE.get())
                .add(ModItems.AQUAMARINE_HOE.get())
                .add(ModItems.GARNET_HOE.get())
                .add(ModItems.ONYX_HOE.get())
                .add(ModItems.OPAL_HOE.get())
                .add(ModItems.PEARL_HOE.get())
                .add(ModItems.PERIDOT_HOE.get())
                .add(ModItems.RUBY_HOE.get())
                .add(ModItems.SAPPHIRE_HOE.get())
                .add(ModItems.TOPAZ_HOE.get())
                .add(ModItems.TOURMALINE_HOE.get())
                .add(ModItems.TURQUOISE_HOE.get());

    }


}
