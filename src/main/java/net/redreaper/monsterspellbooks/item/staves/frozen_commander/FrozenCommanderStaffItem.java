package net.redreaper.monsterspellbooks.item.staves.frozen_commander;

import io.redspace.ironsspellbooks.item.ExtendedSwordItem;
import io.redspace.ironsspellbooks.item.weapons.StaffItem;
import net.acetheeldritchking.aces_spell_utils.utils.ASRarities;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.redreaper.monsterspellbooks.init.ModDispatcher;
import net.redreaper.monsterspellbooks.init.ModStaffMaterials;

public class FrozenCommanderStaffItem extends StaffItem {
    public final ModDispatcher dispatcher = new ModDispatcher();
    public FrozenCommanderStaffItem() {
        super(
                new Properties()
                        .stacksTo(1)
                        .fireResistant()
                        .rarity(ASRarities.GLACIAL_RARITY_PROXY.getValue())
                        .attributes(ExtendedSwordItem.createAttributes(ModStaffMaterials.FROZEN_COMMANDER)
                        )
        );
    }

    public void inventoryTick(ItemStack stack, Level level, Entity entity, int slotId, boolean isSelected) {
        if (!level.isClientSide && entity instanceof Player player) {
            this.dispatcher.idle(player, stack);
        }
    }
}