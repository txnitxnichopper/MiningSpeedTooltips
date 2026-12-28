package toni.miningspeedtooltips.playtest;

//? if forge || neoforge && <26.1 {
/*import toni.miningspeedtooltips.MiningSpeed;
import toni.miningspeedtooltips.platform.Platform;

// The checks that use Quark's classes: apart from Checks, which has to load without Quark too.
final class QuarkChecks {
    static ol1v3.comparator.api.Checks.Result row() {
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
        // also while Quark's own switch says off (1.21.1 draws the row all the same): the row is what counts
        boolean before = org.violetmoon.quark.content.client.module.ImprovedTooltipsModule.staticEnabled;
        boolean line = quarkLine(stacks.get(0));
        org.violetmoon.quark.content.client.module.ImprovedTooltipsModule.staticEnabled = false;
        line |= quarkLine(stacks.get(0));
        org.violetmoon.quark.content.client.module.ImprovedTooltipsModule.staticEnabled = before;
        //? if >=1.21 {
        // hidden attributes: Quark's row has no height, the text line stays beside it
        var hidden = stacks.get(1).copy();
        hidden.set(net.minecraft.core.component.DataComponents.ATTRIBUTE_MODIFIERS, hidden.getAttributeModifiers().withTooltip(false));
        if (!quarkLine(hidden))
            return ol1v3.comparator.api.Checks.result(false, "hidden attributes: no text line");
        //?}
        return ol1v3.comparator.api.Checks.result(Platform.get().isModLoaded("quark") && !line, line ? "still a text line" : "no text line");
    }

    private static boolean quarkLine(net.minecraft.world.item.ItemStack stack) {
        var elements = new java.util.ArrayList<com.mojang.datafixers.util.Either<net.minecraft.network.chat.FormattedText, net.minecraft.world.inventory.tooltip.TooltipComponent>>();
        for (var line : net.minecraft.client.gui.screens.Screen.getTooltipFromItem(net.minecraft.client.Minecraft.getInstance(), stack))
            elements.add(com.mojang.datafixers.util.Either.left(line));
        // Quark's own step on a tooltip that is about to be drawn
        org.violetmoon.quark.content.client.tooltip.AttributeTooltips.makeTooltip(new org.violetmoon.zeta.client.event.play.ZGatherTooltipComponents() {
            public net.minecraft.world.item.ItemStack getItemStack() { return stack; }
            public int getScreenWidth() { return 400; }
            public int getScreenHeight() { return 240; }
            public java.util.List<com.mojang.datafixers.util.Either<net.minecraft.network.chat.FormattedText, net.minecraft.world.inventory.tooltip.TooltipComponent>> getTooltipElements() { return elements; }
            public int getMaxWidth() { return 400; }
            public void setMaxWidth(int width) { }
        });
        boolean row = elements.stream().anyMatch(e -> e.right().isPresent());
        // the row or the line, never both and never neither
        return row == elements.stream().anyMatch(e -> e.left().filter(MiningSpeed::isTooltipLine).isPresent());
    }
}
*///?}
