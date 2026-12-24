package kutikiplayz.doorsurfing.mixin;

import kutikiplayz.doorsurfing.extension.DoorSurfAvatarRenderState;
import net.minecraft.client.renderer.block.BlockModelRenderState;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(AvatarRenderState.class)
public abstract class AvatarRenderStateMixin implements DoorSurfAvatarRenderState {
    @Unique private final BlockModelRenderState surfedDoorBottom = new BlockModelRenderState();
    @Unique private final BlockModelRenderState surfedDoorTop = new BlockModelRenderState();
    @Override public BlockModelRenderState doorsurfing$getSurfedDoorBottom() { return surfedDoorBottom; }
    @Override public BlockModelRenderState doorsurfing$getSurfedDoorTop() { return surfedDoorTop; }
}
