package toni.miningspeedtooltips.playtest;

//? if forge && >=1.19 {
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
            public void render(com.mojang.blaze3d.vertex.PoseStack pose, int mouseX, int mouseY, float partial) {
                for (int i = 0; i < stacks.size(); i++)
                    renderTooltip(pose, stacks.get(i), 20, 30 + i * 50);
            }
        });
        // also while Quark's own switch says off (1.21.1 draws the row all the same): the row is what counts
        boolean before = vazkii.quark.content.client.module.ImprovedTooltipsModule.staticEnabled;
        boolean line = quarkLine(stacks.get(0));
        vazkii.quark.content.client.module.ImprovedTooltipsModule.staticEnabled = false;
        line |= quarkLine(stacks.get(0));
        vazkii.quark.content.client.module.ImprovedTooltipsModule.staticEnabled = before;
        return ol1v3.comparator.api.Checks.result(Platform.get().isModLoaded("quark") && !line, line ? "still a text line" : "no text line");
    }

    private static boolean quarkLine(net.minecraft.world.item.ItemStack stack) {
        var elements = new java.util.ArrayList<com.mojang.datafixers.util.Either<net.minecraft.network.chat.FormattedText, net.minecraft.world.inventory.tooltip.TooltipComponent>>();
        for (var line : Checks.lines(net.minecraft.client.Minecraft.getInstance(), stack))
            elements.add(com.mojang.datafixers.util.Either.left(line));
        // Quark's own step on a tooltip that is about to be drawn
        vazkii.quark.content.client.tooltip.AttributeTooltips.makeTooltip(
            new net.minecraftforge.client.event.RenderTooltipEvent.GatherComponents(stack, 400, 240, elements, 400));
        boolean row = elements.stream().anyMatch(e -> e.right().isPresent());
        // the row or the line, never both and never neither
        return row == elements.stream().anyMatch(e -> e.left().filter(MiningSpeed::isTooltipLine).isPresent());
    }
}
*///?}
