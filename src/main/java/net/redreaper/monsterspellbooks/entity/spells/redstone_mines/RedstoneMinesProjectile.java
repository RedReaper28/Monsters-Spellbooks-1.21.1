package net.redreaper.monsterspellbooks.entity.spells.redstone_mines;

import io.redspace.ironsspellbooks.api.util.Utils;
import io.redspace.ironsspellbooks.capabilities.magic.MagicManager;
import io.redspace.ironsspellbooks.damage.DamageSources;
import io.redspace.ironsspellbooks.entity.mobs.AntiMagicSusceptible;
import io.redspace.ironsspellbooks.entity.spells.AbstractMagicProjectile;
import net.minecraft.core.Holder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;
import net.redreaper.monsterspellbooks.init.ModEntities;
import net.redreaper.monsterspellbooks.init.ModParticleTypes;
import net.redreaper.monsterspellbooks.init.ModSounds;
import net.redreaper.monsterspellbooks.init.ModSpellRegistry;
import net.redreaper.monsterspellbooks.particle.BubbleExplosionParticlePacket;
import net.redreaper.monsterspellbooks.particle.ElectricExplosionParticlesPacket;
import net.redreaper.monsterspellbooks.particle.RedstoneZapParticleOptions;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.*;
import software.bernie.geckolib.animation.AnimationState;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.Optional;

public class RedstoneMinesProjectile extends AbstractMagicProjectile implements AntiMagicSusceptible, GeoEntity {
    private int duration;
    private final AnimatableInstanceCache cache;
    private final RawAnimation idle;

    public RedstoneMinesProjectile(EntityType<? extends Projectile> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
        this.duration = 100;
        this.cache = GeckoLibUtil.createInstanceCache(this);
        this.idle = RawAnimation.begin().thenLoop("idle");
        this.setNoGravity(true);
    }

    public RedstoneMinesProjectile(Level pLevel, LivingEntity pShooter) {
        this(ModEntities.REDSTONE_MINES.get(), pLevel);
        this.setOwner(pShooter);
    }

    @Override
    public void trailParticles() {
        Vec3 pos = this.getBoundingBox().getCenter().add(this.getDeltaMovement());
        Vec3 random = Utils.getRandomVec3((double)0.25F).add(pos);
        pos = pos.add(this.getDeltaMovement());
        this.level().addParticle(new RedstoneZapParticleOptions(random), pos.x, pos.y, pos.z, (double)0.0F, (double)0.0F, (double)0.0F);
    }

    @Override public void impactParticles(double x, double y, double z) {}

    @Override public float getSpeed() {return 0.1f;}

    @Override public Optional<Holder<SoundEvent>> getImpactSound() {
        return Optional.empty();
    }

    public int getDuration() {return this.duration;}

    protected void addAdditionalSaveData(CompoundTag pCompound) {
        pCompound.putInt("Age", this.tickCount);
        pCompound.putInt("Duration", this.duration);
        super.addAdditionalSaveData(pCompound);
    }

    protected void readAdditionalSaveData(CompoundTag pCompound) {
        this.tickCount = pCompound.getInt("Age");
        this.duration = pCompound.getInt("Duration");
        super.readAdditionalSaveData(pCompound);
    }

    public void tick() {
        if (tickCount > duration) {
            if (!this.level().isClientSide) {
                impactParticles(xOld, yOld, zOld);
                float explosionRadius = getExplosionRadius();
                var explosionRadiusSqr = explosionRadius * explosionRadius;
                var entities = level().getEntities(this, this.getBoundingBox().inflate(explosionRadius));
                Vec3 losPoint = Utils.raycastForBlock(level(), this.position(), this.position().add(0, 2, 0), ClipContext.Fluid.NONE).getLocation();
                for (Entity entity : entities) {
                    double distanceSqr = entity.distanceToSqr(this.position());
                    if (distanceSqr < explosionRadiusSqr && canHitEntity(entity) && Utils.hasLineOfSight(level(), losPoint, entity.getBoundingBox().getCenter(), true)) {
                        double p = (1 - distanceSqr / explosionRadiusSqr);
                        float damage = (float) (this.damage * p);
                        DamageSources.applyDamage(entity, damage, ModSpellRegistry.REDSTONE_MINES.get().getDamageSource(this, getOwner()));
                    }
                }
                PacketDistributor.sendToPlayersTrackingEntity(this, new ElectricExplosionParticlesPacket(this.position().subtract(getDeltaMovement().scale(0.5)), getExplosionRadius()));
                this.level().playSound(null, this.blockPosition(), SoundEvents.DRAGON_FIREBALL_EXPLODE, SoundSource.NEUTRAL, 3.5F, (float)Utils.random.nextIntBetweenInclusive(9, 11) * 0.3F);
                discard();
            }
        }
    }

    private PlayState predicate(AnimationState event) {
        event.getController().setAnimation(this.idle);
        return PlayState.CONTINUE;
    }

    public void registerControllers(AnimatableManager.ControllerRegistrar controllerRegistrar) {
        controllerRegistrar.add(new AnimationController<>(this, "controller", 0, this::predicate));
    }

    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }
}