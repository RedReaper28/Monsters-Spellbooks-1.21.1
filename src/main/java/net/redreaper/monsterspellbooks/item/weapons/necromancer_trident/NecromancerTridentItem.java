package net.redreaper.monsterspellbooks.item.weapons.necromancer_trident;

import io.redspace.ironsspellbooks.data.AffinityData;
import io.redspace.ironsspellbooks.data.ManaChangeSource;
import io.redspace.ironsspellbooks.item.ExtendedSwordItem;
import io.redspace.ironsspellbooks.data.MagicData;
import io.redspace.ironsspellbooks.registries.ComponentRegistry;
import io.redspace.skillcasting.skill.SkillData;
import net.acetheeldritchking.aces_spell_utils.registries.ASAttributeRegistry;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSetActionBarTextPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import net.redreaper.monsterspellbooks.entity.spells.water_trident.WaterTridentProjectile;
import net.redreaper.monsterspellbooks.init.ModExtendedWeaponTiers;
import net.redreaper.monsterspellbooks.init.ModSpellRegistry;
import net.redreaper.monsterspellbooks.utils.ModRarities;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Map;


public class NecromancerTridentItem extends ExtendedSwordItem {
    public int MAX_MANA_COST = 50;
    public int BASE_POWER_SCALE = 10;
    public NecromancerTridentItem() {
        super(
                ModExtendedWeaponTiers.NECROMANCER_PRISMARINE,ExtendedSwordItem.imbued(
                                new Properties()
                                        .stacksTo(1)
                                        .fireResistant()
                                        .rarity(ModRarities.PRISMARINE_RARITY_PROXY.getValue())
                                        .fireResistant()
                                        .attributes(ExtendedSwordItem.createAttributes(ModExtendedWeaponTiers.NECROMANCER_PRISMARINE)),
                                new SkillData(ModSpellRegistry.RIPTIDE_DASH, 8)).
                        component(ComponentRegistry.AFFINITY_COMPONENT.get(), AffinityData.ofHolders(Map.of(ModSpellRegistry.RIPTIDE_DASH, 1))));

    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.SPEAR;
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return 72000;
    }

    @Override
    public void releaseUsing(ItemStack stack, Level level, LivingEntity livingEntity, int use) {
        if (livingEntity instanceof Player player) {
            int i = this.getUseDuration(stack, livingEntity) - use;
            if (i < 0) {
                return;
            }

            float f = getPowerForTime(i);
            float damage = (f * (float) (player.getAttributeValue(ASAttributeRegistry.AQUA_MAGIC_POWER) * (BASE_POWER_SCALE + getHydroPowerScale(stack, livingEntity))));
            WaterTridentProjectile spiritArrow = new WaterTridentProjectile(level, livingEntity);
            spiritArrow.setPos(player.position().add(0, 1.5, 0));
            spiritArrow.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, 2.5F, 0.5F);
            spiritArrow.setDamage(damage);
            spiritArrow.tick();

            level.addFreshEntity(spiritArrow);

            int manaConsume = MAX_MANA_COST + getManaOnUse(stack, player);
            MagicData playerMana = MagicData.get(player);
            if (!player.isCreative()) {
                playerMana.addMana(-(f * manaConsume),ManaChangeSource.SPELL_CAST);
            }
            stack.hurtAndBreak(this.getDurabilityUse(stack), livingEntity, LivingEntity.getSlotForHand(livingEntity.getUsedItemHand()));

            level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.TRIDENT_THROW, SoundSource.PLAYERS, 1.0F, 1.0F / (level.getRandom().nextFloat() * 0.4F + 1.2F) + f * 0.5F);
            player.awardStat(Stats.ITEM_USED.get(this));
        }
    }

    public static int getHydroPowerScale(ItemStack stack, LivingEntity livingEntity) {
        if (livingEntity.level() instanceof ServerLevel serverLevel) {
            int powerScalePoint =10;
            return Mth.floor(powerScalePoint);
        } else return 0;
    }

    public static int getManaOnUse(ItemStack stack, LivingEntity livingEntity) {
        if (livingEntity.level() instanceof ServerLevel serverLevel) {
            int manaUseAmount = 0;
            return Mth.floor(manaUseAmount);
        } else return 0;
    }

    public static float getPowerForTime(int p_40662_) {
        float f = (float)p_40662_ / 20.0F;
        f = (f * f + f * 2.0F) / 3.0F;
        if (f > 1.0F) {
            f = 1.0F;
        }

        return f;
    }

    private static int getDurabilityUse(ItemStack stack) {
        return 10;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);
        MagicData magicData = MagicData.get(player);
        if (magicData.getMana() < (MAX_MANA_COST + getManaOnUse(itemstack, player)) && !player.isCreative()) {
            if (player instanceof ServerPlayer serverPlayer) {
                serverPlayer.connection.send(new ClientboundSetActionBarTextPacket(Component.translatable("ui.monsterspellbooks.magic_weapon_not_enough_mana").withStyle(ChatFormatting.RED)));
            }
            return InteractionResultHolder.fail(itemstack);
        } else {
            player.startUsingItem(hand);
            return InteractionResultHolder.consume(itemstack);
        }
    }

    @Override
    public void appendHoverText(@NotNull ItemStack itemStack, TooltipContext context, @NotNull List<Component> lines, @NotNull TooltipFlag flag) {
        super.appendHoverText(itemStack, context, lines, flag);
        var affinityData = AffinityData.getAffinityData(itemStack);
        lines.add(Component.translatable("tooltip.monsterspellbooks.necromancer_trident").withStyle(new ChatFormatting[]{ChatFormatting.DARK_BLUE}));
    }
}