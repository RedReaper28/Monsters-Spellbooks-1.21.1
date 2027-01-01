package net.redreaper.monsterspellbooks.item.staves.brimstone_orochi;

import io.redspace.ironsspellbooks.item.ExtendedSwordItem;
import io.redspace.ironsspellbooks.item.weapons.StaffItem;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.redreaper.monsterspellbooks.init.ModDispatcher;
import net.redreaper.monsterspellbooks.init.ModStaffMaterials;
import net.redreaper.monsterspellbooks.utils.ModRarities;

public class BrimstoneOrochiItem extends StaffItem {
    public final ModDispatcher dispatcher = new ModDispatcher();
    public BrimstoneOrochiItem() {
        super(
                new Properties()
                        .stacksTo(1)
                        .fireResistant()
                        .rarity(ModRarities.BRIMSTONE_RARITY_PROXY.getValue())
                        .attributes(ExtendedSwordItem.createAttributes(ModStaffMaterials.BRIMSTONE_OROCHI)
                        )
        );
    }

    public void inventoryTick(ItemStack stack, Level level, Entity entity, int slotId, boolean isSelected) {
        if (!level.isClientSide && entity instanceof Player player) {
            this.dispatcher.idle(player, stack);
        }
    }
}
