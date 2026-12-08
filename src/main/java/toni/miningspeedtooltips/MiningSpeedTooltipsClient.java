package toni.miningspeedtooltips;

import toni.miningspeedtooltips.platform.Platform;

/** Client-only setup, called by each loader's client entry after {@link MiningSpeedTooltips#init}. Never runs on a dedicated server. */
public final class MiningSpeedTooltipsClient {
    private MiningSpeedTooltipsClient() {
    }

    public static void init() {
        MiningSpeedTooltips.LOG.info("{} client ready", MiningSpeedTooltips.NAME);
    }
}
