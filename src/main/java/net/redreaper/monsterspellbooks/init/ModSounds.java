package net.redreaper.monsterspellbooks.init;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.redreaper.monsterspellbooks.MonstersSpellbooks;

import java.util.function.Supplier;

public class ModSounds {
    public static final DeferredRegister<SoundEvent>SOUND_EVENTS=
            DeferredRegister.create(BuiltInRegistries.SOUND_EVENT, MonstersSpellbooks.MOD_ID);

    public static final Supplier<SoundEvent>BRIMSTONE_WRATH_FIRE =registerSoundEvent("spell_brimstone_fire");
    public static final Supplier<SoundEvent>ENERGY_FIRE=registerSoundEvent("spell_energy_fire");
    public static final Supplier<SoundEvent>GUARDIAN_LASER=registerSoundEvent("spell_guardian_laser_loop");
    public static final Supplier<SoundEvent>SPELL_GROWL=registerSoundEvent("spell_growl");
    public static final Supplier<SoundEvent>SPELL_SCREAM=registerSoundEvent("spell_scream");
    public static final Supplier<SoundEvent>SOUL_SCREAM=registerSoundEvent("spell_soul_scream");
    public static final Supplier<SoundEvent>ENDERSENT_SMASH_CAST =registerSoundEvent("spell_endersent_smash_cast");
    public static final Supplier<SoundEvent>GRAVITY_WAVE =registerSoundEvent("spell_gravity_wave");
    public static final Supplier<SoundEvent>SOUL_WIZARD_SUMMON =registerSoundEvent("spell_soul_wizard_summon");
    public static final Supplier<SoundEvent>WHISPERER_SUMMON_START =registerSoundEvent("spell_whisperer_summon_start");
    public static final Supplier<SoundEvent>ENDER_COMET_CAST =registerSoundEvent("spell_ender_comet_cast");
    public static final Supplier<SoundEvent>ENDER_COMET_SHOT =registerSoundEvent("spell_ender_comet_shot");
    public static final Supplier<SoundEvent>VOLT_MULTISHOT_CAST =registerSoundEvent("spell_volt_multishot_cast");
    public static final Supplier<SoundEvent>CORRUPTED_BEACON_FIRE =registerSoundEvent("spell_corrupted_beacon_fire");
    public static final Supplier<SoundEvent>CORRUPTED_BEACON_LOOP =registerSoundEvent("spell_corrupted_beacon_loop");
    public static final Supplier<SoundEvent>WIND_WAVE =registerSoundEvent("spell_wind_wave");
    public static final Supplier<SoundEvent>EVOCATION_BOOST =registerSoundEvent("spell_evocation_boost");
    public static final Supplier<SoundEvent>SPORE_EXPLOSION =registerSoundEvent("spell_spore_explosion");
    public static final Supplier<SoundEvent>CONSTRUCT_SUMMON =registerSoundEvent("spell_construct_summon");
    public static DeferredHolder<SoundEvent,SoundEvent>SOUL_CASTING_FIELD =registerSoundEvent("spell_soul_casting_field");

    public static DeferredHolder<SoundEvent,SoundEvent>BRIMSTONE_BUZZSAW_SHOT =registerSoundEvent("spell_brimstone_sawblade_shot");
    public static DeferredHolder<SoundEvent,SoundEvent>BRIMSTONE_BUZZSAW_HIT =registerSoundEvent("spell_brimstone_sawblade_hit");
    public static DeferredHolder<SoundEvent,SoundEvent>VOLT_ARROW_SHOT =registerSoundEvent("spell_volt_arrow_shot");
    public static DeferredHolder<SoundEvent,SoundEvent>VOLT_ARROW_HIT =registerSoundEvent("spell_volt_arrow_hit");
    public static DeferredHolder<SoundEvent,SoundEvent>NECRO_CAST = registerSoundEvent("spell_necro_cast");
    public static DeferredHolder<SoundEvent,SoundEvent>NECRO_IMPACT = registerSoundEvent("spell_necro_impact");
    public static DeferredHolder<SoundEvent,SoundEvent>HYDRO_CAST = registerSoundEvent("spell_hydro_cast");
    public static DeferredHolder<SoundEvent,SoundEvent>HYDRO_SHOT =registerSoundEvent("spell_hydro_shot");
    public static DeferredHolder<SoundEvent,SoundEvent>HYDRO_IMPACT =registerSoundEvent("spell_hydro_impact");
    public static DeferredHolder<SoundEvent,SoundEvent>HYDRO_EXPLOSION =registerSoundEvent("spell_hydro_explosion");

    public static DeferredHolder<SoundEvent,SoundEvent>WHISPERER_AMBIENT =registerSoundEvent("whisperer_ambient");
    public static DeferredHolder<SoundEvent,SoundEvent>WHISPERER_MELEE_ATTACK =registerSoundEvent("whisperer_melee_attack");
    public static DeferredHolder<SoundEvent,SoundEvent>WHISPERER_DEATH =registerSoundEvent("whisperer_death");

    public static DeferredHolder<SoundEvent,SoundEvent>LEAPLEAF_AMBIENT =registerSoundEvent("leapleaf_ambient");
    public static DeferredHolder<SoundEvent,SoundEvent>LEAPLEAF_STEP =registerSoundEvent("leapleaf_step");
    public static DeferredHolder<SoundEvent,SoundEvent>LEAPLEAF_MELEE_ATTACK =registerSoundEvent("leapleaf_melee_attack");
    public static DeferredHolder<SoundEvent,SoundEvent>LEAPLEAF_LEAP =registerSoundEvent("leapleaf_leap");
    public static DeferredHolder<SoundEvent,SoundEvent>LEAPLEAF_HURT =registerSoundEvent("leapleaf_hurt");
    public static DeferredHolder<SoundEvent,SoundEvent>LEAPLEAF_DEATH =registerSoundEvent("leapleaf_death");

    public static DeferredHolder<SoundEvent,SoundEvent>SOUL_WIZARD_HURT =registerSoundEvent("soul_wizard_hurt");
    public static DeferredHolder<SoundEvent,SoundEvent>BLASTLING_AMBIENT =registerSoundEvent("blastling_ambient");
    public static DeferredHolder<SoundEvent,SoundEvent>BLASTLING_STEP =registerSoundEvent("blastling_step");
    public static DeferredHolder<SoundEvent,SoundEvent>BLASTLING_HURT =registerSoundEvent("blastling_hurt");
    public static DeferredHolder<SoundEvent,SoundEvent>BLASTLING_DEATH =registerSoundEvent("blastling_death");

    public static final Supplier<SoundEvent>NAMELESS_ONE_DEATH =registerSoundEvent("nameless_one_death");

    private static DeferredHolder<SoundEvent, SoundEvent> registerSoundEvent(String name) {
        return SOUND_EVENTS.register(name, () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(MonstersSpellbooks.MOD_ID, name)));
    }

    public static void register (IEventBus eventBus){
        SOUND_EVENTS.register(eventBus);
    }
}
