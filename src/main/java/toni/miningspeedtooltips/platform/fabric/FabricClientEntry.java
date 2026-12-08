package toni.miningspeedtooltips.platform.fabric;

//? fabric {
import toni.miningspeedtooltips.MiningSpeedTooltipsClient;
import net.fabricmc.api.ClientModInitializer;

public final class FabricClientEntry implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        MiningSpeedTooltipsClient.init();
    }
}
//?}
