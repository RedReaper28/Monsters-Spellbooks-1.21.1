package net.redreaper.monsterspellbooks.entity.spells.visceral_grapple;

import io.redspace.ironsspellbooks.api.magic.MagicData;
import io.redspace.ironsspellbooks.api.util.Utils;
import io.redspace.ironsspellbooks.capabilities.magic.MagicManager;
import io.redspace.ironsspellbooks.damage.DamageSources;
import io.redspace.ironsspellbooks.entity.mobs.AntiMagicSusceptible;
import io.redspace.ironsspellbooks.entity.spells.ender_chain.EnderChain;
import io.redspace.ironsspellbooks.registries.SoundRegistry;
import io.redspace.ironsspellbooks.util.ParticleHelper;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.entity.IEntityWithComplexSpawn;
import net.redreaper.monsterspellbooks.init.ModEntities;
import net.redreaper.monsterspellbooks.init.ModMobEffects;
import org.jetbrains.annotations.NotNull;

public class VisceralGrappleChainEntity extends EnderChain implements AntiMagicSusceptible, IEntityWithComplexSpawn {
    public static final int VISUAL_WARMUP_TIME = 3;

    private float maxLength = 12;
    private float pullStrength = 0.35f;

    public VisceralGrappleChainEntity(EntityType<?> type, Level level) {
        super(type, level);
    }

    public VisceralGrappleChainEntity(Level level, Entity owner, Entity victim) {
        this(ModEntities.VISCERAL_GRAPPLE_CHAIN.get(), level);
        setOwner(owner);
        setVictim(victim);
        setPos(owner.position());
    }

    public float getMaxLength() {
        return maxLength;
    }

    public void setMaxLength(float maxLength) {
        this.maxLength = maxLength;
    }

    public void setPullStrength(float pullStrength) {
        this.pullStrength = pullStrength;
    }

    public float getPullStrength() {
        return pullStrength;
    }

    @Override
    public void tick() {
        Entity victim = getVictim();

        if(getOwner() == null || getOwner().isRemoved()){
            trueBreakChain();
            return;
        }
        if(getVictim() instanceof VisceralGrappleHookEntity entity && entity.getChain() == null){
            entity.setChain(this);
        }
        //logic for restraint strength and pull strength
        if(getVictim() instanceof VisceralGrappleHookEntity hook && !hook.isInGround()){
            //hook is traveling through air
            setRestraintStrength(0);
            setPullStrength(0);
        } else if (getVictim() instanceof VisceralGrappleHookEntity hook && hook.isInGround()) {
            //lodged in block
            trueBreakChain();
        }else if (!(getVictim() instanceof VisceralGrappleHookEntity) && getVictim() != null){
            //stuck to entity
            setRestraintStrength(0.05f);
            setPullStrength(0);


            if(getOwner().distanceTo(getVictim()) < 3){
                setRestraintStrength(0.01f);
            } else if(getOwner().distanceTo(getVictim()) > 10){
                if (getVictim() instanceof  LivingEntity livingEntity) {
                    livingEntity.addEffect(new MobEffectInstance(ModMobEffects.BLEEDING, 200, 1), this);
                }
            }
        }

        super.tick();
        if(getVictim() != null && !(getVictim() instanceof VisceralGrappleHookEntity) && getVictim().distanceToSqr(this) >= 12 * 12){
            applyRestraint(getVictim());
        }

        if(getOwner() instanceof ServerPlayer serverPlayer && serverPlayer.isCrouching()){
            trueBreakChain();
        }

        setPos(getOwner().position().add(0,getOwner().getBbHeight()*0.5,0));

        if (invulnerableTime > 0) {
            invulnerableTime--;
        }
        if (warmup < VISUAL_WARMUP_TIME) {
            warmup++;
        }
        if (!level().isClientSide) {
            if (victim == null || victim.isRemoved() || victim.distanceToSqr(this) > maxLength * maxLength || getHealth() <= 0) {
                trueBreakChain();
                return;
            }
            applyPull(victim);
        } else {
            chainParticlesAround(this.position(), 3);
            }

        repositionParts();
    }

