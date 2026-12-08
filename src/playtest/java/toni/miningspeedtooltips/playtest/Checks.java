package toni.miningspeedtooltips.playtest;

import toni.miningspeedtooltips.*;
import toni.miningspeedtooltips.platform.Platform;
import ol1v3.comparator.api.CheckSet;

/** Mining Speed Tooltips's playtest checks (`java <name>` in dev/playtest scripts). Only part of dev runs, never of the release jar. */
public final class Checks implements CheckSet {
    @Override
    public void register() {
        // held_tooltip <speed|none>: the speed of the tool in the player's hand, and that its real tooltip says so
        ol1v3.comparator.api.Checks.registerWithArgument("held_tooltip", expected -> {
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
            return ol1v3.comparator.api.Checks.result(ok, stack + ": speed " + speed + ", tooltip says " + shown);
        });
    }
}
