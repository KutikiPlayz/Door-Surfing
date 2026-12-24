package kutikiplayz.doorsurfing.client.model.geom;

import kutikiplayz.doorsurfing.DoorSurfing;
import kutikiplayz.doorsurfing.client.renderer.entity.layers.SurfedDoorModel;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.builders.CubeDeformation;

public class DoorSurfLayerDefinitions {
    public static ModelLayerLocation SURFED_DOOR = register("surfed_door", () -> SurfedDoorModel.createDoorLayer(CubeDeformation.NONE));

    private static ModelLayerLocation register(String id, ModelLayerRegistry.TexturedLayerDefinitionProvider supplier) {
        ModelLayerLocation modelLayerLocation = new ModelLayerLocation(DoorSurfing.id(id), "main");
        ModelLayerRegistry.registerModelLayer(modelLayerLocation, supplier);
        return modelLayerLocation;
    }

    public static void registerLayerDefinitions() {}
}
