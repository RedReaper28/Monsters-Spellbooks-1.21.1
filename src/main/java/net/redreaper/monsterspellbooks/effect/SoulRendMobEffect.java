package net.redreaper.monsterspellbooks.effect;

import io.redspace.ironsspellbooks.data.MagicData;
import io.redspace.ironsspellbooks.data.ManaChangeSource;
import io.redspace.ironsspellbooks.effect.MagicMobEffect;
import io.redspace.ironsspellbooks.network.SyncManaPacket;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.Nullable;

public class SoulRendMobEffect extends MagicMobEffect {
    public static final float MANA_SLOWNESS_PER_LEVEL = -100;

    public SoulRendMobEffect(MobEffectCategory mobEffectCategory, int color) {
        super(mobEffectCategory, color);
    }

    @Override
    public void applyInstantenousEffect(@Nullable Entity pSource, @Nullable Entity pIndirectSource, LivingEntity livingEntity, int pAmplifier, double pHealth) {
        int manaAdd = (int) (pAmplifier * -0.5f);
        MagicData pmg = MagicData.get(livingEntity);
        if (pmg.getMana() > 100) {
            pmg.addMana(-manaAdd, ManaChangeSource.DEBUFF);
            SyncManaPacket.syncFor(livingEntity);
        }
    }

    @Override public boolean shouldApplyEffectTickThisTick(int pDuration, int pAmplifier) {
        return true;
    }

    @Override
    public boolean applyEffectTick(LivingEntity livingEntity, int pAmplifier) {
        applyInstantenousEffect(null, null, livingEntity, pAmplifier, livingEntity.getHealth());
        return true;
    }
}
