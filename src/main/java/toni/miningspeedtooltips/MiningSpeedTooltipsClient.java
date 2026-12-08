package toni.miningspeedtooltips;

import toni.miningspeedtooltips.platform.Platform;
import toni.miningspeedtooltips.playtest.PlaytestChecks;

/** Client-only setup, called by each loader's client entry after {@link MiningSpeedTooltips#init}. Never runs on a dedicated server. */
public final class MiningSpeedTooltipsClient {
    private MiningSpeedTooltipsClient() {
    }

    public static void init() {
        // Checks a playtest script can run with `java <name>` (dev/playtest/README.md). Registering is free; they only
        // run during a playtest. Add one for each feature you want checked from inside the game.
        PlaytestChecks.register("mod_loaded", () -> PlaytestChecks.result(Platform.get() != null,
            "platform " + (Platform.get() == null ? "missing" : Platform.get().loader())));
        // held_tooltip <speed|none>: the speed of the tool in the player's hand, and that its real tooltip says so
        PlaytestChecks.registerWithArgument("held_tooltip", expected -> {
            var minecraft = net.minecraft.client.Minecraft.getInstance();
            var stack = minecraft.player.getMainHandItem();
            float speed = MiningSpeed.of(stack);
            String shown = "none";
            for (var line : net.minecraft.client.gui.screens.Screen.getTooltipFromItem(minecraft, stack)) {
                String text = line.getString();
                if (text.endsWith("Mining Speed"))
                    shown = text.replace("Mining Speed", "").trim();
            }
            String want = expected.trim();
            boolean ok = shown.equals(want) && (want.equals("none") ? speed == 0f : MiningSpeed.format(speed).equals(want));
            return PlaytestChecks.result(ok, stack + ": speed " + speed + ", tooltip says " + shown);
        });
        MiningSpeedTooltips.LOG.info("{} client ready", MiningSpeedTooltips.NAME);
    }
}
