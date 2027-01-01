package net.redreaper.monsterspellbooks.item.curios.spellbooks;

import io.redspace.ironsspellbooks.data.AffinityData;
import io.redspace.ironsspellbooks.registries.AttributeRegistry;
import io.redspace.ironsspellbooks.item.weapons.AttributeContainer;
import io.redspace.ironsspellbooks.registries.ComponentRegistry;
import io.redspace.ironsspellbooks.registries.SpellRegistry;
import io.redspace.ironsspellbooks.util.TooltipsUtils;
import io.redspace.skillcasting.registry.SkillcastingAttributes;
import net.acetheeldritchking.aces_spell_utils.items.curios.PassiveAbilitySpellbook;
import net.acetheeldritchking.aces_spell_utils.utils.ASRarities;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.redreaper.monsterspellbooks.init.ModSpellRegistry;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Map;

public class FrenzyKingBookItem extends PassiveAbilitySpellbook {
    public static final int COOLDOWN = 3*20;
    public FrenzyKingBookItem() {
        super(12, (new Item.Properties()).fireResistant().stacksTo(1).rarity(ASRarities.SCULK_RARITY_PROXY.getValue()).component(ComponentRegistry.AFFINITY_COMPONENT.get(), AffinityData.ofHolders(Map.of(
                ModSpellRegistry.FRENZIED_BURST, 2,
                ModSpellRegistry.FRENZIED_STORM, 2,
                ModSpellRegistry.FRENZY_SURGE, 2
        ))));
        withSpellbookAttributes(new AttributeContainer(AttributeRegistry.SPELL_RADIUS, .25, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
        new AttributeContainer(SkillcastingAttributes.COOLDOWN_REDUCTION, .25, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                new AttributeContainer(AttributeRegistry.MAX_MANA, 200, AttributeModifier.Operation.ADD_VALUE));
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