package kutikiplayz.doorsurfing.client.renderer.entity.layers;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import org.jspecify.annotations.NonNull;

public class SurfedDoorModel extends PlayerModel {
    public final ModelPart door;

    public SurfedDoorModel(final ModelPart root) {
        super(root, false);
        this.door = root.getChild("door");
    }

    public static LayerDefinition createDoorLayer(final CubeDeformation scale) {
        MeshDefinition mesh = createMesh(scale, false);
        PartDefinition root = mesh.getRoot().clearRecursively();

        root.addOrReplaceChild("door", CubeListBuilder.create(), PartPose.offset(0f, 24f, 0f));

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override public void setupAnim(@NonNull AvatarRenderState state) {
        super.setupAnim(state);
    }
}
