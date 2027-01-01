package net.redreaper.monsterspellbooks.item.extended.magic_axe;


import io.redspace.ironsspellbooks.item.spell_containers.ImbuedContainer;
import io.redspace.ironsspellbooks.registries.ComponentRegistry;
import io.redspace.skillcasting.skill.SkillData;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tier;

public class ImbueableAxeItem extends ExtendedAxeItem  {
    public ImbueableAxeItem(Tier pTier, Properties properties) {
        super(pTier,properties);
    }

    public ImbueableAxeItem(Tier pTier,Item.Properties properties, SkillData... skills) {
        super(pTier, properties.component(ComponentRegistry.IMBUED_SPELL_CONTAINER, ImbuedContainer.create(false, skills)));
    }

    public ImbueableAxeItem(Tier pTier ,Item.Properties properties, int slots) {
        super(pTier, properties.component(ComponentRegistry.IMBUED_SPELL_CONTAINER, ImbuedContainer.create(false, slots, new SkillData[0])));
    }

    public static Item.Properties imbued(Item.Properties properties, SkillData... skills) {
        return properties.component(ComponentRegistry.IMBUED_SPELL_CONTAINER, ImbuedContainer.create(false, skills));
    }

    public static Item.Properties imbuable(Item.Properties properties, int slots) {
        return properties.component(ComponentRegistry.IMBUED_SPELL_CONTAINER, ImbuedContainer.create(false, slots, new SkillData[0]));
    }
}