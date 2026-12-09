package com.drywallll.unoriginalores.item;

import com.drywallll.unoriginalores.UnoriginalOres;
import com.drywallll.unoriginalores.item.custom.GrappleItem;
import com.drywallll.unoriginalores.item.custom.ModToolTiers;
import net.minecraft.world.item.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(UnoriginalOres.MOD_ID);

    public static final DeferredItem<Item> RUBY = ITEMS.register("ruby", () -> new Item(new Item.Properties()));
    public static final DeferredItem<SwordItem> RUBY_SWORD = ITEMS.register("ruby_sword", () -> new SwordItem(ModToolTiers.RUBY, new Item.Properties(). attributes(SwordItem.createAttributes(ModToolTiers.RUBY, 700, -4f))));
    public static final DeferredItem<PickaxeItem> RUBY_PICKAXE = ITEMS.register("ruby_pickaxe", () -> new PickaxeItem(ModToolTiers.RUBY, new Item.Properties().attributes(PickaxeItem.createAttributes(ModToolTiers.RUBY, 699, -4f))));
    public static final DeferredItem<ShovelItem> RUBY_SHOVEL = ITEMS.register("ruby_shovel",() -> new ShovelItem(ModToolTiers.RUBY, new Item.Properties().attributes(ShovelItem.createAttributes(ModToolTiers.RUBY, 700, -4f))));
    public static final DeferredItem<AxeItem> RUBY_AXE = ITEMS.register("ruby_axe", () -> new AxeItem(ModToolTiers.RUBY, new Item.Properties().attributes(AxeItem.createAttributes(ModToolTiers.RUBY, 700, -4f))));
    public static final DeferredItem<HoeItem> RUBY_HOE = ITEMS.register("ruby_hoe", () -> new HoeItem(ModToolTiers.RUBY, new Item.Properties().attributes(HoeItem.createAttributes(ModToolTiers.RUBY, 700, -4f))));
    public static final DeferredItem<GrappleItem> RUBY_GRAPPLE_HOOK = ITEMS.register("ruby_grapple_hook", () -> new GrappleItem(new Item.Properties()));

    public static final DeferredItem<Item> AMBER = ITEMS.register("amber", () -> new Item(new Item.Properties()));
    public static final DeferredItem<SwordItem> AMBER_SWORD = ITEMS.register("amber_sword", () -> new SwordItem(ModToolTiers.AMBER, new Item.Properties(). attributes(SwordItem.createAttributes(ModToolTiers.AMBER, 700, -4f))));
    public static final DeferredItem<PickaxeItem> AMBER_PICKAXE = ITEMS.register("amber_pickaxe", () -> new PickaxeItem(ModToolTiers.AMBER, new Item.Properties().attributes(PickaxeItem.createAttributes(ModToolTiers.AMBER, 699, -4f))));
    public static final DeferredItem<ShovelItem> AMBER_SHOVEL = ITEMS.register("amber_shovel",() -> new ShovelItem(ModToolTiers.AMBER, new Item.Properties().attributes(ShovelItem.createAttributes(ModToolTiers.AMBER, 700, -4f))));
    public static final DeferredItem<AxeItem> AMBER_AXE = ITEMS.register("amber_axe", () -> new AxeItem(ModToolTiers.AMBER, new Item.Properties().attributes(AxeItem.createAttributes(ModToolTiers.AMBER, 700, -4f))));
    public static final DeferredItem<HoeItem> AMBER_HOE = ITEMS.register("amber_hoe", () -> new HoeItem(ModToolTiers.AMBER, new Item.Properties().attributes(HoeItem.createAttributes(ModToolTiers.AMBER, 700, -4f))));
    public static final DeferredItem<GrappleItem> AMBER_GRAPPLE_HOOK = ITEMS.register("amber_grapple_hook", () -> new GrappleItem(new Item.Properties()));

    public static final DeferredItem<Item> SAPPHIRE = ITEMS.register("sapphire", () -> new Item(new Item.Properties()));
    public static final DeferredItem<SwordItem> SAPPHIRE_SWORD = ITEMS.register("sapphire_sword", () -> new SwordItem(ModToolTiers.SAPPHIRE, new Item.Properties(). attributes(SwordItem.createAttributes(ModToolTiers.SAPPHIRE, 700, -4f))));
    public static final DeferredItem<PickaxeItem> SAPPHIRE_PICKAXE = ITEMS.register("sapphire_pickaxe", () -> new PickaxeItem(ModToolTiers.SAPPHIRE, new Item.Properties().attributes(PickaxeItem.createAttributes(ModToolTiers.SAPPHIRE, 699, -4f))));
    public static final DeferredItem<ShovelItem> SAPPHIRE_SHOVEL = ITEMS.register("sapphire_shovel",() -> new ShovelItem(ModToolTiers.SAPPHIRE, new Item.Properties().attributes(ShovelItem.createAttributes(ModToolTiers.SAPPHIRE, 700, -4f))));
    public static final DeferredItem<AxeItem> SAPPHIRE_AXE = ITEMS.register("sapphire_axe", () -> new AxeItem(ModToolTiers.SAPPHIRE, new Item.Properties().attributes(AxeItem.createAttributes(ModToolTiers.SAPPHIRE, 700, -4f))));
    public static final DeferredItem<HoeItem> SAPPHIRE_HOE = ITEMS.register("sapphire_hoe", () -> new HoeItem(ModToolTiers.SAPPHIRE, new Item.Properties().attributes(HoeItem.createAttributes(ModToolTiers.SAPPHIRE, 700, -4f))));
    public static final DeferredItem<GrappleItem> SAPPHIRE_GRAPPLE_HOOK = ITEMS.register("sapphire_grapple_hook", () -> new GrappleItem(new Item.Properties()));

    public static final DeferredItem<Item> TOPAZ = ITEMS.register("topaz", () -> new Item(new Item.Properties()));
    public static final DeferredItem<SwordItem> TOPAZ_SWORD = ITEMS.register("topaz_sword", () -> new SwordItem(ModToolTiers.TOPAZ, new Item.Properties(). attributes(SwordItem.createAttributes(ModToolTiers.TOPAZ, 700, -4f))));
    public static final DeferredItem<PickaxeItem> TOPAZ_PICKAXE = ITEMS.register("topaz_pickaxe", () -> new PickaxeItem(ModToolTiers.TOPAZ, new Item.Properties().attributes(PickaxeItem.createAttributes(ModToolTiers.TOPAZ, 699, -4f))));
    public static final DeferredItem<ShovelItem> TOPAZ_SHOVEL = ITEMS.register("topaz_shovel",() -> new ShovelItem(ModToolTiers.TOPAZ, new Item.Properties().attributes(ShovelItem.createAttributes(ModToolTiers.TOPAZ, 700, -4f))));
    public static final DeferredItem<AxeItem> TOPAZ_AXE = ITEMS.register("topaz_axe", () -> new AxeItem(ModToolTiers.TOPAZ, new Item.Properties().attributes(AxeItem.createAttributes(ModToolTiers.TOPAZ, 700, -4f))));
    public static final DeferredItem<HoeItem> TOPAZ_HOE = ITEMS.register("topaz_hoe", () -> new HoeItem(ModToolTiers.TOPAZ, new Item.Properties().attributes(HoeItem.createAttributes(ModToolTiers.TOPAZ, 700, -4f))));
    public static final DeferredItem<GrappleItem> TOPAZ_GRAPPLE_HOOK = ITEMS.register("topaz_grapple_hook", () -> new GrappleItem(new Item.Properties()));

    public static final DeferredItem<Item> GARNET = ITEMS.register("garnet", () -> new Item(new Item.Properties()));
    public static final DeferredItem<SwordItem> GARNET_SWORD = ITEMS.register("garnet_sword", () -> new SwordItem(ModToolTiers.GARNET, new Item.Properties(). attributes(SwordItem.createAttributes(ModToolTiers.GARNET, 700, -4f))));
    public static final DeferredItem<PickaxeItem> GARNET_PICKAXE = ITEMS.register("garnet_pickaxe", () -> new PickaxeItem(ModToolTiers.GARNET, new Item.Properties().attributes(PickaxeItem.createAttributes(ModToolTiers.GARNET, 699, -4f))));
    public static final DeferredItem<ShovelItem> GARNET_SHOVEL = ITEMS.register("garnet_shovel",() -> new ShovelItem(ModToolTiers.GARNET, new Item.Properties().attributes(ShovelItem.createAttributes(ModToolTiers.GARNET, 700, -4f))));
    public static final DeferredItem<AxeItem> GARNET_AXE = ITEMS.register("garnet_axe", () -> new AxeItem(ModToolTiers.GARNET, new Item.Properties().attributes(AxeItem.createAttributes(ModToolTiers.GARNET, 700, -4f))));
    public static final DeferredItem<HoeItem> GARNET_HOE = ITEMS.register("garnet_hoe", () -> new HoeItem(ModToolTiers.GARNET, new Item.Properties().attributes(HoeItem.createAttributes(ModToolTiers.GARNET, 700, -4f))));
    public static final DeferredItem<GrappleItem> GARNET_GRAPPLE_HOOK = ITEMS.register("garnet_grapple_hook", () -> new GrappleItem(new Item.Properties()));

    public static final DeferredItem<Item> AQUAMARINE = ITEMS.register("aquamarine", () -> new Item(new Item.Properties()));
    public static final DeferredItem<SwordItem> AQUAMARINE_SWORD = ITEMS.register("aquamarine_sword", () -> new SwordItem(ModToolTiers.AQUAMARINE, new Item.Properties(). attributes(SwordItem.createAttributes(ModToolTiers.AQUAMARINE, 700, -4f))));
    public static final DeferredItem<PickaxeItem> AQUAMARINE_PICKAXE = ITEMS.register("aquamarine_pickaxe", () -> new PickaxeItem(ModToolTiers.AQUAMARINE, new Item.Properties().attributes(PickaxeItem.createAttributes(ModToolTiers.AQUAMARINE, 699, -4f))));
    public static final DeferredItem<ShovelItem> AQUAMARINE_SHOVEL = ITEMS.register("aquamarine_shovel",() -> new ShovelItem(ModToolTiers.AQUAMARINE, new Item.Properties().attributes(ShovelItem.createAttributes(ModToolTiers.AQUAMARINE, 700, -4f))));
    public static final DeferredItem<AxeItem> AQUAMARINE_AXE = ITEMS.register("aquamarine_axe", () -> new AxeItem(ModToolTiers.AQUAMARINE, new Item.Properties().attributes(AxeItem.createAttributes(ModToolTiers.AQUAMARINE, 700, -4f))));
    public static final DeferredItem<HoeItem> AQUAMARINE_HOE = ITEMS.register("aquamarine_hoe", () -> new HoeItem(ModToolTiers.AQUAMARINE, new Item.Properties().attributes(HoeItem.createAttributes(ModToolTiers.AQUAMARINE, 700, -4f))));
    public static final DeferredItem<GrappleItem> AQUAMARINE_GRAPPLE_HOOK = ITEMS.register("aquamarine_grapple_hook", () -> new GrappleItem(new Item.Properties()));

    public static final DeferredItem<Item> PEARL = ITEMS.register("pearl", () -> new Item(new Item.Properties()));
    public static final DeferredItem<SwordItem> PEARL_SWORD = ITEMS.register("pearl_sword", () -> new SwordItem(ModToolTiers.PEARL, new Item.Properties(). attributes(SwordItem.createAttributes(ModToolTiers.PEARL, 700, -4f))));
    public static final DeferredItem<PickaxeItem> PEARL_PICKAXE = ITEMS.register("pearl_pickaxe", () -> new PickaxeItem(ModToolTiers.PEARL, new Item.Properties().attributes(PickaxeItem.createAttributes(ModToolTiers.PEARL, 699, -4f))));
    public static final DeferredItem<ShovelItem> PEARL_SHOVEL = ITEMS.register("pearl_shovel",() -> new ShovelItem(ModToolTiers.PEARL, new Item.Properties().attributes(ShovelItem.createAttributes(ModToolTiers.PEARL, 700, -4f))));
    public static final DeferredItem<AxeItem> PEARL_AXE = ITEMS.register("pearl_axe", () -> new AxeItem(ModToolTiers.PEARL, new Item.Properties().attributes(AxeItem.createAttributes(ModToolTiers.PEARL, 700, -4f))));
    public static final DeferredItem<HoeItem> PEARL_HOE = ITEMS.register("pearl_hoe", () -> new HoeItem(ModToolTiers.PEARL, new Item.Properties().attributes(HoeItem.createAttributes(ModToolTiers.PEARL, 700, -4f))));
    public static final DeferredItem<GrappleItem> PEARL_GRAPPLE_HOOK = ITEMS.register("pearl_grapple_hook", () -> new GrappleItem(new Item.Properties()));

    public static final DeferredItem<Item> PERIDOT = ITEMS.register("peridot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<SwordItem> PERIDOT_SWORD = ITEMS.register("peridot_sword", () -> new SwordItem(ModToolTiers.PERIDOT, new Item.Properties(). attributes(SwordItem.createAttributes(ModToolTiers.PERIDOT, 700, -4f))));
    public static final DeferredItem<PickaxeItem> PERIDOT_PICKAXE = ITEMS.register("peridot_pickaxe", () -> new PickaxeItem(ModToolTiers.PERIDOT, new Item.Properties().attributes(PickaxeItem.createAttributes(ModToolTiers.PERIDOT, 699, -4f))));
    public static final DeferredItem<ShovelItem> PERIDOT_SHOVEL = ITEMS.register("peridot_shovel",() -> new ShovelItem(ModToolTiers.PERIDOT, new Item.Properties().attributes(ShovelItem.createAttributes(ModToolTiers.PERIDOT, 700, -4f))));
    public static final DeferredItem<AxeItem> PERIDOT_AXE = ITEMS.register("peridot_axe", () -> new AxeItem(ModToolTiers.PERIDOT, new Item.Properties().attributes(AxeItem.createAttributes(ModToolTiers.PERIDOT, 700, -4f))));
    public static final DeferredItem<HoeItem> PERIDOT_HOE = ITEMS.register("peridot_hoe", () -> new HoeItem(ModToolTiers.PERIDOT, new Item.Properties().attributes(HoeItem.createAttributes(ModToolTiers.PERIDOT, 700, -4f))));
    public static final DeferredItem<GrappleItem> PERIDOT_GRAPPLE_HOOK = ITEMS.register("peridot_grapple_hook", () -> new GrappleItem(new Item.Properties()));

    public static final DeferredItem<Item> ONYX = ITEMS.register("onyx", () -> new Item(new Item.Properties()));
    public static final DeferredItem<SwordItem> ONYX_SWORD = ITEMS.register("onyx_sword", () -> new SwordItem(ModToolTiers.ONYX, new Item.Properties(). attributes(SwordItem.createAttributes(ModToolTiers.ONYX, 700, -4f))));
    public static final DeferredItem<PickaxeItem> ONYX_PICKAXE = ITEMS.register("onyx_pickaxe", () -> new PickaxeItem(ModToolTiers.ONYX, new Item.Properties().attributes(PickaxeItem.createAttributes(ModToolTiers.ONYX, 699, -4f))));
    public static final DeferredItem<ShovelItem> ONYX_SHOVEL = ITEMS.register("onyx_shovel",() -> new ShovelItem(ModToolTiers.ONYX, new Item.Properties().attributes(ShovelItem.createAttributes(ModToolTiers.ONYX, 700, -4f))));
    public static final DeferredItem<AxeItem> ONYX_AXE = ITEMS.register("onyx_axe", () -> new AxeItem(ModToolTiers.ONYX, new Item.Properties().attributes(AxeItem.createAttributes(ModToolTiers.ONYX, 700, -4f))));
    public static final DeferredItem<HoeItem> ONYX_HOE = ITEMS.register("onyx_hoe", () -> new HoeItem(ModToolTiers.ONYX, new Item.Properties().attributes(HoeItem.createAttributes(ModToolTiers.ONYX, 700, -4f))));
    public static final DeferredItem<GrappleItem> ONYX_GRAPPLE_HOOK = ITEMS.register("onyx_grapple_hook", () -> new GrappleItem(new Item.Properties()));

    public static final DeferredItem<Item> OPAL = ITEMS.register("opal", () -> new Item(new Item.Properties()));
    public static final DeferredItem<SwordItem> OPAL_SWORD = ITEMS.register("opal_sword", () -> new SwordItem(ModToolTiers.OPAL, new Item.Properties(). attributes(SwordItem.createAttributes(ModToolTiers.OPAL, 700, -4f))));
    public static final DeferredItem<PickaxeItem> OPAL_PICKAXE = ITEMS.register("opal_pickaxe", () -> new PickaxeItem(ModToolTiers.OPAL, new Item.Properties().attributes(PickaxeItem.createAttributes(ModToolTiers.OPAL, 699, -4f))));
    public static final DeferredItem<ShovelItem> OPAL_SHOVEL = ITEMS.register("opal_shovel",() -> new ShovelItem(ModToolTiers.OPAL, new Item.Properties().attributes(ShovelItem.createAttributes(ModToolTiers.OPAL, 700, -4f))));
    public static final DeferredItem<AxeItem> OPAL_AXE = ITEMS.register("opal_axe", () -> new AxeItem(ModToolTiers.OPAL, new Item.Properties().attributes(AxeItem.createAttributes(ModToolTiers.OPAL, 700, -4f))));
    public static final DeferredItem<HoeItem> OPAL_HOE = ITEMS.register("opal_hoe", () -> new HoeItem(ModToolTiers.OPAL, new Item.Properties().attributes(HoeItem.createAttributes(ModToolTiers.OPAL, 700, -4f))));
    public static final DeferredItem<GrappleItem> OPAL_GRAPPLE_HOOK = ITEMS.register("opal_grapple_hook", () -> new GrappleItem(new Item.Properties()));

    public static final DeferredItem<Item> TURQUOISE = ITEMS.register("turquoise", () -> new Item(new Item.Properties()));
    public static final DeferredItem<SwordItem> TURQUOISE_SWORD = ITEMS.register("turquoise_sword", () -> new SwordItem(ModToolTiers.TURQUOISE, new Item.Properties(). attributes(SwordItem.createAttributes(ModToolTiers.TURQUOISE, 700, -4f))));
    public static final DeferredItem<PickaxeItem> TURQUOISE_PICKAXE = ITEMS.register("turquoise_pickaxe", () -> new PickaxeItem(ModToolTiers.TURQUOISE, new Item.Properties().attributes(PickaxeItem.createAttributes(ModToolTiers.TURQUOISE, 699, -4f))));
    public static final DeferredItem<ShovelItem> TURQUOISE_SHOVEL = ITEMS.register("turquoise_shovel",() -> new ShovelItem(ModToolTiers.TURQUOISE, new Item.Properties().attributes(ShovelItem.createAttributes(ModToolTiers.TURQUOISE, 700, -4f))));
    public static final DeferredItem<AxeItem> TURQUOISE_AXE = ITEMS.register("turquoise_axe", () -> new AxeItem(ModToolTiers.TURQUOISE, new Item.Properties().attributes(AxeItem.createAttributes(ModToolTiers.TURQUOISE, 700, -4f))));
    public static final DeferredItem<HoeItem> TURQUOISE_HOE = ITEMS.register("turquoise_hoe", () -> new HoeItem(ModToolTiers.TURQUOISE, new Item.Properties().attributes(HoeItem.createAttributes(ModToolTiers.TURQUOISE, 700, -4f))));
    public static final DeferredItem<GrappleItem> TURQUOISE_GRAPPLE_HOOK = ITEMS.register("turquoise_grapple_hook", () -> new GrappleItem(new Item.Properties()));

    public static final DeferredItem<Item> TOURMALINE = ITEMS.register("tourmaline", () -> new Item(new Item.Properties()));
    public static final DeferredItem<SwordItem> TOURMALINE_SWORD = ITEMS.register("tourmaline_sword", () -> new SwordItem(ModToolTiers.TOURMALINE, new Item.Properties(). attributes(SwordItem.createAttributes(ModToolTiers.TOURMALINE, 700, -4f))));
    public static final DeferredItem<PickaxeItem> TOURMALINE_PICKAXE = ITEMS.register("tourmaline_pickaxe", () -> new PickaxeItem(ModToolTiers.TOURMALINE, new Item.Properties().attributes(PickaxeItem.createAttributes(ModToolTiers.TOURMALINE, 699, -4f))));
    public static final DeferredItem<ShovelItem> TOURMALINE_SHOVEL = ITEMS.register("tourmaline_shovel",() -> new ShovelItem(ModToolTiers.TOURMALINE, new Item.Properties().attributes(ShovelItem.createAttributes(ModToolTiers.TOURMALINE, 700, -4f))));
    public static final DeferredItem<AxeItem> TOURMALINE_AXE = ITEMS.register("tourmaline_axe", () -> new AxeItem(ModToolTiers.TOURMALINE, new Item.Properties().attributes(AxeItem.createAttributes(ModToolTiers.TOURMALINE, 700, -4f))));
    public static final DeferredItem<HoeItem> TOURMALINE_HOE = ITEMS.register("tourmaline_hoe", () -> new HoeItem(ModToolTiers.TOURMALINE, new Item.Properties().attributes(HoeItem.createAttributes(ModToolTiers.TOURMALINE, 700, -4f))));
    public static final DeferredItem<GrappleItem> TOURMALINE_GRAPPLE_HOOK = ITEMS.register("tourmaline_grapple_hook", () -> new GrappleItem(new Item.Properties()));



    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }

}
