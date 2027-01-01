package net.redreaper.monsterspellbooks.item.weapons.crescent_blood_rose;

import io.redspace.ironsspellbooks.data.AffinityData;
import io.redspace.ironsspellbooks.item.ExtendedSwordItem;
import io.redspace.ironsspellbooks.registries.ComponentRegistry;
import io.redspace.skillcasting.skill.SkillData;
import net.acetheeldritchking.aces_spell_utils.utils.ASRarities;
import net.redreaper.monsterspellbooks.init.ModExtendedWeaponTiers;
import net.redreaper.monsterspellbooks.init.ModSpellRegistry;
import net.redreaper.monsterspellbooks.utils.ModRarities;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.*;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.Map;


public class CrescentBloodRoseItem extends ExtendedSwordItem implements GeoItem {
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private static final RawAnimation IDLE_ANIMATION = RawAnimation.begin().thenLoop("idle");
    private final AnimationController<CrescentBloodRoseItem> animationController = new AnimationController<>(this, "controller", 0, this::predicate);

    public CrescentBloodRoseItem() {
        super(
                ModExtendedWeaponTiers.SANGUINITE,ExtendedSwordItem.imbued(
                                new Properties()
                                        .stacksTo(1)
                                        .fireResistant()
                                        .rarity(ASRarities.ACCURSED_RARITY_PROXY.getValue())
                                        .fireResistant()
                                        .attributes(ExtendedSwordItem.createAttributes(ModExtendedWeaponTiers.SANGUINITE)),
                                new SkillData(ModSpellRegistry.RIPTIDE_DASH, 6)).
                        component(ComponentRegistry.AFFINITY_COMPONENT.get(), AffinityData.ofHolders(Map.of(ModSpellRegistry.BLOOD_PIERCE, 1))));

    }


    public void registerControllers(AnimatableManager.ControllerRegistrar controllerRegistrar) {
    }

    private PlayState predicate(AnimationState<CrescentBloodRoseItem> event) {
        event.getController().setAnimation(IDLE_ANIMATION);
        return PlayState.CONTINUE;
    }

    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }


}
