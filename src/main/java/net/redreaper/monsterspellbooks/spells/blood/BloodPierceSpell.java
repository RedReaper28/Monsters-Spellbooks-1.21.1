package net.redreaper.monsterspellbooks.spells.blood;

import io.redspace.ironsspellbooks.capabilities.magic.MagicManager;
import io.redspace.ironsspellbooks.config.spell_config.DefaultConfig;
import io.redspace.ironsspellbooks.damage.DamageSources;
import io.redspace.ironsspellbooks.registries.MobEffectRegistry;
import io.redspace.ironsspellbooks.registries.SchoolRegistry;
import io.redspace.ironsspellbooks.registries.SoundRegistry;
import io.redspace.ironsspellbooks.spells.AbstractSpell;
import io.redspace.ironsspellbooks.spells.SpellDamageSource;
import io.redspace.ironsspellbooks.spells.SpellRarity;
import io.redspace.ironsspellbooks.util.ParticleHelper;
import io.redspace.ironsspellbooks.util.Utils;
import io.redspace.skillcasting.animation.AnimationHolder;
import io.redspace.skillcasting.cast.CastContext;
import io.redspace.skillcasting.cast.CastType;
import io.redspace.skillcasting.cast.PositionAnchor;
import io.redspace.skillcasting.registry.SkillcastingComponentTypes;
import io.redspace.skillcasting.skill.PlayableSound;
import io.redspace.skillcasting.util.RaycastBuilder;
import net.acetheeldritchking.aces_spell_utils.spells.ASSpellAnimations;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.redreaper.monsterspellbooks.entity.spells.blood_pierce_bullet.BloodPierceVisualEntity;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class BloodPierceSpell extends AbstractSpell {
    public List<MutableComponent> getUniqueInfo(CastContext castContext) {
        int amplifier = castContext.getOrDefault(SkillcastingComponentTypes.EFFECT_AMPLIFIER, 0);
        return List.of(
                Component.translatable("ui.irons_spellbooks.damage", Utils.stringTruncation(castContext.getOrDefault(SkillcastingComponentTypes.DAMAGE, 0f), 2)),
                Component.translatable("ui.irons_spellbooks.rend", Utils.stringTruncation((amplifier + 1) * 5, 1)),
                Component.translatable("ui.irons_spellbooks.effect_length", Utils.timeFromTicks(castContext.getOrDefault(SkillcastingComponentTypes.EFFECT_DURATION_TICKS, 0), 2)),
                Component.translatable("ui.irons_spellbooks.distance", Utils.stringTruncation(castContext.getOrDefault(SkillcastingComponentTypes.CAST_RANGE, 0f), 1))
        );
    }

    private final DefaultConfig defaultConfig = new DefaultConfig()
            .setMinRarity(SpellRarity.LEGENDARY)
            .setSchoolResource(SchoolRegistry.BLOOD_RESOURCE)
            .setMaxLevel(6)
            .setCooldownSeconds(50)
            .build();

    public BloodPierceSpell() {
        this.manaCostPerLevel = 15;
        this.baseSpellPower = 10;
        this.spellPowerPerLevel =2;
        this.castTime = 30;
        this.baseManaCost = 50;
    }

    @Override
    public CastType getCastType() {
        return CastType.LONG;
    }

    @Override
    public DefaultConfig getDefaultConfig() {
        return defaultConfig;
    }

    @Override
    public Optional<PlayableSound> provideCastStartSound(CastContext castContext) {
        return PlayableSound.standard(SoundRegistry.SUNBEAM_WINDUP).toOpt();
    }

    @Override
    public Optional<PlayableSound> provideOnCastSound(CastContext castContext) {
        return PlayableSound.standard(SoundRegistry.ELDRITCH_BLAST).toOpt();
    }

    @Override
    public AnimationHolder provideCastStartAnimation(CastContext castContext) {
        return ASSpellAnimations.ANIMATION_CHARGE_GUN;
    }

    @Override
    public AnimationHolder provideCastFinishAnimation(CastContext castContext) {
        return ASSpellAnimations.ANIMATION_CHARGE_GUN_RELEASE;
    }

    @Override
    public void buildContextComponents(CastContext castContext) {
        super.buildContextComponents(castContext);
        castContext.set(SkillcastingComponentTypes.DAMAGE, 3 + getSpellPower(castContext) * 1.5f);
        castContext.set(SkillcastingComponentTypes.CAST_RANGE, 15 + (getSpellPower(castContext) * .5f));
        castContext.set(SkillcastingComponentTypes.EFFECT_DURATION_TICKS, (int) (getSpellPower(castContext) * 20));
        castContext.set(SkillcastingComponentTypes.EFFECT_AMPLIFIER, 1 + castContext.getSkillLevel());
    }

    @Override
    public void onCast(ServerLevel level, CastContext castContext) {
        int ricochetCount = castContext.getOrDefault(SkillcastingComponentTypes.PROJECTILE_RICOCHET, 5);
        int piercingCount = castContext.getOrDefault(SkillcastingComponentTypes.PROJECTILE_PIERCE, 0);
        int duration = castContext.getOrDefault(SkillcastingComponentTypes.EFFECT_DURATION_TICKS, 0);
        int amplifier = castContext.getOrDefault(SkillcastingComponentTypes.EFFECT_AMPLIFIER, 0);

        List<HitResult> hitResults = RaycastBuilder.fromCast(castContext, PositionAnchor.CASTING_POSITION)
                .checkForBlocks(true)
                .bbInflation(.15f)
                .performRaycastWithPiercingAndRicochet(piercingCount, ricochetCount, true);
        List<Vec3> rayInflectionPoints = new ArrayList<>(List.of(castContext.position(PositionAnchor.BOTTOM_CENTER).lerp(castContext.position(PositionAnchor.CASTING_POSITION), 0.8f)));
        hitResults.stream().map(HitResult::getLocation).forEach(rayInflectionPoints::add);

        var hitResult = RaycastBuilder.fromCast(castContext, PositionAnchor.CASTING_POSITION)
                .checkForBlocks(true)
                .bbInflation(0.15f)
                .build();
        Vec3 spawn = castContext.position(PositionAnchor.CASTING_POSITION).subtract(castContext.direction().scale(.5));
        float yRot = castContext.getYRot() * Mth.RAD_TO_DEG;
        float xRot = castContext.getXRot() * Mth.RAD_TO_DEG;
        level.addFreshEntity(new BloodPierceVisualEntity(level, spawn.subtract(0, 0.65, 0), hitResult.getLocation(), -yRot, -xRot));

        for (var hit : hitResults) {
            if (!(hit instanceof EntityHitResult entityhit)) {
                continue;
            }
            Entity target = entityhit.getEntity();
            DamageSources.applyDamage(target, castContext.getOrDefault(SkillcastingComponentTypes.DAMAGE, 0f),
                    getDamageSource(castContext, false).setFreezeTicks(target.getTicksRequiredToFreeze() + castContext.getOrDefault(SkillcastingComponentTypes.FREEZE_TICKS, 0)));
            MagicManager.spawnParticles(level, ParticleHelper.BLOOD_GROUND, hitResult.getLocation().x, target.getY(), hitResult.getLocation().z, 4, 0, 0, 0, .3, true);
            if (target instanceof LivingEntity livingEntity) {
                livingEntity.addEffect(new MobEffectInstance(MobEffectRegistry.REND, duration, amplifier));
            }
        }
        if (!hitResults.isEmpty()) {
            var lastHitResult = hitResults.get(hitResults.size() - 1);
            MagicManager.spawnParticles(level, ParticleHelper.BLOOD_GROUND, lastHitResult.getLocation().x, lastHitResult.getLocation().y, lastHitResult.getLocation().z, 50, 0, 0, 0, .3, false);
        }
    }

    @Override
    public SpellDamageSource getDamageSource(Level level, @Nullable Entity projectile, @Nullable Entity attacker) {
        return super.getDamageSource(level, projectile, attacker).setLifestealPercent(0.25f);
    }


}
