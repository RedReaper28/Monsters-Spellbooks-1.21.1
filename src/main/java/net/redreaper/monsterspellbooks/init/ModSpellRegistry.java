package net.redreaper.monsterspellbooks.init;

import io.redspace.ironsspellbooks.spells.AbstractSpell;
import io.redspace.ironsspellbooks.spells.SchoolType;
import io.redspace.skillcasting.skill.AbstractSkill;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.redreaper.monsterspellbooks.MonstersSpellbooks;
import net.redreaper.monsterspellbooks.spells.blood.*;
import net.redreaper.monsterspellbooks.spells.ender.*;
import net.redreaper.monsterspellbooks.spells.evocation.EnchantersStrengthSpell;
import net.redreaper.monsterspellbooks.spells.evocation.EnchantersProtectionSpell;
import net.redreaper.monsterspellbooks.spells.evocation.SpellOfUndyingSpell;
import net.redreaper.monsterspellbooks.spells.fire.*;
import net.redreaper.monsterspellbooks.spells.holy.*;
import net.redreaper.monsterspellbooks.spells.hydro.*;
import net.redreaper.monsterspellbooks.spells.ice.*;
import net.redreaper.monsterspellbooks.spells.lightning.*;
import net.redreaper.monsterspellbooks.spells.nature.*;
import net.redreaper.monsterspellbooks.spells.necro.*;
import net.redreaper.monsterspellbooks.spells.technomancy.SpinbladeSpell;
import net.redreaper.monsterspellbooks.spells.technomancy.SummonDwarvenDronesSpell;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

import static io.redspace.skillcasting.registry.SkillcastingRegistries.SKILL_REGISTRY;

public class ModSpellRegistry {
    private static final DeferredRegister<AbstractSkill> SPELLS = DeferredRegister.create(SKILL_REGISTRY, MonstersSpellbooks.MOD_ID);

    private static final Map<SchoolType, List<io.redspace.ironsspellbooks.spells.AbstractSpell>> SCHOOLS_TO_SPELLS = new HashMap<>();

    public static void register(IEventBus eventBus) {
        SPELLS.register(eventBus);
    }

    //BLOOD
    public static final DeferredHolder<AbstractSkill, BloodPierceSpell> BLOOD_PIERCE =
            registerSpell("blood_pierce", BloodPierceSpell::new);
    public static final DeferredHolder<AbstractSkill, BloodThornSpell> BLOOD_THORN =
            registerSpell("blood_thorn", BloodThornSpell::new);
    public static final DeferredHolder<AbstractSkill, HysteriaSpell> HYSTERIA =
            registerSpell("hysteria", HysteriaSpell::new);
    public static final DeferredHolder<AbstractSkill, VisceralGrappleSpell> VISCERAL_GRAPPLE =
            registerSpell("visceral_grapple", VisceralGrappleSpell::new);

    //ENDER
    public static final DeferredHolder<AbstractSkill, CorruptedBeaconRaySpell> CORRUPTED_BEACON_RAY =
            registerSpell("corrupted_beacon_ray", CorruptedBeaconRaySpell::new);
    public static final DeferredHolder<AbstractSkill, DragonChargeSpell> DRAGON_CHARGE =
            registerSpell("dragon_charge", DragonChargeSpell::new);
    public static final DeferredHolder<AbstractSkill, EndersentSmashSpell> ENDERSENT_SMASH =
            registerSpell("endersent_smash", EndersentSmashSpell::new);
    public static final DeferredHolder<AbstractSkill, GravityWellSpell> GRAVITY_WELL =
            registerSpell("gravity_well", GravityWellSpell::new);
    public static final DeferredHolder<AbstractSkill, SpaceBreakerSpell> SPACE_BREAKER =
            registerSpell("space_breaker", SpaceBreakerSpell::new);
    public static final DeferredHolder<AbstractSkill, SpaceRuptureSpell> SPACE_RUPTURE =
            registerSpell("space_rupture", SpaceRuptureSpell::new);
    public static final DeferredHolder<AbstractSkill, UnstableTeleportSpell> UNSTABLE_TELEPORT =
            registerSpell("unstable_teleport", UnstableTeleportSpell::new);
    public static final DeferredHolder<AbstractSkill, VoidArrowsSpell> VOID_ARROWS =
            registerSpell("void_arrows", VoidArrowsSpell::new);

