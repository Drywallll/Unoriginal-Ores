package com.drywallll.unoriginalores.util;

import com.drywallll.unoriginalores.UnoriginalOres;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ModTags {
public static class Blocks {

    public static final TagKey<Block> NEEDS_AMBER_TOOL = createTag("needs_amber_tool");
    public static final TagKey<Block> NEEDS_AQUAMARINE_TOOL = createTag("needs_aquamarine_tool");
    public static final TagKey<Block> NEEDS_GARNET_TOOL = createTag("needs_garnet_tool");
    public static final TagKey<Block> NEEDS_ONYX_TOOL = createTag("needs_onyx_tool");
    public static final TagKey<Block> NEEDS_OPAL_TOOL = createTag("needs_opal_tool");
    public static final TagKey<Block> NEEDS_PEARL_TOOL = createTag("needs_pearl_tool");
    public static final TagKey<Block> NEEDS_PERIDOT_TOOL = createTag("needs_peridot_tool");
    public static final TagKey<Block> NEEDS_RUBY_TOOL = createTag("needs_ruby_tool");
    public static final TagKey<Block> NEEDS_SAPPHIRE_TOOL = createTag("needs_sapphire_tool");
    public static final TagKey<Block> NEEDS_TOPAZ_TOOL = createTag("needs_topaz_tool");
    public static final TagKey<Block> NEEDS_TOURMALINE_TOOL = createTag("needs_tourmaline_tool");
    public static final TagKey<Block> NEEDS_TURQUOISE_TOOL = createTag("needs_turquoise_tool");

    public static final TagKey<Block> INCORRECT_FOR_AMBER_TOOL = createTag("incorrect_for_amber_tool");
    public static final TagKey<Block> INCORRECT_FOR_AQUAMARINE_TOOL = createTag("incorrect_for_aquamarine_tool");
    public static final TagKey<Block> INCORRECT_FOR_GARNET_TOOL = createTag("incorrect_for_garnet_tool");
    public static final TagKey<Block> INCORRECT_FOR_ONYX_TOOL = createTag("incorrect_for_onyx_tool");
    public static final TagKey<Block> INCORRECT_FOR_OPAL_TOOL = createTag("incorrect_for_opal_tool");
    public static final TagKey<Block> INCORRECT_FOR_PEARL_TOOL = createTag("incorrect_for_pearl_tool");
    public static final TagKey<Block> INCORRECT_FOR_PERIDOT_TOOL = createTag("incorrect_for_peridot_tool");
    public static final TagKey<Block> INCORRECT_FOR_RUBY_TOOL = createTag("incorrect_for_ruby_tool");
    public static final TagKey<Block> INCORRECT_FOR_SAPPHIRE_TOOL = createTag("incorrect_for_sapphire_tool");
    public static final TagKey<Block> INCORRECT_FOR_TOPAZ_TOOL = createTag("incorrect_for_topaz_tool");
    public static final TagKey<Block> INCORRECT_FOR_TOURMALINE_TOOL = createTag("incorrect_for_tourmaline_tool");
    public static final TagKey<Block> INCORRECT_FOR_TURQUOISE_TOOL = createTag("incorrect_for_turquoise_tool");

    private static TagKey<Block> createTag(String name) {
        return BlockTags.create(ResourceLocation.fromNamespaceAndPath(UnoriginalOres.MOD_ID, name));
    }
}
    public static class Items {
        public static final TagKey<Item> TRANSFORMABLE_ITEMS = createTag("transformable_items"); //I don't even use this.

    private static TagKey<Item> createTag(String name) {
        return ItemTags.create(ResourceLocation.fromNamespaceAndPath(UnoriginalOres.MOD_ID, name));
    }

}
}
