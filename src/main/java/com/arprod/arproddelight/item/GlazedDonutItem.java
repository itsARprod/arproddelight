
package com.arprod.arproddelight.item;

import net.minecraft.world.food.FoodProperties;
import vectorwing.farmersdelight.common.item.ConsumableItem;

public class GlazedDonutItem extends ConsumableItem {
	public GlazedDonutItem() {
		super(new Properties().food((new FoodProperties.Builder()).nutrition(8).saturationMod(0.8f).build()));
	}
}