    private void chainParticlesAround(Vec3 pos, int count) {
        for (int i = 0; i < count; i++) {
            Vec3 random = Utils.getRandomVec3(0.05);
            level().addParticle(ParticleHelper.BLOOD, pos.x + random.x, pos.y + random.y, pos.z + random.z, random.x, random.y, random.z);
        }
    }

    public Vec3 getChainAnchor(Entity owner, float partialTick){
        return owner.getPosition(partialTick).add(0,owner.getBbHeight()*0.3,0);
    }

    private void repositionParts() {
        Entity victim = getVictim();
        Entity owner = getOwner();
        Vec3 start = owner != null ? owner.position().add(0,owner.getBbHeight() * 0.5, 0) : position();
        Vec3 end = victim != null ? victim.position().add(0, victim.getBbHeight() * 0.5, 0) : start.add(0, 1, 0);
        int totalLinks = getParts().length + 1;

        for (int i = 0; i < getParts().length; i++) {
            float t = (float) (i + 1) / totalLinks;
            Vec3 pos = start.lerp(end, t);
            getParts()[i].xo = getParts()[i].getX();
            getParts()[i].yo = getParts()[i].getY();
            getParts()[i].zo = getParts()[i].getZ();
            getParts()[i].xOld = getParts()[i].getX();
            getParts()[i].yOld = getParts()[i].getY();
            getParts()[i].zOld = getParts()[i].getZ();
            getParts()[i].setPos(pos);
        }
    }

    @Override
    public boolean hurt(@NotNull DamageSource source, float amount) {
        if (invulnerableTime > 0) {
            return false;
        }
        if (level().isClientSide || isInvulnerableTo(source)) {
            return false;
        }
        if (DamageSources.isFriendlyFireBetween(source.getEntity(), getOwner())) {
            return false;
        }
        setHealth(getHealth() - amount);
        if (getHealth() <= 0) {
            trueBreakChain();
        } else {
            this.playSound(SoundRegistry.BLOOD_NEEDLE_IMPACT.get());
        }
        return true;
    }

    public void breakChain() {
        //can't use this method since the superclass is going to call it if we exceed a certain distance
    }

    public void trueBreakChain(){
        if (!level().isClientSide) {
            playSound(SoundEvents.CHAIN_BREAK);
            if (getParts().length > 0) {
                int count = 15;
                Vec3 pos = position();
                Vec3 end = getParts()[getParts().length - 1].position();
                for (int i = 0; i < count; i++) {
                    Vec3 vec3 = pos.lerp(end, i / (float) count);
                    MagicManager.spawnParticles(level(), ParticleHelper.BLOOD, vec3.x, vec3.y, vec3.z, 1, 0.05, 0.05, 0.05, 0.1, false);
                }
            }
            if(getVictim() instanceof VisceralGrappleHookEntity entity){
                entity.discard();
            }
            this.discard();
        }
    }

    private void applyRestraint(Entity victim) {
        Vec3 displacement = victim.position().subtract(position());
        if (displacement.lengthSqr() < 1.0E-8) {
            return;
        }
        Vec3 deltaV = displacement.scale(-0.05); //restraint strength
        deltaV.multiply(deltaV);
        victim.setDeltaMovement(victim.getDeltaMovement().add(deltaV));
        victim.hurtMarked = true;
        if (victim.getDeltaMovement().y >= 0) {
            victim.resetFallDistance();
        }
    }

    private void applyPull(Entity victim) {
        Entity owner = getOwner();
        if(pullStrength > 0) {
            Vec3 displacement = owner.position().subtract(victim.position());
            if (displacement.lengthSqr() < 1.0E-8) {
                return;
            }
            Vec3 deltaV = displacement.scale(-pullStrength);
            deltaV.multiply(deltaV);
            owner.setDeltaMovement(owner.getDeltaMovement().add(deltaV));
            owner.hurtMarked = true;
            if (owner.getDeltaMovement().y >= 0) {
                owner.resetFallDistance();
            }
        }
    }

    @Override
    public void onAntiMagic(MagicData playerMagicData) {
        trueBreakChain();
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putFloat("Max Length", maxLength);
        tag.putFloat("PullStrength", pullStrength);
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.maxLength = tag.getFloat("Max Length");
        this.pullStrength = tag.getFloat("PullStrength");
    }
}
