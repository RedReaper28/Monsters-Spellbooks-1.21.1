package net.redreaper.monsterspellbooks.item.weapons.disruption_nanginata;

import io.redspace.ironsspellbooks.data.AffinityData;
import io.redspace.ironsspellbooks.item.ExtendedSwordItem;
import io.redspace.ironsspellbooks.registries.ComponentRegistry;
import io.redspace.ironsspellbooks.util.TooltipsUtils;
import io.redspace.skillcasting.skill.SkillData;
import net.acetheeldritchking.aces_spell_utils.utils.ASRarities;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.redreaper.monsterspellbooks.init.ModExtendedWeaponTiers;
import net.redreaper.monsterspellbooks.init.ModSpellRegistry;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Map;

public class DisruptionNaginataItem extends ExtendedSwordItem  {
    public DisruptionNaginataItem() {
        super(
                ModExtendedWeaponTiers.VOID_OBSIDIAN,ExtendedSwordItem.imbued(
                                new Properties()
                                        .stacksTo(1)
                                        .rarity(ASRarities.COSMIC_RARITY_PROXY.getValue())
                                        .fireResistant()
                                        .attributes(ExtendedSwordItem.createAttributes(ModExtendedWeaponTiers.VOID_OBSIDIAN)),
                                new SkillData(ModSpellRegistry.SPACE_RUPTURE, 5,true)).
                        component(ComponentRegistry.AFFINITY_COMPONENT.get(), AffinityData.ofHolders(Map.of(ModSpellRegistry.SPACE_RUPTURE, 1))));
    }

    @Override
    public void appendHoverText(@NotNull ItemStack itemStack, TooltipContext context, @NotNull List<Component> lines, @NotNull TooltipFlag flag) {
        super.appendHoverText(itemStack, context, lines, flag);
        var affinityData = AffinityData.getAffinityData(itemStack);
        if (!affinityData.affinityData().isEmpty()) {
            int i = TooltipsUtils.indexOfComponent(lines, "tooltip.irons_spellbooks.spellbook_spell_count");
            lines.addAll(i < 0 ? lines.size() : i + 1, affinityData.getDescriptionComponent());
        }
    }


}
