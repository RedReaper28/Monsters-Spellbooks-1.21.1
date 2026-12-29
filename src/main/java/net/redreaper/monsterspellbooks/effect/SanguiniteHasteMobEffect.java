package net.redreaper.monsterspellbooks.effect;

import io.redspace.ironsspellbooks.effect.MagicMobEffect;
import net.minecraft.world.effect.MobEffectCategory;

public class SanguiniteHasteMobEffect extends MagicMobEffect {
    public static final float PERCENT_PER_AMPLIFIER = .15f;
    public SanguiniteHasteMobEffect(MobEffectCategory pCategory, int pColor) {
        super(pCategory, pColor);
    }

}
