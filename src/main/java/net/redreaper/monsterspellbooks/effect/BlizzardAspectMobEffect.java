package net.redreaper.monsterspellbooks.effect;

import io.redspace.ironsspellbooks.effect.MagicMobEffect;
import io.redspace.skillcasting.cast.CasterRef;
import io.redspace.ironsspellbooks.registries.SpellRegistry;
import io.redspace.ironsspellbooks.util.Utils;
import io.redspace.skillcasting.relation.Allyship;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.redreaper.monsterspellbooks.entity.spells.blizzard_aspect.PowderSnowSplash;

import javax.annotation.Nullable;

public class BlizzardAspectMobEffect extends MagicMobEffect {
    public BlizzardAspectMobEffect(MobEffectCategory pCategory, int pColor) {
        super(pCategory, pColor);
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int pDuration, int pAmplifier) {
        return pDuration % 75 == 0;
    }

    @Override
    public boolean applyEffectTick(LivingEntity entity, int pAmplifier) {
        var radiusSqr = 400; //20
        entity.level().getEntitiesOfClass(LivingEntity.class, entity.getBoundingBox().inflate(20, 12, 20),
                        livingEntity -> livingEntity != entity &&
                                horizontalDistanceSqr(livingEntity, entity) < radiusSqr &&
                                livingEntity.isPickable() &&
                                !livingEntity.isSpectator() &&
                                Allyship.canTarget(entity, livingEntity) &&
                                Utils.hasLineOfSight(entity.level(), entity, livingEntity, false)
                )
                .forEach(targetEntity -> {
                    PowderSnowSplash snowCloud = new PowderSnowSplash(entity.level());
                    snowCloud.setOwner(entity);
                    snowCloud.setDamage(getDamageFromAmplifier(pAmplifier, entity));
                    snowCloud.setPos(targetEntity.position());
                    entity.level().addFreshEntity(snowCloud);
                });
        return true;
    }


    private float horizontalDistanceSqr(LivingEntity livingEntity, LivingEntity entity2) {
        var dx = livingEntity.getX() - entity2.getX();
        var dz = livingEntity.getZ() - entity2.getZ();
        return (float) (dx * dx + dz * dz);
    }

    public static float getDamageFromAmplifier(int effectAmplifier, @Nullable LivingEntity caster) {
        var power = caster == null ? 1 : SpellRegistry.THUNDERSTORM_SPELL.get().getSpellPowerMultiplier(CasterRef.entity(caster));
        return (((effectAmplifier)));
    }
}
