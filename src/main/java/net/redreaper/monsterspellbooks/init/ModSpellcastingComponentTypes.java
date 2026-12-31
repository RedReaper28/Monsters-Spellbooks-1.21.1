package net.redreaper.monsterspellbooks.init;

import com.mojang.serialization.Codec;
import io.redspace.skillcasting.component.ComponentType;
import io.redspace.skillcasting.registry.SkillcastingRegistries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.redreaper.monsterspellbooks.MonstersSpellbooks;

import javax.annotation.Nullable;

public class ModSpellcastingComponentTypes {
    private static final DeferredRegister<ComponentType<?>> COMPONENT_TYPES =
            DeferredRegister.create(SkillcastingRegistries.COMPONENT_TYPE_REGISTRY_KEY, MonstersSpellbooks.MOD_ID);

    public static void register(IEventBus eventBus) {
        COMPONENT_TYPES.register(eventBus);
    }
    public static ResourceLocation id(ComponentType<?> type) {
        return COMPONENT_TYPES.getRegistry().get().getKey(type);
    }

    @Nullable
    public static ComponentType<?> get(ResourceLocation id) {
        return COMPONENT_TYPES.getRegistry().get().get(id);
    }

    public static final DeferredHolder<ComponentType<?>, ComponentType<Float>> NECRO_POWER_MULTIPLIER =
            COMPONENT_TYPES.register("necro_power", () -> ComponentType.<Float>builder()
                    .persisted(Codec.FLOAT)
                    .synced(ByteBufCodecs.FLOAT)
                    .build());


}
