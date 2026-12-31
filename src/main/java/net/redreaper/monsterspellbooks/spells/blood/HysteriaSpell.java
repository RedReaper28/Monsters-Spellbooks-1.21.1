package net.redreaper.monsterspellbooks.spells.blood;

import io.redspace.ironsspellbooks.config.spell_config.DefaultConfig;
import io.redspace.ironsspellbooks.data.MagicData;
import io.redspace.ironsspellbooks.registries.SchoolRegistry;
import io.redspace.ironsspellbooks.spells.*;
import io.redspace.ironsspellbooks.util.Utils;
import io.redspace.ironsspellbooks.spells.AbstractSpell;
import io.redspace.skillcasting.cast.CastSource;
import io.redspace.skillcasting.cast.CastType;
import io.redspace.ironsspellbooks.registries.MobEffectRegistry;
import net.acetheeldritchking.aces_spell_utils.utils.RoarHandler;
import net.acetheeldritchking.aces_spell_utils.vfx.ribbon.Easing;
import net.acetheeldritchking.aces_spell_utils.vfx.roar.RoarConfig;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.redreaper.monsterspellbooks.MonstersSpellbooks;
import net.redreaper.monsterspellbooks.effect.BloodLustMobEffect;
import net.redreaper.monsterspellbooks.init.ModMobEffects;
import net.redreaper.monsterspellbooks.init.ModSounds;

import java.util.List;
import java.util.Optional;

public class HysteriaSpell extends AbstractSpell {
    private final ResourceLocation spellId = ResourceLocation.fromNamespaceAndPath(MonstersSpellbooks.MOD_ID, "hysteria");

    @Override
    public List<MutableComponent> getUniqueInfo(int spellLevel, LivingEntity caster) {
        return List.of(
                Component.translatable("ui.irons_spellbooks.effect_length", Utils.timeFromTicks(getDurationTicks(spellLevel, caster), 1)),
                Component.translatable("attribute.modifier.plus.1", Utils.stringTruncation(getPercentAttackDamage(spellLevel, caster), 0), Component.translatable("attribute.name.generic.attack_damage")),
                Component.translatable("attribute.modifier.plus.1", Utils.stringTruncation(getPercentSpellPower(spellLevel, caster), 0), Component.translatable("attribute.name.generic.attack_speed")),
                Component.translatable("attribute.modifier.plus.1", Utils.stringTruncation(getPercentSpeed(spellLevel, caster), 0), Component.translatable("attribute.name.generic.movement_speed"))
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

    public CastType getCastType() {
        return CastType.INSTANT;
    }

    public DefaultConfig getDefaultConfig() {
        return defaultConfig;
    }

    public ResourceLocation getSpellResource() {
        return spellId;
    }

    @Override public Optional<SoundEvent> getCastFinishSound() {return Optional.of(ModSounds.SPELL_GROWL.get());}

    public void onCast(Level level, int spellLevel, LivingEntity entity, CastSource castSource, MagicData playerMagicData) {
        entity.addEffect(new MobEffectInstance(ModMobEffects.BLOODLUST, getDurationTicks(spellLevel, entity), spellLevel - 1, false, false, true));
        entity.addEffect(new MobEffectInstance(ModMobEffects.CURSE, getDurationTicks(spellLevel, entity), spellLevel - 1, false, false, true));
        entity.addEffect(new MobEffectInstance(MobEffectRegistry.HEARTSTOP, getDurationTicks(spellLevel, entity), spellLevel - 1, false, false, true));

        if (!level.isClientSide()) {
            RoarHandler.trigger(entity, RoarConfig.zoom(1.0F, 0.5F, 30, Easing.EASE_OUT_QUAD));
        }
        super.onCast(level, spellLevel, entity, castSource, playerMagicData);
    }

    private float getPercentAttackDamage(int spellLevel, LivingEntity entity) {return spellLevel * BloodLustMobEffect.ATTACK_DAMAGE_PER_LEVEL * 100;}

    private float getPercentSpellPower(int spellLevel, LivingEntity entity) {return spellLevel * BloodLustMobEffect.ATTACK_SPEED_PER_LEVEL * 100;}

    private float getPercentSpeed(int spellLevel, LivingEntity entity) {return spellLevel * BloodLustMobEffect.SPEED_PER_LEVEL * 100;}

    private int getDurationTicks(int spellLevel, LivingEntity entity){
        return (int) (10 * 20 * getEntityPowerMultiplier(entity));
    }

    public AnimationHolder getCastStartAnimation() {
        return SpellAnimations.SELF_CAST_ANIMATION;
    }

    public boolean allowLooting() {
        return false;
    }
}
