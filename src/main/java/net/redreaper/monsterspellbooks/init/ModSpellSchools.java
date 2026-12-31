package net.redreaper.monsterspellbooks.init;

import io.redspace.ironsspellbooks.registries.SoundRegistry;
import io.redspace.ironsspellbooks.spells.SchoolType;
import net.acetheeldritchking.aces_spell_utils.AcesSpellUtils;
import net.acetheeldritchking.aces_spell_utils.registries.ASAttributeRegistry;
import net.acetheeldritchking.aces_spell_utils.registries.ASDamageTypes;
import net.acetheeldritchking.aces_spell_utils.registries.ASSpellcastingComponentTypes;
import net.acetheeldritchking.aces_spell_utils.utils.ASTags;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.redreaper.monsterspellbooks.MonstersSpellbooks;

import java.util.function.Supplier;

import static io.redspace.ironsspellbooks.registries.SchoolRegistry.SCHOOL_REGISTRY_KEY;

public class ModSpellSchools {
    private static final DeferredRegister<SchoolType> MONSTER_SCHOOLS = DeferredRegister.create(SCHOOL_REGISTRY_KEY, MonstersSpellbooks.MOD_ID);

    public static void register(IEventBus eventBus)
    {
        MONSTER_SCHOOLS.register(eventBus);
    }

    private static Supplier<SchoolType> registerSchool(SchoolType type)
    {
        return MONSTER_SCHOOLS.register(type.getId().getPath(), () -> type);
    }

    // Technomancy //
    public static final ResourceLocation TECHNOMANCY_RESOURCE = AcesSpellUtils.id("technomancy");

    public static final DeferredHolder<SchoolType, SchoolType> TECHNOMANCY = registerSchool("technomancy", () -> SchoolType.builder()
            .focus(ASTags.TECHNOMANCY_FOCUS)
            .displayName(Component.translatable("school.aces_spell_utils.technomancy").withStyle(Style.EMPTY.withColor(0xb3bec5)))
            .power(ASAttributeRegistry.TECHNOMANCY_MAGIC_POWER, ASSpellcastingComponentTypes.TECHNOMANCY_POWER_MULTIPLIER)
            .resistanceAttribute(ASAttributeRegistry.TECHNOMANCY_MAGIC_RESIST)
            .castSound(SoundRegistry.EVOCATION_CAST)
            .damageType(ASDamageTypes.TECHNOMANCY_MAGIC)
            .build());

}
