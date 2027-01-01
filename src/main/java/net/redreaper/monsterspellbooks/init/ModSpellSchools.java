package net.redreaper.monsterspellbooks.init;

import io.redspace.ironsspellbooks.spells.SchoolType;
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

    private static DeferredHolder<SchoolType, SchoolType> registerSchool(String name, Supplier<SchoolType> schoolType)
    {
        return MONSTER_SCHOOLS.register(name, schoolType);
    }

    // Necro //
    public static final ResourceLocation NECRO_RESOURCE = MonstersSpellbooks.id("necro");

    public static final DeferredHolder<SchoolType, SchoolType> NECRO = registerSchool("necro", () -> SchoolType.builder()
            .focus(ModTags.Items.NECRO_FOCUS)
            .displayName(Component.translatable("school.monsterspellbooks.necro").withStyle(Style.EMPTY.withColor(7274449)))
            .power(ModAtributeRegistry.NECRO_MAGIC_POWER, ModSpellcastingComponentTypes.NECRO_POWER_MULTIPLIER)
            .resistanceAttribute(ModAtributeRegistry.NECRO_MAGIC_RESIST)
            .castSound(ModSounds.NECRO_CAST)
            .damageType(ModDamageTypes.NECRO_MAGIC)
            .build());

}
