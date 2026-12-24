package kutikiplayz.doorsurfing.client;

import kutikiplayz.doorsurfing.client.model.geom.DoorSurfLayerDefinitions;
import net.fabricmc.api.ClientModInitializer;

public class DoorSurfingClient implements ClientModInitializer {
    @Override public void onInitializeClient() {
        DoorSurfLayerDefinitions.registerLayerDefinitions();
    }
}
