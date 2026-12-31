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

    public static final Supplier<AbstractSpell> EFFERVESCENCE_BUBBLE = registerSpell(new EffervescenceBubbleSpell());
    public static final Supplier<AbstractSpell> GLOW_INK_RELEASE = registerSpell(new GlowInkReleaseSpell());
    public static final Supplier<AbstractSpell> INK_BOMB = registerSpell(new InkBombSpell());
    public static final Supplier<AbstractSpell> RAZORBLADE_TYPHOON = registerSpell(new RazorbladeTyphoonSpell());
    public static final Supplier<AbstractSpell> RIPTIDE_DASH = registerSpell(new RiptideDashSpell());
    public static final Supplier<AbstractSpell> SUMMON_PRISMARINE_SQUAD = registerSpell(new SummonPrismarineSquadSpell());
    public static final Supplier<AbstractSpell> WATER_TRIDENT = registerSpell(new WaterTridentSpell());

    //ICE
    public static final Supplier<AbstractSpell> BLIZZARD_ASPECT = registerSpell(new BlizzardAspectSpell());
    public static final Supplier<AbstractSpell> FROST_BREATH = registerSpell(new FrostBreathSpell());
    public static final Supplier<AbstractSpell> FROST_COATING = registerSpell(new FrostCoatingSpell());
    public static final Supplier<AbstractSpell> FROSTED_SNOWBOLT = registerSpell(new FrostedSnowboltSpell());
    public static final Supplier<AbstractSpell> ICE_ARSENAL = registerSpell(new IceArsenalSpell());
    public static final Supplier<AbstractSpell> ORBITAL_SNOWBALL = registerSpell(new OrbitalSnowballSpell());
    public static final Supplier<AbstractSpell> SUMMON_ICE_HYDRA = registerSpell(new SummonIceHydraSpell());
    public static final Supplier<AbstractSpell> TUNDRA_TERRAIN = registerSpell(new TundraTerrainSpell());

    //LIGHTING
    public static final Supplier<AbstractSpell> PRIMORDIAL_FLASH = registerSpell(new PrimordialFlashSpell());
    public static final Supplier<AbstractSpell> DISCHARGE = registerSpell(new DischargeSpell());
    public static final Supplier<AbstractSpell> REDSTONE_BOLT = registerSpell(new RedstoneBoltSpell());
    public static final Supplier<AbstractSpell> REDSTONE_MINES = registerSpell(new RedstoneMinesSpell());
    public static final Supplier<AbstractSpell> GUARDIANS_NEUTRALIZER = registerSpell(new GuardiansNeutralizerSpell());
    public static final Supplier<AbstractSpell> REDSTONE_CHAIN = registerSpell(new RedstoneChainSpell());
    public static final Supplier<AbstractSpell> REDSTONE_LASERS = registerSpell(new RedstoneLasersSpell());
    public static final Supplier<AbstractSpell> RAIGO = registerSpell(new RaigoSpell());
    public static final Supplier<AbstractSpell> THUNDER_STEP = registerSpell(new ThunderStepSpell());
    public static final Supplier<AbstractSpell> THUNDERSTORM_WAVE = registerSpell(new ThunderstormWaveSpell());
    public static final Supplier<AbstractSpell> VOLTAIC_MULTISHOT = registerSpell(new VoltaicMultishotSpell());
    public static final Supplier<AbstractSpell> ZAP = registerSpell(new ZapSpell());

    //NATURE
    public static final Supplier<AbstractSpell> BLAST_FUNGUS = registerSpell(new BlastFungusSpell());
    public static final Supplier<AbstractSpell> INFECTION_SLASH = registerSpell(new InfectionSlashSpell());
    public static final Supplier<AbstractSpell> LEAF_CRYSTAL = registerSpell(new LifeCrystalSpell());
    public static final Supplier<AbstractSpell> POISON_QUILL = registerSpell(new PoisonQuillSpell());
    public static final Supplier<AbstractSpell> SPIDER_FANGS = registerSpell(new SpiderFangsSpell());
    public static final Supplier<AbstractSpell> SUMMON_POISON_VINE = registerSpell(new SummonPoisonVinesSpell());
    public static final Supplier<AbstractSpell> VITAL_BLAST = registerSpell(new VitalBlastSpell());

    //NECRO
    public static final Supplier<AbstractSpell> REAPER_ASPECT = registerSpell(new ReaperAspectSpell());
    public static final Supplier<AbstractSpell> BANSHEE_SCREAM = registerSpell(new BansheeScreamSpell());
    public static final Supplier<AbstractSpell> BONE_DAGGER = registerSpell(new BoneDaggerSpell());
    public static final Supplier<AbstractSpell> SUMMON_DEATH_KNIGHT = registerSpell(new SummonDeathKnightSpell());
    public static final Supplier<AbstractSpell> FALL_CURSE = registerSpell(new FallCurseSpell());
    public static final Supplier<AbstractSpell> LICHDOM = registerSpell(new LichdomSpell());
    public static final Supplier<AbstractSpell> LIFE_DRAIN = registerSpell(new LifeDrainSpell());
    public static final Supplier<AbstractSpell> RANCORCALL = registerSpell(new RancorCallSpell());
    public static final Supplier<AbstractSpell> SOUL_CASTING_FIELD = registerSpell(new SoulCastingFieldSpell());
    public static final Supplier<AbstractSpell> SOUL_CHAIN = registerSpell(new SoulChainSpell());
    public static final Supplier<AbstractSpell> SOUL_FIREBOLT = registerSpell(new SoulFireBoltSpell());
    public static final Supplier<AbstractSpell> SOUL_FIRE_TELEPORT = registerSpell(new SoulFireTeleportSpell());
    public static final Supplier<AbstractSpell> SOUL_SCORCH = registerSpell(new SoulScorchSpell());
    public static final Supplier<AbstractSpell> SPECTRAL_BLAST = registerSpell(new SpectralBlastSpell());
    public static final Supplier<AbstractSpell> SPIRIT_STRIKE = registerSpell(new SpiritStrikeSpell());
    public static final Supplier<AbstractSpell> STRAY_GRASP = registerSpell(new StrayGraspSpell());
    public static final Supplier<AbstractSpell> SUMMON_SOUL_WIZARD = registerSpell(new SummonSoulWizardSpell());
    public static final Supplier<AbstractSpell> VILE_SLASH = registerSpell(new VileSlashSpell());
    public static final Supplier<AbstractSpell> SUMMON_WITHER_ARMY = registerSpell(new SummonWitherArmy());
    public static final Supplier<AbstractSpell> WITHER_BOMB = registerSpell(new WitherBombSpell());
    public static final Supplier<AbstractSpell> WITHER_NOVA = registerSpell(new WitherNovaSpell());

    //TECHNOMANCY
    public static final Supplier<AbstractSpell> SPINBLADE = registerSpell(new SpinbladeSpell());
    public static final Supplier<AbstractSpell> SUMMON_DWARVEN_DRONES = registerSpell(new SummonDwarvenDronesSpell());

    private static <T extends AbstractSpell> DeferredHolder<AbstractSkill, T> registerSpell(String name, Supplier<T> skill) {
        return SPELLS.register(name, skill);
    }
}
