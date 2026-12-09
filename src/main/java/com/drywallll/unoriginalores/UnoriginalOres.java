/*REMINDER TO SELF!!!!!!!!!!
- Create tool and armor sets for every ore that doesn't have them: coal, amethyst, copper, lapis lazuli, quarts (because why not), and emerald
- Add the rest of the birthstones as ores. Each one should have their own respective tool and armor sets
- Look up the density, hardness, etc. to figure out which tools/armor will be stronger and last longer and such
- If I feel like it, add in the grappling hooks that terraria has (probabably won't do this)
- None of these will need to be smelted as these are gemstones.
- Figure out how I will do ore rarity for this as well
- Potentially change location rarity for emerald?
- Make coal a shitty sidegrade to iron that all tools can be smelted
- Make copper another shitty sidegrade to iron, but stronger than coal
- Make dirt armor and weapons a thing, just for fun (ANOTHER MOD IDEA!!!! NOT THIS MOD!!!!!!)
- Make emerald a sidegrade to diamond
- Make quarts another sidegrade to diamond
- Figure out how to make all of these different from each other in unique ways that aren't some sort of attribute change or outside stat boost (something to do with durability vs armor or something like that)
- Make sprites for everything (of course)
- Probably using photoshop on pc to do this
- Or potentially that one github app that seems to do the same stuff.
- Or potentially just finding one mod that has some sprites and modifying them.
 */

package com.drywallll.unoriginalores;

import com.drywallll.unoriginalores.block.ModBlocks;
import com.drywallll.unoriginalores.item.ModItems;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(UnoriginalOres.MOD_ID)
public class UnoriginalOres {
    public static final String MOD_ID = "unoriginalores";
    public static final Logger LOGGER = LogUtils.getLogger();


    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public UnoriginalOres(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);

        // Register ourselves for server and other game events we are interested in.
        // Note that this is necessary if and only if we want *this* class (UnoriginalOres) to respond directly to events.
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        NeoForge.EVENT_BUS.register(this);
        UnoriginalOresCreativeTab.register(modEventBus);

        ModItems.ITEMS.register(modEventBus);
        ModBlocks.BLOCKS.register(modEventBus);

        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);

        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {

    }

    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if(event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(ModItems.TOPAZ);
            event.accept(ModItems.AMBER);
            event.accept(ModItems.SAPPHIRE);
            event.accept(ModItems.RUBY);
            event.accept(ModItems.AQUAMARINE);
            event.accept(ModItems.GARNET);
            event.accept(ModItems.ONYX);
            event.accept(ModItems.OPAL);
            event.accept(ModItems.PEARL);
            event.accept(ModItems.PERIDOT);
            event.accept(ModItems.TOURMALINE);
            event.accept(ModItems.TURQUOISE);
        }

        if(event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(ModItems.TOPAZ_GRAPPLE_HOOK);
            event.accept(ModItems.AMBER_GRAPPLE_HOOK);
            event.accept(ModItems.SAPPHIRE_GRAPPLE_HOOK);
            event.accept(ModItems.RUBY_GRAPPLE_HOOK);
            event.accept(ModItems.GARNET_GRAPPLE_HOOK);
            event.accept(ModItems.AQUAMARINE_GRAPPLE_HOOK);
            event.accept(ModItems.PEARL_GRAPPLE_HOOK);
            event.accept(ModItems.PERIDOT_GRAPPLE_HOOK);
            event.accept(ModItems.TOURMALINE_GRAPPLE_HOOK);
            event.accept(ModItems.ONYX_GRAPPLE_HOOK);
            event.accept(ModItems.OPAL_GRAPPLE_HOOK);
            event.accept(ModItems.TURQUOISE_GRAPPLE_HOOK);
        }

        if(event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS){
            event.accept(ModBlocks.TOPAZ_BLOCK);
            event.accept(ModBlocks.AMBER_BLOCK);
            event.accept(ModBlocks.SAPPHIRE_BLOCK);
            event.accept(ModBlocks.RUBY_BLOCK);
            event.accept(ModBlocks.GARNET_BLOCK);
            event.accept(ModBlocks.OPAL_BLOCK);
            event.accept(ModBlocks.PERIDOT_BLOCK);
            event.accept(ModBlocks.TOURMALINE_BLOCK);
            event.accept(ModBlocks.ONYX_BLOCK);
            event.accept(ModBlocks.TURQUOISE_BLOCK);
            event.accept(ModBlocks.PEARL_BLOCK);
            event.accept(ModBlocks.AQUAMARINE_BLOCK);
            
            event.accept(ModBlocks.RUBY_ORE);
            event.accept(ModBlocks.TOPAZ_ORE);
            event.accept(ModBlocks.AMBER_ORE);
            event.accept(ModBlocks.SAPPHIRE_ORE);
            event.accept(ModBlocks.GARNET_ORE);
            event.accept(ModBlocks.OPAL_ORE);
            event.accept(ModBlocks.PERIDOT_ORE);
            event.accept(ModBlocks.TOURMALINE_ORE);
            event.accept(ModBlocks.ONYX_ORE);
            event.accept(ModBlocks.TURQUOISE_ORE);
            event.accept(ModBlocks.PEARL_ORE);
            event.accept(ModBlocks.AQUAMARINE_ORE);
            

            event.accept(ModBlocks.TOPAZ_DEEPSLATE_ORE);
            event.accept(ModBlocks.AMBER_DEEPSLATE_ORE);
            event.accept(ModBlocks.SAPPHIRE_DEEPSLATE_ORE);
            event.accept(ModBlocks.RUBY_DEEPSLATE_ORE);
            event.accept(ModBlocks.GARNET_DEEPSLATE_ORE);
            event.accept(ModBlocks.OPAL_DEEPSLATE_ORE);
            event.accept(ModBlocks.PERIDOT_DEEPSLATE_ORE);
            event.accept(ModBlocks.TOURMALINE_DEEPSLATE_ORE);
            event.accept(ModBlocks.ONYX_DEEPSLATE_ORE);
            event.accept(ModBlocks.TURQUOISE_DEEPSLATE_ORE);
            event.accept(ModBlocks.PEARL_DEEPSLATE_ORE);
            event.accept(ModBlocks.AQUAMARINE_DEEPSLATE_ORE);
            
        }
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }

    //@EventBusSubscriber(modid = MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents
    {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {

        }
    }

}
