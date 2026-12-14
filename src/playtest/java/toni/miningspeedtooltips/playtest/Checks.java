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

        //? if forge || neoforge && <26.1 {
        /*// quark_row: opens a screen with the tooltips of the held tool, a better and a worse one and a sword; with Quark
        // installed the speed is no text line
        ol1v3.comparator.api.Checks.register("quark_row", () -> {
            var minecraft = net.minecraft.client.Minecraft.getInstance();
            var stacks = java.util.List.of(minecraft.player.getMainHandItem(), new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.NETHERITE_PICKAXE),
                new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.STONE_PICKAXE), new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.IRON_SWORD));
            minecraft.setScreen(new net.minecraft.client.gui.screens.Screen(net.minecraft.network.chat.Component.literal("Quark")) {
                @Override
                public void render(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partial) {
                    for (int i = 0; i < stacks.size(); i++)
                        graphics.renderTooltip(font, stacks.get(i), 20, 30 + i * 50);
                }
            });
            boolean line = net.minecraft.client.gui.screens.Screen.getTooltipFromItem(minecraft, stacks.get(0)).stream()
                .anyMatch(l -> l.getString().endsWith("Mining Speed"));
            return ol1v3.comparator.api.Checks.result(Platform.get().isModLoaded("quark") && !line, line ? "still a text line" : "no text line");
        });
        *///?}
    }
}
