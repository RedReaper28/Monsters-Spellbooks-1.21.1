package net.redreaper.monsterspellbooks.item.weapons;

import io.redspace.ironsspellbooks.data.AffinityData;
import io.redspace.ironsspellbooks.item.ExtendedSwordItem;
import io.redspace.ironsspellbooks.registries.ComponentRegistry;
import io.redspace.ironsspellbooks.registries.SpellRegistry;
import io.redspace.ironsspellbooks.util.Utils;
import io.redspace.skillcasting.skill.SkillData;
import net.acetheeldritchking.aces_spell_utils.utils.ASRarities;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.redreaper.monsterspellbooks.init.ModExtendedWeaponTiers;

import java.util.List;
import java.util.Map;

public class DukesHeartstealer extends ExtendedSwordItem {
    public static final int COOLDOWN = 10 * 20;
    public DukesHeartstealer() {
        super(
                ModExtendedWeaponTiers.BLOOD_IRON,ExtendedSwordItem.imbued(
                                new Item.Properties()
                                        .stacksTo(1)
                                        .rarity(ASRarities.ACCURSED_RARITY_PROXY.getValue())
                                        .fireResistant()
                                        .attributes(ExtendedSwordItem.createAttributes(ModExtendedWeaponTiers.BLOOD_IRON)),
                                new SkillData(SpellRegistry.BLOOD_SLASH_SPELL, 5)).
                        component(ComponentRegistry.AFFINITY_COMPONENT.get(), AffinityData.ofHolders(Map.of(SpellRegistry.BLOOD_SLASH_SPELL, 1))));

    }

    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
        if (Screen.hasShiftDown()) {
            tooltipComponents.add(Component.translatable("tooltip.irons_spellbooks.passive_ability", new Object[]{Component.literal(Utils.timeFromTicks((float)this.getPassiveCooldownTicks(), 1)).withStyle(ChatFormatting.LIGHT_PURPLE)}).withStyle(ChatFormatting.DARK_PURPLE));
            tooltipComponents.add(Component.literal(" ").append(Component.translatable(this.getDescriptionId() + ".desc")).withStyle(new ChatFormatting[]{ChatFormatting.RED}));
        }
        else {
            tooltipComponents.add(Component.translatable("item.aces_spell_utils.more_details1").withStyle(ChatFormatting.GRAY));
        }
    }

    protected int getPassiveCooldownTicks() {
        return COOLDOWN;
    }
}