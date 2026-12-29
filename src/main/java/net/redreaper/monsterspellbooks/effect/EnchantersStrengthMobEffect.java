package net.redreaper.monsterspellbooks.effect;

import io.redspace.ironsspellbooks.effect.ISyncedMobEffect;
import io.redspace.ironsspellbooks.effect.MagicMobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

import javax.annotation.Nullable;

public class EnchantersStrengthMobEffect extends MagicMobEffect implements ISyncedMobEffect {
    public static final float PERCENT_PER_AMPLIFIER = .025f;

    public EnchantersStrengthMobEffect(MobEffectCategory mobEffectCategory, int color) {
        super(mobEffectCategory, color);
    }

    public static float getPercentForAmplifier(int amplifier, @Nullable LivingEntity livingEntity) {
        return (1 + amplifier) * PERCENT_PER_AMPLIFIER;
    }
}
