package net.redreaper.monsterspellbooks.spells.blood;

import io.redspace.ironsspellbooks.config.spell_config.DefaultConfig;
import io.redspace.ironsspellbooks.registries.SchoolRegistry;
import io.redspace.ironsspellbooks.spells.*;
import io.redspace.ironsspellbooks.util.Utils;
import io.redspace.ironsspellbooks.spells.AbstractSpell;
import io.redspace.skillcasting.animation.AnimationHolder;
import io.redspace.skillcasting.cast.CastContext;
import io.redspace.skillcasting.cast.CastType;
import io.redspace.ironsspellbooks.registries.MobEffectRegistry;
import io.redspace.skillcasting.registry.SkillcastingComponentTypes;
import io.redspace.skillcasting.skill.PlayableSound;
import net.acetheeldritchking.aces_spell_utils.spells.ASSpellAnimations;
import net.acetheeldritchking.aces_spell_utils.utils.RoarHandler;
import net.acetheeldritchking.aces_spell_utils.vfx.ribbon.Easing;
import net.acetheeldritchking.aces_spell_utils.vfx.roar.RoarConfig;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.redreaper.monsterspellbooks.effect.BloodLustMobEffect;
import net.redreaper.monsterspellbooks.init.ModMobEffects;
import net.redreaper.monsterspellbooks.init.ModSounds;

import java.util.List;
import java.util.Optional;

public class HysteriaSpell extends AbstractSpell {

    @Override
    public List<MutableComponent> getUniqueInfo(CastContext castContext) {
        int skillLevel = castContext.getSkillLevel();
        return List.of(
                Component.translatable("ui.irons_spellbooks.effect_length", Utils.timeFromTicks(castContext.getOrDefault(SkillcastingComponentTypes.EFFECT_DURATION_TICKS, 0), 2)),
                Component.translatable("attribute.modifier.plus.1",
                        Utils.stringTruncation(skillLevel * BloodLustMobEffect.PERCENTAGE_PER_LEVEL * 100, 0),
                        Component.translatable("attribute.name.generic.attack_damage")),
                Component.translatable("attribute.modifier.plus.1",
                        Utils.stringTruncation(skillLevel * BloodLustMobEffect.PERCENTAGE_PER_LEVEL * 100, 0),
                        Component.translatable("attribute.name.generic.attack_speed")),
                Component.translatable("attribute.modifier.plus.1",
                        Utils.stringTruncation(skillLevel * BloodLustMobEffect.PERCENTAGE_PER_LEVEL * 100, 0),
                        Component.translatable("attribute.name.generic.movement_speed"))
        );
    }

    private final DefaultConfig defaultConfig = new DefaultConfig()
            .setMinRarity(SpellRarity.RARE)
            .setSchoolResource(SchoolRegistry.BLOOD_RESOURCE)
            .setMaxLevel(3)
            .setCooldownSeconds(60)
            .build();

    public HysteriaSpell() {
        this.manaCostPerLevel = 25;
        this.baseSpellPower = 15;
        this.spellPowerPerLevel = 5;
        this.castTime = 0;
        this.baseManaCost = 150;
    }

    @Override public CastType getCastType() {
        return CastType.INSTANT;
    }

    @Override public DefaultConfig getDefaultConfig() {
        return defaultConfig;
    }

    @Override
    public Optional<PlayableSound> provideOnCastSound(CastContext castContext) {
        return PlayableSound.standard(ModSounds.SPELL_GROWL.get()).toOpt();
    }

    @Override
    public void buildContextComponents(CastContext castContext) {
        super.buildContextComponents(castContext);
        castContext.set(SkillcastingComponentTypes.EFFECT_DURATION_TICKS, (int) getSpellPower(castContext));
        castContext.set(SkillcastingComponentTypes.EFFECT_AMPLIFIER, castContext.getSkillLevel() - 1);
    }

    @Override
    public void onCast(ServerLevel level, CastContext castContext) {
        if (castContext.entityOwner() instanceof LivingEntity entity) {
            int duration = castContext.getOrDefault(SkillcastingComponentTypes.EFFECT_DURATION_TICKS, 0);
            int amplifier = castContext.getOrDefault(SkillcastingComponentTypes.EFFECT_AMPLIFIER, 0);
            entity.addEffect(new MobEffectInstance(ModMobEffects.BLOODLUST, duration, amplifier, false, false, true));
            entity.addEffect(new MobEffectInstance(ModMobEffects.CURSE, duration, amplifier, false, false, true));
            entity.addEffect(new MobEffectInstance(MobEffectRegistry.HEARTSTOP, duration, amplifier, false, false, true));

            if (!level.isClientSide()) {
                RoarHandler.trigger(entity, RoarConfig.zoom(1.0F, 0.5F, 30, Easing.EASE_OUT_QUAD));
            }
        }
    }

    public AnimationHolder getCastStartAnimation() {
        return ASSpellAnimations.ANIMATION_WRATH_ROAR;
    }

    public boolean allowLooting() {
        return false;
    }
}
