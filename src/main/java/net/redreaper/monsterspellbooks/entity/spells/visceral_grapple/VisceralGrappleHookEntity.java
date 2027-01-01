package net.redreaper.monsterspellbooks.entity.spells.visceral_grapple;

import io.redspace.ironsspellbooks.entity.spells.AbstractMagicProjectile;
import io.redspace.ironsspellbooks.registries.SoundRegistry;
import io.redspace.skillcasting.skill.PlayableSound;
import net.minecraft.core.Holder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import net.redreaper.monsterspellbooks.init.ModEntities;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class VisceralGrappleHookEntity extends AbstractMagicProjectile {

    @Nullable
    private UUID chainUUID;
    @Nullable
    private VisceralGrappleChainEntity cachedChain;

    private boolean inGround;
    private boolean markedForDiscard = false;

    public VisceralGrappleHookEntity(Level level, LivingEntity owner){
        this(ModEntities.VISCERAL_CHAIN_HOOK.get(), level);
        this.setOwner(owner);
        this.setNoGravity(true);
    }

    public VisceralGrappleHookEntity(EntityType<? extends VisceralGrappleHookEntity> VisceralGrappleHookEntityEntityType, Level level) {
        super(VisceralGrappleHookEntityEntityType,level);
    }

    public void setChain(@Nullable VisceralGrappleChainEntity chain) {
        if (chain != null) {
            this.chainUUID = chain.getUUID();
            this.cachedChain = chain;
        }
    }

    @Nullable
    public VisceralGrappleChainEntity getChain() {
        if (this.cachedChain != null && !this.cachedChain.isRemoved()) {
            return this.cachedChain;
        } else if (this.chainUUID != null && this.level() instanceof ServerLevel serverLevel) {
            if(serverLevel.getEntity(this.chainUUID) instanceof VisceralGrappleChainEntity foundChain) {
                this.cachedChain = foundChain;
            }
            return this.cachedChain;
        }
        return null;
    }

    @Override
    public void trailParticles() {

    }

    public boolean isInGround() {
        return inGround;
    }

    public void setInGround(boolean inGround) {
        this.inGround = inGround;
    }

    @Override
    public void impactParticles(double x, double y, double z) {

    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
        super.onHitBlock(result);
        setDeltaMovement(Vec3.ZERO);
        setInGround(true);
    }

    @Override
    public void tick() {
        if(markedForDiscard){
            this.discard();
        }
        super.tick();
        List<LivingEntity> nearbyEntities = level().getEntitiesOfClass(LivingEntity.class,this.getBoundingBox());
        if(getOwner() != null) {
            nearbyEntities.remove(getOwner());
        }
        nearbyEntities.remove(this);
        if(!nearbyEntities.isEmpty()) {
            LivingEntity hitEntity = nearbyEntities.stream().filter(e -> e instanceof LivingEntity).toList().getFirst();
            VisceralGrappleChainEntity chain = getChain();
            if(chain != null && hitEntity != chain.getOwner()) {
                chain.setVictim(hitEntity);
            }
            markedForDiscard = true;
        }
    }

    @Override
    protected void onHitEntity(@NotNull EntityHitResult pResult) {
        super.onHitEntity(pResult);
    }

    @Override
    public Optional<PlayableSound> getImpactSound() {
        return PlayableSound.standard(SoundEvents.CHAIN_HIT).toOpt();
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (chainUUID != null) {
            tag.putUUID("Chain", chainUUID);
        }
        tag.putBoolean("grounded", inGround);
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.hasUUID("Chain")) {
            this.chainUUID = tag.getUUID("Chain");
            this.cachedChain = null;
        }
        this.inGround = tag.getBoolean("grounded");
    }
}
