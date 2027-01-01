package net.redreaper.monsterspellbooks.item.weapons;

import io.redspace.ironsspellbooks.data.AffinityData;
import io.redspace.ironsspellbooks.item.ExtendedSwordItem;
import io.redspace.ironsspellbooks.registries.ComponentRegistry;
import io.redspace.ironsspellbooks.registries.SpellRegistry;
import io.redspace.ironsspellbooks.util.TooltipsUtils;
import io.redspace.skillcasting.skill.SkillData;
import net.acetheeldritchking.aces_spell_utils.utils.ASRarities;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.redreaper.monsterspellbooks.init.ModExtendedWeaponTiers;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Map;

public class Frostmourne extends ExtendedSwordItem  {
    public Frostmourne() {
        super(
                ModExtendedWeaponTiers.FROST_TOUCHED_SUPERIOR_DEATHSILVER,ExtendedSwordItem.imbued(
                                new Item.Properties()
                                        .stacksTo(1)
                                        .rarity(ASRarities.GLACIAL_RARITY_PROXY.getValue())
                                        .fireResistant()
                                        .attributes(ExtendedSwordItem.createAttributes(ModExtendedWeaponTiers.FROST_TOUCHED_SUPERIOR_DEATHSILVER)),
                                new SkillData(SpellRegistry.ICE_TOMB_SPELL, 8)).
                        component(ComponentRegistry.AFFINITY_COMPONENT.get(), AffinityData.ofHolders(Map.of(SpellRegistry.ICE_TOMB_SPELL, 1))));

    }

    @Override
    public void appendHoverText(@NotNull ItemStack itemStack, TooltipContext context, @NotNull List<Component> lines, @NotNull TooltipFlag flag) {
        super.appendHoverText(itemStack, context, lines, flag);
        var affinityData = AffinityData.getAffinityData(itemStack);
        if (!affinityData.affinityData().isEmpty()) {
            int i = TooltipsUtils.indexOfComponent(lines, "tooltip.irons_spellbooks.spellbook_spell_count");
            lines.addAll(i < 0 ? lines.size() : i + 1, affinityData.getDescriptionComponent());
        }
        lines.add(Component.translatable("tooltip.monsterspellbooks.frostmourne_passive_ability").withStyle(new ChatFormatting[]{ChatFormatting.DARK_AQUA}));
    }

    @Override
    public boolean isDamageable(ItemStack stack) {
        return false;
    }

}
