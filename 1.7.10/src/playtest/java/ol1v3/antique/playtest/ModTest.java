package ol1v3.antique.playtest;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumChatFormatting;

/** Real tooltips of tools, with and without Efficiency, and of things that are not tools. */
final class ModTest {
    static void client(Playtest t) {
        t.modLoaded("miningspeedtooltips");
        speed(t, "iron pickaxe", new ItemStack(Items.iron_pickaxe), "6");
        speed(t, "golden shovel", new ItemStack(Items.golden_shovel), "12");
        speed(t, "stone axe", new ItemStack(Items.stone_axe), "4");
        speed(t, "diamond pickaxe, Efficiency V", efficient(Items.diamond_pickaxe, 5), "34");
        speed(t, "diamond sword", new ItemStack(Items.diamond_sword), "none");
        speed(t, "stick", new ItemStack(Items.stick), "none");
        t.step("open tooltips", () -> {
            Minecraft.getMinecraft().displayGuiScreen(new GuiScreen() {
                @Override
                public void drawScreen(int mouseX, int mouseY, float partialTicks) {
                    drawDefaultBackground();
                    renderToolTip(new ItemStack(Items.iron_pickaxe), 10, 25);
                    renderToolTip(efficient(Items.diamond_pickaxe, 5), 180, 25);
                    renderToolTip(new ItemStack(Items.diamond_sword), 10, 120);
                }
            });
            return null;
        }).pause(10).shot("tooltips");
    }

    private static ItemStack efficient(Item item, int level) {
        ItemStack stack = new ItemStack(item);
        stack.addEnchantment(Enchantment.efficiency, level);
        return stack;
    }

    private static void speed(Playtest t, String name, ItemStack stack, String want) {
        t.step(name, () -> {
            String shown = "none";
            for (Object line : stack.getTooltip(Minecraft.getMinecraft().thePlayer, false)) {
                String text = EnumChatFormatting.getTextWithoutFormattingCodes((String) line);
                if (text.endsWith("Mining Speed")) shown = text.replace("Mining Speed", "").trim();
            }
            Playtest.same(want, shown, "speed in the tooltip");
            return shown;
        });
    }
}
