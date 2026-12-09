package com.drywallll.unoriginalores.datagen;

import com.drywallll.unoriginalores.item.ModItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModItemModelProvider extends ItemModelProvider {


    public ModItemModelProvider(PackOutput output, String modid, ExistingFileHelper existingFileHelper) {
        super(output, modid, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        //RUBY TOOLS
        handheldItem(ModItems.RUBY_HOE.get());
        handheldItem(ModItems.RUBY_AXE.get());
        handheldItem(ModItems.RUBY_PICKAXE.get());
        handheldItem(ModItems.RUBY_SHOVEL.get());
        handheldItem(ModItems.RUBY_SWORD.get());
        
        //AMBER TOOLS
        handheldItem(ModItems.AMBER_HOE.get());
        handheldItem(ModItems.AMBER_AXE.get());
        handheldItem(ModItems.AMBER_PICKAXE.get());
        handheldItem(ModItems.AMBER_SHOVEL.get());
        handheldItem(ModItems.AMBER_SWORD.get());
        
        //AQUAMARINE TOOLS
        handheldItem(ModItems.AQUAMARINE_HOE.get());
        handheldItem(ModItems.AQUAMARINE_AXE.get());
        handheldItem(ModItems.AQUAMARINE_PICKAXE.get());
        handheldItem(ModItems.AQUAMARINE_SHOVEL.get());
        handheldItem(ModItems.AQUAMARINE_SWORD.get());
        
        //GARNET TOOLS
        handheldItem(ModItems.GARNET_HOE.get());
        handheldItem(ModItems.GARNET_AXE.get());
        handheldItem(ModItems.GARNET_PICKAXE.get());
        handheldItem(ModItems.GARNET_SHOVEL.get());
        handheldItem(ModItems.GARNET_SWORD.get());
        
        //ONYX TOOLS
        handheldItem(ModItems.ONYX_HOE.get());
        handheldItem(ModItems.ONYX_AXE.get());
        handheldItem(ModItems.ONYX_PICKAXE.get());
        handheldItem(ModItems.ONYX_SHOVEL.get());
        handheldItem(ModItems.ONYX_SWORD.get());
        
        //OPAL TOOLS
        handheldItem(ModItems.OPAL_HOE.get());
        handheldItem(ModItems.OPAL_AXE.get());
        handheldItem(ModItems.OPAL_PICKAXE.get());
        handheldItem(ModItems.OPAL_SHOVEL.get());
        handheldItem(ModItems.OPAL_SWORD.get());
        
        //PEARL TOOLS
        handheldItem(ModItems.PEARL_HOE.get());
        handheldItem(ModItems.PEARL_AXE.get());
        handheldItem(ModItems.PEARL_PICKAXE.get());
        handheldItem(ModItems.PEARL_SHOVEL.get());
        handheldItem(ModItems.PEARL_SWORD.get());
        
        //PERIDOT TOOLS
        handheldItem(ModItems.PERIDOT_HOE.get());
        handheldItem(ModItems.PERIDOT_AXE.get());
        handheldItem(ModItems.PERIDOT_PICKAXE.get());
        handheldItem(ModItems.PERIDOT_SHOVEL.get());
        handheldItem(ModItems.PERIDOT_SWORD.get());
        
        //SAPPHIRE TOOLS
        handheldItem(ModItems.SAPPHIRE_HOE.get());
        handheldItem(ModItems.SAPPHIRE_AXE.get());
        handheldItem(ModItems.SAPPHIRE_PICKAXE.get());
        handheldItem(ModItems.SAPPHIRE_SHOVEL.get());
        handheldItem(ModItems.SAPPHIRE_SWORD.get());
        
        //TOPAZ TOOLS
        handheldItem(ModItems.TOPAZ_HOE.get());
        handheldItem(ModItems.TOPAZ_AXE.get());
        handheldItem(ModItems.TOPAZ_PICKAXE.get());
        handheldItem(ModItems.TOPAZ_SHOVEL.get());
        handheldItem(ModItems.TOPAZ_SWORD.get());
        
        //TOURMALINE TOOLS
        handheldItem(ModItems.TOURMALINE_HOE.get());
        handheldItem(ModItems.TOURMALINE_AXE.get());
        handheldItem(ModItems.TOURMALINE_PICKAXE.get());
        handheldItem(ModItems.TOURMALINE_SHOVEL.get());
        handheldItem(ModItems.TOURMALINE_SWORD.get());
        
        //TURQUOISE TOOLS
        handheldItem(ModItems.TURQUOISE_HOE.get());
        handheldItem(ModItems.TURQUOISE_AXE.get());
        handheldItem(ModItems.TURQUOISE_PICKAXE.get());
        handheldItem(ModItems.TURQUOISE_SHOVEL.get());
        handheldItem(ModItems.TURQUOISE_SWORD.get());
        
        //Gems WILL HAVE TO MOVE GRAPPLE HOOKS LATER
        basicItem(ModItems.AMBER.get());
        basicItem(ModItems.AMBER_GRAPPLE_HOOK.get());
        basicItem(ModItems.AQUAMARINE.get());
        basicItem(ModItems.AQUAMARINE_GRAPPLE_HOOK.get());
        basicItem(ModItems.GARNET.get());
        basicItem(ModItems.GARNET_GRAPPLE_HOOK.get());
        basicItem(ModItems.ONYX.get());
        basicItem(ModItems.ONYX_GRAPPLE_HOOK.get());
        basicItem(ModItems.OPAL.get());
        basicItem(ModItems.OPAL_GRAPPLE_HOOK.get());
        basicItem(ModItems.PEARL.get());
        basicItem(ModItems.PEARL_GRAPPLE_HOOK.get());
        basicItem(ModItems.PERIDOT.get());
        basicItem(ModItems.PERIDOT_GRAPPLE_HOOK.get());
        basicItem(ModItems.RUBY.get());
        basicItem(ModItems.RUBY_GRAPPLE_HOOK.get());
        basicItem(ModItems.SAPPHIRE.get());
        basicItem(ModItems.SAPPHIRE_GRAPPLE_HOOK.get());
        basicItem(ModItems.TOPAZ.get());
        basicItem(ModItems.TOPAZ_GRAPPLE_HOOK.get());
        basicItem(ModItems.TOURMALINE.get());
        basicItem(ModItems.TOURMALINE_GRAPPLE_HOOK.get());
        basicItem(ModItems.TURQUOISE.get());
        basicItem(ModItems.TURQUOISE_GRAPPLE_HOOK.get());
    }
}