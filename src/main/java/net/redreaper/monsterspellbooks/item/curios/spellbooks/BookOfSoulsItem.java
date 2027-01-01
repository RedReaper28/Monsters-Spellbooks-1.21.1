package net.redreaper.monsterspellbooks.item.curios.spellbooks;

import io.redspace.ironsspellbooks.registries.AttributeRegistry;
import io.redspace.ironsspellbooks.item.SpellBook;
import io.redspace.ironsspellbooks.item.weapons.AttributeContainer;
import net.acetheeldritchking.aces_spell_utils.registries.ASAttributeRegistry;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.Item;
import net.redreaper.monsterspellbooks.utils.ModRarities;

public class BookOfSoulsItem extends SpellBook {
    public BookOfSoulsItem() {
        super(10, (new Item.Properties()).fireResistant().stacksTo(1).rarity(ModRarities.SOUL_RARITY_PROXY.getValue()));
        withSpellbookAttributes(new AttributeContainer(ASAttributeRegistry.MANA_STEAL , 0.25, AttributeModifier.Operation.ADD_VALUE),
                new AttributeContainer(AttributeRegistry.MAX_MANA, 200, AttributeModifier.Operation.ADD_VALUE));
    }
}
