package net.redreaper.monsterspellbooks.item.extended.magic_shield;

import io.redspace.ironsspellbooks.item.spell_containers.ImbuedContainer;
import io.redspace.ironsspellbooks.registries.ComponentRegistry;
import io.redspace.skillcasting.skill.SkillData;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tier;

public class ImbueableShieldItem extends ExtendedShieldItem  {
    public ImbueableShieldItem(Tier pTier, Properties properties) {
        super(properties);
    }

    public ImbueableShieldItem(Tier pTier, Item.Properties properties, SkillData... skills) {
        super(properties.component(ComponentRegistry.IMBUED_SPELL_CONTAINER, ImbuedContainer.create(false, skills)));
    }

    public ImbueableShieldItem(Tier pTier ,Item.Properties properties, int slots) {
        super(properties.component(ComponentRegistry.IMBUED_SPELL_CONTAINER, ImbuedContainer.create(false, slots, new SkillData[0])));
    }

    public static Item.Properties imbued(Item.Properties properties, SkillData... skills) {
        return properties.component(ComponentRegistry.IMBUED_SPELL_CONTAINER, ImbuedContainer.create(false, skills));
    }

    public static Item.Properties imbuable(Item.Properties properties, int slots) {
        return properties.component(ComponentRegistry.IMBUED_SPELL_CONTAINER, ImbuedContainer.create(false, slots, new SkillData[0]));
    }
}