    //EVOCATION
    public static final DeferredHolder<AbstractSkill, EnchantersStrengthSpell> ENCHANTERS_STRENGTH =
            registerSpell("enchanters_strength", EnchantersStrengthSpell::new);
    public static final DeferredHolder<AbstractSkill, EnchantersProtectionSpell> ENCHANTERS_PROTECTION =
            registerSpell("enchanters_protection", EnchantersProtectionSpell::new);
    public static final DeferredHolder<AbstractSkill, SpellOfUndyingSpell> SPELL_OF_UNDYING =
            registerSpell("spell_of_undying", SpellOfUndyingSpell::new);

    //FIRE
    public static final DeferredHolder<AbstractSkill, BrimstoneBuzzsawSpell> BRIMSTONE_BUZZSAW =
            registerSpell("brimstone_buzzsaw", BrimstoneBuzzsawSpell::new);
    public static final DeferredHolder<AbstractSkill, BrimstoneRainSpell> BRIMSTONE_RAIN =
            registerSpell("brimstone_rain", BrimstoneRainSpell::new);
    public static final DeferredHolder<AbstractSkill, BrimstoneWrathSpell> BRIMSTONE_WRATH =
            registerSpell("brimstone_wrath", BrimstoneWrathSpell::new);
    public static final DeferredHolder<AbstractSkill, FrenziedBurstSpell> FRENZIED_BURST =
            registerSpell("frenzied_burst", FrenziedBurstSpell::new);
    public static final DeferredHolder<AbstractSkill, FrenziedStormSpell> FRENZIED_STORM =
            registerSpell("frenzied_storm", FrenziedStormSpell::new);
    public static final DeferredHolder<AbstractSkill, FrenzySurgeSpell> FRENZY_SURGE =
            registerSpell("frenzy_surge", FrenzySurgeSpell::new);
    public static final DeferredHolder<AbstractSkill, NapalmOrbSpell> NAPALM_ORB =
            registerSpell("napalm_orb", NapalmOrbSpell::new);
    public static final DeferredHolder<AbstractSkill, OverheatSpell> OVERHEAT =
            registerSpell("overheat", OverheatSpell::new);
    public static final DeferredHolder<AbstractSkill, WrathSpell> WRATH =
            registerSpell("wrath", WrathSpell::new);

    //HOLY
    public static final DeferredHolder<AbstractSkill, DivineInterventionSpell> DIVINE_INTERVENTION =
            registerSpell("divine_intervention", DivineInterventionSpell::new);
    public static final DeferredHolder<AbstractSkill, HallowSlashSpell> HALLOW_SLASH =
            registerSpell("hallow_slash", HallowSlashSpell::new);
    public static final DeferredHolder<AbstractSkill, PaladinThrowSpell> PALADIN_THROW =
            registerSpell("paladin_throw", PaladinThrowSpell::new);
    public static final DeferredHolder<AbstractSkill, SummonAegisPatrolSpell> SUMMON_AEGIS_PATROL =
            registerSpell("summon_aegis_patrol", SummonAegisPatrolSpell::new);

    //HYDRO
    public static final DeferredHolder<AbstractSkill, BubbleSpraySpell> BUBBLE_SPRAY =
            registerSpell("bubble_spray", BubbleSpraySpell::new);
    public static final DeferredHolder<AbstractSkill, EffervescenceBubbleSpell> EFFERVESCENCE_BUBBLE =
            registerSpell("effervescence_bubble", EffervescenceBubbleSpell::new);
    public static final DeferredHolder<AbstractSkill, GlowInkReleaseSpell> GLOW_INK_RELEASE =
            registerSpell("glow_ink_release", GlowInkReleaseSpell::new);
    public static final DeferredHolder<AbstractSkill, InkBombSpell> INK_BOMB =
            registerSpell("ink_bomb", InkBombSpell::new);
    public static final DeferredHolder<AbstractSkill, RazorbladeTyphoonSpell> RAZORBLADE_TYPHOON =
            registerSpell("razor_typhoon", RazorbladeTyphoonSpell::new);
    public static final DeferredHolder<AbstractSkill, RiptideDashSpell> RIPTIDE_DASH =
            registerSpell("riptide_dash", RiptideDashSpell::new);
    public static final DeferredHolder<AbstractSkill, SummonPrismarineSquadSpell> SUMMON_PRISMARINE_SQUAD =
            registerSpell("summon_prismarine_squad", SummonPrismarineSquadSpell::new);
    public static final DeferredHolder<AbstractSkill, WaterTridentSpell> WATER_TRIDENT =
            registerSpell("water_trident", WaterTridentSpell::new);

