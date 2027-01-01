package net.redreaper.monsterspellbooks.item.curios.elemental_charm;

import com.google.common.collect.LinkedHashMultimap;
import com.google.common.collect.Multimap;
import io.redspace.ironslib.registry.IronsLibRegistries;
import io.redspace.ironsspellbooks.registries.AttributeRegistry;
import io.redspace.ironsspellbooks.registries.SchoolRegistry;
import io.redspace.ironsspellbooks.registries.SpellRegistry;
import io.redspace.ironsspellbooks.compat.Curios;
import io.redspace.ironsspellbooks.damage.DamageSources;
import io.redspace.ironsspellbooks.damage.ISSDamageTypes;
import io.redspace.ironsspellbooks.spells.SpellcastingComponentTypes;
import io.redspace.skillcasting.event.BuildCastContextEvent;
import io.redspace.skillcasting.event.SkillCastEvent;
import net.acetheeldritchking.aces_spell_utils.items.curios.FlatCooldownPassiveAbilityCurio;
import net.acetheeldritchking.aces_spell_utils.utils.ASRarities;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.redreaper.monsterspellbooks.init.ModItems;
import top.theillusivec4.curios.api.SlotContext;

@EventBusSubscriber
public class DreadHoundToothNecklaceItem extends FlatCooldownPassiveAbilityCurio {
    public DreadHoundToothNecklaceItem() {
        super((new Item.Properties()).fireResistant().rarity(ASRarities.ACCURSED_RARITY_PROXY.getValue()), Curios.NECKLACE_SLOT);
    }

    @Override
    protected int getCooldownTicks() {
        return 15 * 20;
    }

    public Multimap<Holder<Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, ResourceLocation id, ItemStack stack) {
        Multimap<Holder<Attribute>, AttributeModifier> attr = LinkedHashMultimap.create();
        attr.put(AttributeRegistry.BLOOD_SPELL_POWER, new AttributeModifier(id, 0.1, AttributeModifier.Operation.ADD_MULTIPLIED_BASE));
        attr.put(IronsLibRegistries.AttributeRegistry.HEALING_RECEIVED, new AttributeModifier(id, 0.15, AttributeModifier.Operation.ADD_MULTIPLIED_BASE));
        return attr;
    }

    @SubscribeEvent
    public static void refundMana(BuildCastContextEvent.Post event)
    {
        var spell = SpellRegistry.getSpell(event.context().skill().value().getSkillId());
        var caster = event.context().caster().owner();
        var CURIOS = ((DreadHoundToothNecklaceItem) ModItems.DREADHOUND_TOOTH_NECKLACE.get());

        if (caster instanceof Player livingEntity && CURIOS.isEquippedBy(livingEntity) && spell != null)
        {
            var originalManaCost = spell.getManaCost(event.context());
            {
                if (spell.getSchoolType() == SchoolRegistry.BLOOD.get()) {
                    caster.hurt(DamageSources.get(caster.level(), ISSDamageTypes.HEARTSTOP), originalManaCost*0.1f);
                    int newManaCost = originalManaCost / 3;
                    event.context().set(SpellcastingComponentTypes.MANA_COST, newManaCost);
                }
            }
        }
    }

}
