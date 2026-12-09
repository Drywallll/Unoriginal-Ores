package com.drywallll.unoriginalores;

import com.drywallll.unoriginalores.block.ModBlocks;
import com.drywallll.unoriginalores.item.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class UnoriginalOresCreativeTab {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, UnoriginalOres.MOD_ID);

    public static final Supplier<CreativeModeTab> UNORIGINAL_ORES_TAB = CREATIVE_MODE_TAB.register("unoriginal_ores_tab", () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.RUBY.get())).title(Component.translatable("creativetab.unoriginalores.items")).displayItems(((itemDisplayParameters, output) -> {
        //GEMS
        output.accept(ModItems.RUBY);
        output.accept(ModItems.AMBER);
        output.accept(ModItems.SAPPHIRE);
        output.accept(ModItems.TOPAZ);
        output.accept(ModItems.GARNET);
        output.accept(ModItems.ONYX);
        output.accept(ModItems.AQUAMARINE);
        output.accept(ModItems.TURQUOISE);
        output.accept(ModItems.PEARL);
        output.accept(ModItems.PERIDOT);
        output.accept(ModItems.OPAL);
        output.accept(ModItems.TOURMALINE);
        
        //BLOCKS
        output.accept(ModBlocks.RUBY_BLOCK);
        output.accept(ModBlocks.AMBER_BLOCK);
        output.accept(ModBlocks.SAPPHIRE_BLOCK);
        output.accept(ModBlocks.TOPAZ_BLOCK);
        output.accept(ModBlocks.GARNET_BLOCK);
        output.accept(ModBlocks.ONYX_BLOCK);
        output.accept(ModBlocks.AQUAMARINE_BLOCK);
        output.accept(ModBlocks.TURQUOISE_BLOCK);
        output.accept(ModBlocks.PEARL_BLOCK);
        output.accept(ModBlocks.PERIDOT_BLOCK);
        output.accept(ModBlocks.OPAL_BLOCK);
        output.accept(ModBlocks.TOURMALINE_BLOCK);
        
        //ORES
        output.accept(ModBlocks.RUBY_ORE);
        output.accept(ModBlocks.AMBER_ORE);
        output.accept(ModBlocks.SAPPHIRE_ORE);
        output.accept(ModBlocks.TOPAZ_ORE);
        output.accept(ModBlocks.GARNET_ORE);
        output.accept(ModBlocks.ONYX_ORE);
        output.accept(ModBlocks.AQUAMARINE_ORE);
        output.accept(ModBlocks.TURQUOISE_ORE);
        output.accept(ModBlocks.PEARL_ORE);
        output.accept(ModBlocks.PERIDOT_ORE);
        output.accept(ModBlocks.OPAL_ORE);
        output.accept(ModBlocks.TOURMALINE_ORE);
        
        //DEEPSLATE ORES
        output.accept(ModBlocks.RUBY_DEEPSLATE_ORE);
        output.accept(ModBlocks.AMBER_DEEPSLATE_ORE);
        output.accept(ModBlocks.SAPPHIRE_DEEPSLATE_ORE);
        output.accept(ModBlocks.TOPAZ_DEEPSLATE_ORE);
        output.accept(ModBlocks.GARNET_DEEPSLATE_ORE);
        output.accept(ModBlocks.ONYX_DEEPSLATE_ORE);
        output.accept(ModBlocks.AQUAMARINE_DEEPSLATE_ORE);
        output.accept(ModBlocks.TURQUOISE_DEEPSLATE_ORE);
        output.accept(ModBlocks.PEARL_DEEPSLATE_ORE);
        output.accept(ModBlocks.PERIDOT_DEEPSLATE_ORE);
        output.accept(ModBlocks.OPAL_DEEPSLATE_ORE);
        output.accept(ModBlocks.TOURMALINE_DEEPSLATE_ORE);
        
        //GRAPPLE HOOKS
        output.accept(ModItems.RUBY_GRAPPLE_HOOK);
        output.accept(ModItems.AMBER_GRAPPLE_HOOK);
        output.accept(ModItems.SAPPHIRE_GRAPPLE_HOOK);
        output.accept(ModItems.TOPAZ_GRAPPLE_HOOK);
        output.accept(ModItems.GARNET_GRAPPLE_HOOK);
        output.accept(ModItems.ONYX_GRAPPLE_HOOK);
        output.accept(ModItems.AQUAMARINE_GRAPPLE_HOOK);
        output.accept(ModItems.TURQUOISE_GRAPPLE_HOOK);
        output.accept(ModItems.PEARL_GRAPPLE_HOOK);
        output.accept(ModItems.PERIDOT_GRAPPLE_HOOK);
        output.accept(ModItems.OPAL_GRAPPLE_HOOK);
        output.accept(ModItems.TOURMALINE_GRAPPLE_HOOK);

        //SWORDS
        output.accept(ModItems.RUBY_SWORD);
        output.accept(ModItems.AMBER_SWORD);
        output.accept(ModItems.SAPPHIRE_SWORD);
        output.accept(ModItems.TOPAZ_SWORD);
        output.accept(ModItems.GARNET_SWORD);
        output.accept(ModItems.ONYX_SWORD);
        output.accept(ModItems.AQUAMARINE_SWORD);
        output.accept(ModItems.TURQUOISE_SWORD);
        output.accept(ModItems.PEARL_SWORD);
        output.accept(ModItems.PERIDOT_SWORD);
        output.accept(ModItems.OPAL_SWORD);
        output.accept(ModItems.TOURMALINE_SWORD);

        //PICKAXE
        output.accept(ModItems.RUBY_PICKAXE);
        output.accept(ModItems.AMBER_PICKAXE);
        output.accept(ModItems.SAPPHIRE_PICKAXE);
        output.accept(ModItems.TOPAZ_PICKAXE);
        output.accept(ModItems.GARNET_PICKAXE);
        output.accept(ModItems.ONYX_PICKAXE);
        output.accept(ModItems.AQUAMARINE_PICKAXE);
        output.accept(ModItems.TURQUOISE_PICKAXE);
        output.accept(ModItems.PEARL_PICKAXE);
        output.accept(ModItems.PERIDOT_PICKAXE);
        output.accept(ModItems.OPAL_PICKAXE);
        output.accept(ModItems.TOURMALINE_PICKAXE);

        //SHOVEL
        output.accept(ModItems.RUBY_SHOVEL);
        output.accept(ModItems.AMBER_SHOVEL);
        output.accept(ModItems.SAPPHIRE_SHOVEL);
        output.accept(ModItems.TOPAZ_SHOVEL);
        output.accept(ModItems.GARNET_SHOVEL);
        output.accept(ModItems.ONYX_SHOVEL);
        output.accept(ModItems.AQUAMARINE_SHOVEL);
        output.accept(ModItems.TURQUOISE_SHOVEL);
        output.accept(ModItems.PEARL_SHOVEL);
        output.accept(ModItems.PERIDOT_SHOVEL);
        output.accept(ModItems.OPAL_SHOVEL);
        output.accept(ModItems.TOURMALINE_SHOVEL);

        //AXES
        output.accept(ModItems.RUBY_AXE);
        output.accept(ModItems.AMBER_AXE);
        output.accept(ModItems.SAPPHIRE_AXE);
        output.accept(ModItems.TOPAZ_AXE);
        output.accept(ModItems.GARNET_AXE);
        output.accept(ModItems.ONYX_AXE);
        output.accept(ModItems.AQUAMARINE_AXE);
        output.accept(ModItems.TURQUOISE_AXE);
        output.accept(ModItems.PEARL_AXE);
        output.accept(ModItems.PERIDOT_AXE);
        output.accept(ModItems.OPAL_AXE);
        output.accept(ModItems.TOURMALINE_AXE);

        //HOES
        output.accept(ModItems.RUBY_HOE);
        output.accept(ModItems.AMBER_HOE);
        output.accept(ModItems.SAPPHIRE_HOE);
        output.accept(ModItems.TOPAZ_HOE);
        output.accept(ModItems.GARNET_HOE);
        output.accept(ModItems.ONYX_HOE);
        output.accept(ModItems.AQUAMARINE_HOE);
        output.accept(ModItems.TURQUOISE_HOE);
        output.accept(ModItems.PEARL_HOE);
        output.accept(ModItems.PERIDOT_HOE);
        output.accept(ModItems.OPAL_HOE);
        output.accept(ModItems.TOURMALINE_HOE);

                }))
            .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
