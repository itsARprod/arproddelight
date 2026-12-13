package com.arprod.arproddelight.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;

import javax.annotation.Nullable;

public class EarlyBirdMobEffect extends MobEffect {
    public EarlyBirdMobEffect() {
        super(MobEffectCategory.BENEFICIAL, 0x3df493);
    }

    @Override
    public boolean isInstantenous() {
        return true;
    }

    @Override
    public void applyInstantenousEffect(@Nullable Entity p_19462_, @Nullable Entity p_19463_, LivingEntity p_19464_, int p_19465_, double p_19466_) {
        Level level =  p_19464_.getCommandSenderWorld();
        long time = level.getDayTime() % 24000L;
        if (time >= 0 && time <= 6000){
            p_19464_.addEffect(new MobEffectInstance(MobEffects.SATURATION, 300, 0));
        }
    }

}
