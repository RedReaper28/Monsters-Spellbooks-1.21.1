package net.redreaper.monsterspellbooks.effect;

import io.redspace.ironsspellbooks.capabilities.magic.MagicManager;
import io.redspace.ironsspellbooks.effect.ISyncedMobEffect;
import io.redspace.ironsspellbooks.effect.MagicMobEffect;
import io.redspace.ironsspellbooks.effect.OakskinData;
import io.redspace.ironsspellbooks.registries.MobEffectRegistry;
import io.redspace.ironsspellbooks.registries.SpellRegistry;
import io.redspace.ironsspellbooks.util.ParticleHelper;
import io.redspace.skillcasting.cast.CasterRef;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.redreaper.monsterspellbooks.init.ModSpellRegistry;

import javax.annotation.Nullable;

@EventBusSubscriber
public class EnchantersProtectionMobEffect extends MagicMobEffect implements ISyncedMobEffect {
    public static final float PERCENT_PER_AMPLIFIER = .025f;
    public static final float REDUCTION_PER_LEVEL = .025f;

    public EnchantersProtectionMobEffect(MobEffectCategory mobEffectCategory, int color) {
        super(mobEffectCategory, color);
    }

    @SubscribeEvent
    public static void reduceDamage(LivingIncomingDamageEvent event) {
        var entity = event.getEntity();
        var effect = entity.getEffect(MobEffectRegistry.OAKSKIN);
        if (effect != null) {
            float before = event.getAmount();
            float multiplier = 1 - getReductionAmount(effect.getAmplifier(), entity);
            event.setAmount(before * multiplier);
            MagicManager.spawnParticles(entity.level(), new BlockParticleOption(ParticleTypes.BLOCK, Blocks.OAK_LOG.defaultBlockState()), entity.getRandomX(entity.getBbWidth() * 0.45), entity.getRandomY(), entity.getRandomZ(entity.getBbWidth() * 0.45), 5, 0, 0, 0, 0.25, false);
            MagicManager.spawnParticles(entity.level(), ParticleHelper.FIREFLY, entity.getRandomX(entity.getBbWidth() * 0.45), entity.getRandomY() + 0.25, entity.getRandomZ(entity.getBbWidth() * 0.45), 1, 0, 0, 0, 0.25, false);
        }
    }

    public static float getReductionAmount(int amplifier, @Nullable LivingEntity livingEntity) {
        float multiplier = 1;
        multiplier = ModSpellRegistry.ENCHANTERS_PROTECTION.get().getSpellPowerMultiplier(CasterRef.entity(livingEntity));
        return Math.min(0.75f, (REDUCTION_PER_LEVEL * amplifier) * multiplier);
    }

    public static float getPercentForAmplifier(int amplifier, @Nullable LivingEntity livingEntity) {
        return (1 + amplifier) * PERCENT_PER_AMPLIFIER;
    }
}
