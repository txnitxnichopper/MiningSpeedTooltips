package toni.miningspeedtooltips;

import toni.miningspeedtooltips.platform.Platform;
import toni.miningspeedtooltips.playtest.PlaytestBoot;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Common entry point. Every loader's entry class (platform/<loader>) calls {@link #init} first, on the client and on
 * a dedicated server. Keep loader-specific code out of here: ask {@link Platform#get()} for what differs.
 */
public final class MiningSpeedTooltips {
    public static final String MOD_ID = "miningspeedtooltips";
    public static final String NAME = "Mining Speed Tooltips";
    public static final Logger LOG = LoggerFactory.getLogger(NAME);

    private MiningSpeedTooltips() {
    }

    public static void init(Platform platform) {
        Platform.set(platform);
        PlaytestBoot.init();
        LOG.info("{} loaded on {}", NAME, platform.loader());
    }
}
