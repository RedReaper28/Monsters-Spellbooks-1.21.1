package net.redreaper.monsterspellbooks.entity.spells.frost_breath;

import io.redspace.ironsspellbooks.api.registry.SpellRegistry;
import io.redspace.ironsspellbooks.api.util.Utils;
import io.redspace.ironsspellbooks.damage.DamageSources;
import io.redspace.ironsspellbooks.entity.spells.AbstractMagicProjectile;
import io.redspace.ironsspellbooks.util.ParticleHelper;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import net.redreaper.monsterspellbooks.init.ModEntities;
import net.redreaper.monsterspellbooks.init.ModMobEffects;
import net.redreaper.monsterspellbooks.init.ModSpellRegistry;
import org.jetbrains.annotations.NotNull;

import java.util.*;

public class FrostBreathEntity extends AbstractMagicProjectile {
    public static final int lifetime = 100;
    protected final List<UUID> victims = new ArrayList<>();

    public FrostBreathEntity(EntityType<? extends Projectile> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
        this.setNoGravity(true);
        this.setInfinitePiercing();
    }

    public FrostBreathEntity(Level pLevel, LivingEntity pShooter) {
        this(ModEntities.FROST_BREATH.get(), pLevel);
        setOwner(pShooter);
    }

    public void impactParticles(double x, double y, double z) {
    }

    @Override public float getSpeed() {
        return 0.4f;
    }

    public Optional<Holder<SoundEvent>> getImpactSound() {
        return Optional.empty();
    }

    @Override
    public void tick() {
        super.tick();
        this.createParticleSphere();
        if (tickCount > lifetime) {
            discard();
            if (!level().isClientSide) {
                impactParticles(getX(), this.getBoundingBox().getCenter().y, getZ());
            }
        }
    }

    public void trailParticles() {
        Vec3 vec3 = this.getDeltaMovement();
        double d0 = this.getX() - vec3.x;
        double d1 = this.getY() - vec3.y;
        double d2 = this.getZ() - vec3.z;
        int count = Mth.clamp((int)(vec3.lengthSqr() * (double)4.0F), 1, 4);

        for(int i = 0; i < count; ++i) {
            Vec3 random = Utils.getRandomVec3((double)0.25F);
            float f = (float)i / (float)count;
            double x = Mth.lerp(f, d0, this.getX());
            double y = Mth.lerp(f, d1, this.getY());
            double z = Mth.lerp(f, d2, this.getZ());
            this.level().addParticle(ParticleHelper.SNOW_DUST, x - random.x, y + (double)0.5F - random.y, z - random.z, random.x * (double)0.5F, random.y * (double)0.5F, random.z * (double)0.5F);
        }
    }

    @Override
    protected void onHitEntity(@NotNull EntityHitResult entityHitResult) {
        Entity entity = entityHitResult.getEntity();
        if (!victims.contains(entity.getUUID())) {
            victims.add(entity.getUUID());
            if (DamageSources.applyDamage(entity, damage, ModSpellRegistry.FROST_BREATH.get().getDamageSource(this, getOwner())) && entity instanceof LivingEntity livingEntity)
                livingEntity.addEffect(new MobEffectInstance(ModMobEffects.SPIRIT_FROSTBITE, 160, 1));
        }
        consumeEntityImpact(entityHitResult, true);
    }

    private void createParticleSphere() {
        double radius = this.getBbWidth();
        int particleCount = 15;

        for(int i = 0; i < particleCount; ++i) {
            double theta = Math.toRadians(this.level().random.nextDouble() * (double)360.0F);
            double phi = Math.toRadians(this.level().random.nextDouble() * (double)180.0F);
            double randomRadius = radius * Math.pow(this.level().random.nextDouble(), 0.3333333333333333);
            double xOffset = randomRadius * Math.sin(phi) * Math.cos(theta);
            double yOffset = randomRadius * Math.cos(phi);
            double zOffset = randomRadius * Math.sin(phi) * Math.sin(theta);
            this.level().addParticle(ParticleHelper.SNOWFLAKE, this.getX() + xOffset, this.getY() + yOffset, this.getZ() + zOffset, (double)0.0F, (double)0.0F, (double)0.0F);
        }
    }
}

