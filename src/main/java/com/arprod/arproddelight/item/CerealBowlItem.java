//
//package com.arprod.arproddelight.item;
//
//import com.arprod.arproddelight.registry.ArproddelightModMobEffects;
//import net.minecraft.sounds.SoundEvent;
//import net.minecraft.sounds.SoundEvents;
//import net.minecraft.world.effect.MobEffectInstance;
//import net.minecraft.world.food.FoodProperties;
//import net.minecraft.world.item.ItemStack;
//import net.minecraft.world.item.Items;
//import net.minecraft.world.item.UseAnim;
//import vectorwing.farmersdelight.common.item.DrinkableItem;
//import vectorwing.farmersdelight.common.registry.ModEffects;
//
//public class CerealBowlItem extends DrinkableItem {
//	public CerealBowlItem() {
//		super(new Properties().craftRemainder(Items.BOWL).food((new FoodProperties.Builder()).effect(() -> new MobEffectInstance(ArproddelightModMobEffects.EARLY_BIRD.get(), 1, 0), 1).nutrition(6).saturationMod(0.3F).build()));
//	}
//
//	public UseAnim getUseAnimation(ItemStack stack) {
//		return UseAnim.DRINK;
//	}
//
//	public SoundEvent getDrinkingSound() {
//		return SoundEvents.GENERIC_DRINK;
//	}
//}
