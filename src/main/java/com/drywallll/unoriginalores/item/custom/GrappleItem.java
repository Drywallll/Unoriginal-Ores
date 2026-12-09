//GRAPPLE HOOKS!!!!!!!!!!! Implement everything else in the game first, then we can start talking grappling hooks.
//THESE WILL BE THE ONLY NON-BASIC THING IN THIS MOD
package com.drywallll.unoriginalores.item.custom;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

public class GrappleItem extends Item {
    public GrappleItem(Properties properties) {
        super(properties);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        if (Screen.hasShiftDown()) {
            tooltipComponents.add(Component.translatable("tooltip.grapple.tooltip.shift")); //Want to make it so that this tooltip shows the stats of the grappling hook (launch speed, retract speed, pull speed, range, ,
        } else {
            tooltipComponents.add(Component.translatable("tooltip.grapple.tooltip"));
        }


        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }
}