    //ICE
    public static final DeferredHolder<AbstractSkill, BlizzardAspectSpell> BLIZZARD_ASPECT =
            registerSpell("blizzard_aspect", BlizzardAspectSpell::new);
    public static final DeferredHolder<AbstractSkill, FrostBreathSpell> FROST_BREATH =
            registerSpell("frost_breath", FrostBreathSpell::new);
    public static final DeferredHolder<AbstractSkill, FrostCoatingSpell> FROST_COATING =
            registerSpell("frost_coating", FrostCoatingSpell::new);
    public static final DeferredHolder<AbstractSkill, FrostedSnowboltSpell> FROSTED_SNOWBOLT =
            registerSpell("frosted_snowbolt", FrostedSnowboltSpell::new);
    public static final DeferredHolder<AbstractSkill, IceArsenalSpell> ICE_ARSENAL =
            registerSpell("ice_arsenal", IceArsenalSpell::new);
    public static final DeferredHolder<AbstractSkill, OrbitalSnowballSpell> ORBITAL_SNOWBALL =
            registerSpell("orbital_snowball", OrbitalSnowballSpell::new);
    public static final DeferredHolder<AbstractSkill, SummonIceHydraSpell> SUMMON_ICE_HYDRA =
            registerSpell("summon_ice_hydra", SummonIceHydraSpell::new);
    public static final DeferredHolder<AbstractSkill, TundraTerrainSpell> TUNDRA_TERRAIN =
            registerSpell("tundra_terrain", TundraTerrainSpell::new);

    //LIGHTING
    public static final DeferredHolder<AbstractSkill, DischargeSpell> DISCHARGE =
            registerSpell("discharge", DischargeSpell::new);
    public static final DeferredHolder<AbstractSkill, GuardiansNeutralizerSpell> GUARDIANS_NEUTRALIZER =
            registerSpell("guardians_neutralizer", GuardiansNeutralizerSpell::new);
    public static final DeferredHolder<AbstractSkill, PrimordialFlashSpell> PRIMORDIAL_FLASH =
            registerSpell("primordial_flash", PrimordialFlashSpell::new);
    public static final DeferredHolder<AbstractSkill, RaigoSpell> RAIGO =
            registerSpell("raigo", RaigoSpell::new);
    public static final DeferredHolder<AbstractSkill, RedstoneBoltSpell> REDSTONE_BOLT =
            registerSpell("redstone_bolt", RedstoneBoltSpell::new);
    public static final DeferredHolder<AbstractSkill, RedstoneMinesSpell> REDSTONE_MINES =
            registerSpell("redstone_mines", RedstoneMinesSpell::new);
    public static final DeferredHolder<AbstractSkill, RedstoneChainSpell> REDSTONE_CHAIN =
            registerSpell("redstone_chain", RedstoneChainSpell::new);
    public static final DeferredHolder<AbstractSkill, RedstoneLasersSpell> REDSTONE_LASERS =
            registerSpell("redstone_lasers", RedstoneLasersSpell::new);
    public static final DeferredHolder<AbstractSkill, ThunderStepSpell> THUNDER_STEP =
            registerSpell("thunder_step", ThunderStepSpell::new);
    public static final DeferredHolder<AbstractSkill, ThunderstormWaveSpell> THUNDERSTORM_WAVE =
            registerSpell("thunderstorm_wave", ThunderstormWaveSpell::new);
    public static final DeferredHolder<AbstractSkill, VoltaicMultishotSpell> VOLTAIC_MULTISHOT =
            registerSpell("voltaic_multishot", VoltaicMultishotSpell::new);
    public static final DeferredHolder<AbstractSkill, ZapSpell> ZAP =
            registerSpell("zap", ZapSpell::new);

    //NATURE
    public static final DeferredHolder<AbstractSkill, BlastFungusSpell> BLAST_FUNGUS =
            registerSpell("blast_fungus", BlastFungusSpell::new);
    public static final DeferredHolder<AbstractSkill, InfectionSlashSpell> INFECTION_SLASH =
            registerSpell("infection_slash", InfectionSlashSpell::new);
    public static final DeferredHolder<AbstractSkill, LifeCrystalSpell> LEAF_CRYSTAL =
            registerSpell("leaf_crystal", LifeCrystalSpell::new);
    public static final DeferredHolder<AbstractSkill, PoisonQuillSpell> POISON_QUILL =
            registerSpell("poison_quill", PoisonQuillSpell::new);
    public static final DeferredHolder<AbstractSkill, SpiderFangsSpell> SPIDER_FANGS =
            registerSpell("spider_fangs", SpiderFangsSpell::new);
    public static final DeferredHolder<AbstractSkill, SummonPoisonVinesSpell> SUMMON_POISON_VINE =
            registerSpell("summon_poison_vines", SummonPoisonVinesSpell::new);
    public static final DeferredHolder<AbstractSkill, VitalBlastSpell> VITAL_BLAST =
            registerSpell("vital_blast", VitalBlastSpell::new);

