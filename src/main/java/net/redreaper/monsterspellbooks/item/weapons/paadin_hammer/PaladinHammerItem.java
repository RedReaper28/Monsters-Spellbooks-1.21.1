package net.redreaper.monsterspellbooks.item.weapons.paadin_hammer;

import io.redspace.ironsspellbooks.data.AffinityData;
import io.redspace.ironsspellbooks.item.ExtendedSwordItem;
import io.redspace.ironsspellbooks.registries.ComponentRegistry;
import io.redspace.ironsspellbooks.util.TooltipsUtils;
import io.redspace.skillcasting.skill.SkillData;
import net.acetheeldritchking.aces_spell_utils.items.weapons.ExtendedMaceItem;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.redreaper.monsterspellbooks.init.ModExtendedWeaponTiers;
import net.redreaper.monsterspellbooks.init.ModSpellRegistry;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Map;

public class PaladinHammerItem extends ExtendedMaceItem {
    public PaladinHammerItem() {
        super(
                new Properties().stacksTo(1)
                        .component(ComponentRegistry.AFFINITY_COMPONENT.get(), AffinityData.ofHolders(Map.of(ModSpellRegistry.PALADIN_THROW,1)))
                        .fireResistant()
                        .rarity(Rarity.UNCOMMON)
                        .attributes(ExtendedSwordItem.createAttributes(ModExtendedWeaponTiers.HALLOWED_HEAVY_STEEL)),
                new SkillData(ModSpellRegistry.PALADIN_THROW, 10,true));
    }


    @Override
    public void appendHoverText(@NotNull ItemStack itemStack, TooltipContext context, @NotNull List<Component> lines, @NotNull TooltipFlag flag) {
        super.appendHoverText(itemStack, context, lines, flag);
        var affinityData = AffinityData.getAffinityData(itemStack);
        if (!affinityData.affinityData().isEmpty()) {
            int i = TooltipsUtils.indexOfComponent(lines, "tooltip.irons_spellbooks.spellbook_spell_count");
            lines.addAll(i < 0 ? lines.size() : i + 1, affinityData.getDescriptionComponent());
        }
        lines.add(Component.translatable("tooltip.monsterspellbooks.paladin_passive_ability").withStyle(new ChatFormatting[]{ChatFormatting.YELLOW}));
    }

}
