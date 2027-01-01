package net.redreaper.monsterspellbooks.effect;

import io.redspace.ironsspellbooks.effect.MagicMobEffect;
import net.minecraft.world.effect.MobEffectCategory;

public class BloodLustMobEffect extends MagicMobEffect {
    public static final float PERCENTAGE_PER_LEVEL = .15f;
    public static final float ATTACK_DAMAGE_PER_LEVEL = .15f;
    public static final float ATTACK_SPEED_PER_LEVEL = .1f;
    public static final float SPEED_PER_LEVEL = .1f;

    public BloodLustMobEffect(MobEffectCategory mobEffectCategory, int color) {
        super(mobEffectCategory, color);
    }
}