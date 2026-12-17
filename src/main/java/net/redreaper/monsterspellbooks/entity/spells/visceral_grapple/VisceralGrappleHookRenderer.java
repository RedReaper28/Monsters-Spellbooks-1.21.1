package net.redreaper.monsterspellbooks.entity.spells.visceral_grapple;

import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.redreaper.monsterspellbooks.MonstersSpellbooks;

@OnlyIn(Dist.CLIENT)
public class VisceralGrappleHookRenderer extends EntityRenderer<VisceralGrappleHookEntity> {
    public static final ResourceLocation HOOK_TEXTURE = MonstersSpellbooks.id("textures/entity/visceral_grapple/visceral_chain_hook.png");

    public VisceralGrappleHookRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.shadowRadius = 0f;
    }

    @Override
    public ResourceLocation getTextureLocation(VisceralGrappleHookEntity entity) {
        return HOOK_TEXTURE;
    }
}
