package kutikiplayz.doorsurfing.mixin;

import kutikiplayz.doorsurfing.client.renderer.entity.layers.SurfedDoorRenderLayer;
import kutikiplayz.doorsurfing.extension.DoorSurfAvatarRenderState;
import net.minecraft.client.entity.ClientAvatarEntity;
import net.minecraft.client.renderer.block.BlockModelResolver;
import net.minecraft.client.renderer.block.model.BlockDisplayContext;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AvatarRenderer.class)
public abstract class AvatarRendererMixin<AvatarlikeEntity extends Avatar & ClientAvatarEntity> {
    @Unique private BlockModelResolver blockModelResolver;
    @Inject(method = "<init>", at = @At("TAIL"))
    private void onInit(EntityRendererProvider.Context context, boolean slimSteve, CallbackInfo ci) {
        this.blockModelResolver = context.getBlockModelResolver();
        ((LivingEntityRendererAccessor) this).addRenderLayer(new SurfedDoorRenderLayer((AvatarRenderer) (Object) this, context.getModelSet()));
    }

    @Inject(method = "extractRenderState(Lnet/minecraft/world/entity/Avatar;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;F)V", at = @At("TAIL"))
    private void updateSurfedDoor(AvatarlikeEntity entity, AvatarRenderState state, float partialTicks, CallbackInfo ci) {
        if (!(entity instanceof Player player)) return;

        ItemStack heldStack = player.getMainHandItem();
        if (heldStack.getItem() instanceof BlockItem heldItem && heldItem.getBlock() instanceof DoorBlock doorBlock) {
            this.blockModelResolver.update(
                    ((DoorSurfAvatarRenderState) state).doorsurfing$getSurfedDoorBottom(),
                    doorBlock.defaultBlockState(),
                    BlockDisplayContext.create()
            );
            this.blockModelResolver.update(
                    ((DoorSurfAvatarRenderState) state).doorsurfing$getSurfedDoorTop(),
                    doorBlock.defaultBlockState().setValue(DoorBlock.HALF, DoubleBlockHalf.UPPER),
                    BlockDisplayContext.create()
            );
        } else {
            ((DoorSurfAvatarRenderState) state).doorsurfing$getSurfedDoorBottom().clear();
            ((DoorSurfAvatarRenderState) state).doorsurfing$getSurfedDoorTop().clear();
        }
    }
}
