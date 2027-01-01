package net.redreaper.monsterspellbooks.spells.evocation;

import io.redspace.ironsspellbooks.config.spell_config.DefaultConfig;
import io.redspace.ironsspellbooks.effect.OakskinEffect;
import io.redspace.ironsspellbooks.registries.SchoolRegistry;
import io.redspace.ironsspellbooks.spells.*;
import io.redspace.ironsspellbooks.util.Utils;
import io.redspace.ironsspellbooks.spells.AbstractSpell;
import io.redspace.skillcasting.cast.CastContext;
import io.redspace.skillcasting.cast.CastType;
import io.redspace.skillcasting.registry.SkillcastingComponentTypes;
import io.redspace.skillcasting.skill.PlayableSound;
import io.redspace.skillcasting.util.SkillcastingUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.redreaper.monsterspellbooks.effect.EnchantersProtectionMobEffect;
import net.redreaper.monsterspellbooks.init.ModMobEffects;
import net.redreaper.monsterspellbooks.init.ModSounds;
import org.joml.Vector3f;

import java.util.List;
import java.util.Optional;

public class EnchantersProtectionSpell extends AbstractSpell {
    @Override
    public List<MutableComponent> getUniqueInfo(CastContext castContext) {
        int amplifier = castContext.getOrDefault(SkillcastingComponentTypes.EFFECT_AMPLIFIER, 0);
        return List.of(
                Component.translatable("ui.monsterspellbooks.enchanters_protection",
                        Utils.stringTruncation(EnchantersProtectionMobEffect.getPercentForAmplifier(castContext.getOrDefault(SkillcastingComponentTypes.EFFECT_AMPLIFIER, 0)) * 100, 1)),
                Component.translatable("ui.irons_spellbooks.damage_reduction",
                        Utils.stringTruncation(OakskinEffect.getReductionAmount(amplifier, castContext.entityOwner() instanceof LivingEntity living ? living : null) * 100, 0)),
                Component.translatable("ui.irons_spellbooks.effect_length", Utils.timeFromTicks(castContext.getOrDefault(SkillcastingComponentTypes.EFFECT_DURATION_TICKS, 0), 2))
                );
    }

    private final DefaultConfig defaultConfig = new DefaultConfig()
            .setMinRarity(SpellRarity.RARE)
            .setSchoolResource(SchoolRegistry.EVOCATION_RESOURCE)
            .setMaxLevel(6)
            .setCooldownSeconds(10)
            .build();

    public EnchantersProtectionSpell() {
        this.manaCostPerLevel = 5;
        this.baseSpellPower = 5;
        this.spellPowerPerLevel = 2;
        this.castTime = 45;
        this.baseManaCost = 10;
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
    public Optional<PlayableSound> provideOnCastSound(CastContext castContext) {
        return PlayableSound.standard(ModSounds.EVOCATION_BOOST.get()).toOpt();
    }

    @Override
    public void buildContextComponents(CastContext castContext) {
        super.buildContextComponents(castContext);
        castContext.set(SkillcastingComponentTypes.CAST_RANGE, 64f);
        castContext.set(SkillcastingComponentTypes.EFFECT_DURATION_TICKS, (int) getSpellPower(castContext));
        castContext.set(SkillcastingComponentTypes.EFFECT_AMPLIFIER, castContext.getSkillLevel() - 1);
    }

    @Override
    public boolean checkPreCastConditions(CastContext castContext) {
        return SkillcastingUtils.preCastTargetHelper(castContext, 0.35f);
    }

    @Override
    public void onCast(ServerLevel level, CastContext castContext) {
        int duration = castContext.getOrDefault(SkillcastingComponentTypes.EFFECT_DURATION_TICKS, 0);
        int amplifier = castContext.getOrDefault(SkillcastingComponentTypes.EFFECT_AMPLIFIER, 0);

        LivingEntity target = SkillcastingUtils.getTargetedLivingEntity(level, castContext);
        if (target == null) {
            return;
        }
        target.addEffect(new MobEffectInstance(ModMobEffects.ENCHANTERS_PROTECTION, duration, amplifier));
    }

    @Override
    public Vector3f getAccentColor() {
        return new Vector3f(.85f, 0, 0);
    }
}