    //NECRO
    public static final DeferredHolder<AbstractSkill, ReaperAspectSpell> REAPER_ASPECT =
            registerSpell("reaper_aspect", ReaperAspectSpell::new);
    public static final DeferredHolder<AbstractSkill, BansheeScreamSpell> BANSHEE_SCREAM =
            registerSpell("banshee_scream", BansheeScreamSpell::new);
    public static final DeferredHolder<AbstractSkill, BoneDaggerSpell> BONE_DAGGER =
            registerSpell("bone_dagger", BoneDaggerSpell::new);
    public static final DeferredHolder<AbstractSkill, FallCurseSpell> FALL_CURSE =
            registerSpell("fall_curse", FallCurseSpell::new);
    public static final DeferredHolder<AbstractSkill, LichdomSpell> LICHDOM =
            registerSpell("lichdom", LichdomSpell::new);
    public static final DeferredHolder<AbstractSkill, LifeDrainSpell> LIFE_DRAIN =
            registerSpell("life_drain", LifeDrainSpell::new);
    public static final DeferredHolder<AbstractSkill, RancorCallSpell> RANCORCALL =
            registerSpell("rancorcall", RancorCallSpell::new);
    public static final DeferredHolder<AbstractSkill, SoulCastingFieldSpell> SOUL_CASTING_FIELD =
            registerSpell("soul_casting_field", SoulCastingFieldSpell::new);
    public static final DeferredHolder<AbstractSkill, SoulChainSpell> SOUL_CHAIN =
            registerSpell("soul_chain", SoulChainSpell::new);
    public static final DeferredHolder<AbstractSkill, SoulFireBoltSpell> SOUL_FIREBOLT =
            registerSpell("soul_firebolt", SoulFireBoltSpell::new);
    public static final DeferredHolder<AbstractSkill, SoulFireTeleportSpell> SOUL_FIRE_TELEPORT =
            registerSpell("soul_fire_teleport", SoulFireTeleportSpell::new);
    public static final DeferredHolder<AbstractSkill, SoulScorchSpell> SOUL_SCORCH =
            registerSpell("soul_scorch", SoulScorchSpell::new);
    public static final DeferredHolder<AbstractSkill, SpectralBlastSpell> SPECTRAL_BLAST =
            registerSpell("spectral_blast", SpectralBlastSpell::new);
    public static final DeferredHolder<AbstractSkill, SpiritStrikeSpell> SPIRIT_STRIKE =
            registerSpell("spirit_strike", SpiritStrikeSpell::new);
    public static final DeferredHolder<AbstractSkill, StrayGraspSpell> STRAY_GRASP =
            registerSpell("stray_grasp", StrayGraspSpell::new);
    public static final DeferredHolder<AbstractSkill, SummonDeathKnightSpell> SUMMON_DEATH_KNIGHT =
            registerSpell("summon_death_knight", SummonDeathKnightSpell::new);
    public static final DeferredHolder<AbstractSkill, SummonSoulWizardSpell> SUMMON_SOUL_WIZARD =
            registerSpell("summon_soul_wizard", SummonSoulWizardSpell::new);
    public static final DeferredHolder<AbstractSkill, SummonWitherArmy> SUMMON_WITHER_ARMY =
            registerSpell("summon_wither_warrior", SummonWitherArmy::new);
    public static final DeferredHolder<AbstractSkill, VileSlashSpell> VILE_SLASH =
            registerSpell("vile_slash", VileSlashSpell::new);
    public static final DeferredHolder<AbstractSkill, WitherBombSpell> WITHER_BOMB =
            registerSpell("wither_bomb", WitherBombSpell::new);
    public static final DeferredHolder<AbstractSkill, WitherNovaSpell> WITHER_NOVA =
            registerSpell("wither_nova", WitherNovaSpell::new);


    //TECHNOMANCY
    public static final DeferredHolder<AbstractSkill, SpinbladeSpell> SPINBLADE =
            registerSpell("spinblade", SpinbladeSpell::new);
    public static final DeferredHolder<AbstractSkill, SummonDwarvenDronesSpell> SUMMON_DWARVEN_DRONES =
            registerSpell("summon_dwarven_drones", SummonDwarvenDronesSpell::new);

    private static <T extends AbstractSpell> DeferredHolder<AbstractSkill, T> registerSpell(String name, Supplier<T> skill) {
        return SPELLS.register(name, skill);
    }
}
