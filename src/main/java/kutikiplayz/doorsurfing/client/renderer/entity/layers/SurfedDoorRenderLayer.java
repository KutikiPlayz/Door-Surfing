package kutikiplayz.doorsurfing.client.renderer.entity.layers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import kutikiplayz.doorsurfing.client.model.geom.DoorSurfLayerDefinitions;
import kutikiplayz.doorsurfing.extension.DoorSurfAvatarRenderState;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.BlockModelRenderState;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import org.jspecify.annotations.NonNull;

public class SurfedDoorRenderLayer extends RenderLayer<AvatarRenderState, SurfedDoorModel> {
    private final SurfedDoorModel model;
    public SurfedDoorRenderLayer(RenderLayerParent<AvatarRenderState, SurfedDoorModel> renderer, EntityModelSet models) {
        super(renderer);
        this.model = new SurfedDoorModel(models.bakeLayer(DoorSurfLayerDefinitions.SURFED_DOOR));
    }

    @Override public void submit(
            @NonNull PoseStack poseStack,
            @NonNull SubmitNodeCollector submitNodeCollector,
            int lightCoords,
            @NonNull AvatarRenderState state,
            float yRot,
            float xRot
    ) {
        BlockModelRenderState surfedDoorBottom = ((DoorSurfAvatarRenderState) state).doorsurfing$getSurfedDoorBottom();
        BlockModelRenderState surfedDoorTop = ((DoorSurfAvatarRenderState) state).doorsurfing$getSurfedDoorTop();
        if (surfedDoorBottom.isEmpty() || surfedDoorTop.isEmpty()) return;

        poseStack.pushPose();

        this.model.setupAnim(state);
        this.model.door.translateAndRotate(poseStack);

        poseStack.pushPose();
        poseStack.scale(-1f, -1f, 1f);
        poseStack.rotateDegrees(Axis.XP, -90f);
        poseStack.translate(-.5f, -1f, -.90625f);
        surfedDoorBottom.submit(poseStack, submitNodeCollector, lightCoords, OverlayTexture.NO_OVERLAY, state.outlineColor);
        poseStack.translate(0f, 1f, 0f);
        surfedDoorTop.submit(poseStack, submitNodeCollector, lightCoords, OverlayTexture.NO_OVERLAY, state.outlineColor);
        poseStack.popPose();

        poseStack.popPose();
    }
}
