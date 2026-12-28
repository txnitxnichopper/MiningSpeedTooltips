package ol1v3.antique.playtest;

import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.init.Enchantments;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.TextFormatting;

/** Real tooltips of tools, with and without Efficiency, and of things that are not tools. */
final class ModTest {
    static void client(Playtest t) {
        t.modLoaded("miningspeedtooltips");
        speed(t, "iron pickaxe", new ItemStack(Items.IRON_PICKAXE), "6");
        speed(t, "golden shovel", new ItemStack(Items.GOLDEN_SHOVEL), "12");
        speed(t, "stone axe", new ItemStack(Items.STONE_AXE), "4");
        speed(t, "diamond pickaxe, Efficiency V", efficient(Items.DIAMOND_PICKAXE, 5), "34");
        speed(t, "diamond sword", new ItemStack(Items.DIAMOND_SWORD), "none");
        speed(t, "stick", new ItemStack(Items.STICK), "none");
        t.step("advanced tooltip: speed before the id", () -> {
            List<String> lines = new ItemStack(Items.IRON_PICKAXE).getTooltip(Minecraft.getMinecraft().player, ITooltipFlag.TooltipFlags.ADVANCED);
            int speed = -1, id = -1;
            for (int i = 0; i < lines.size(); i++) {
                String text = TextFormatting.getTextWithoutFormattingCodes(lines.get(i));
                if (text.endsWith("Mining Speed")) speed = i;
                if (text.equals("minecraft:iron_pickaxe")) id = i;
            }
            Playtest.check(speed > 0 && id > speed, "speed line " + speed + ", id line " + id);
            return lines.toString();
        });
        t.step("open tooltips", () -> {
            Minecraft.getMinecraft().displayGuiScreen(new GuiScreen() {
                @Override
                public void drawScreen(int mouseX, int mouseY, float partialTicks) {
                    drawDefaultBackground();
                    renderToolTip(new ItemStack(Items.IRON_PICKAXE), 10, 25);
                    renderToolTip(efficient(Items.DIAMOND_PICKAXE, 5), 180, 25);
                    renderToolTip(new ItemStack(Items.DIAMOND_SWORD), 10, 120);
                }
            });
            return null;
        }).pause(10).shot("tooltips");
    }

    private static ItemStack efficient(Item item, int level) {
        ItemStack stack = new ItemStack(item);
        stack.addEnchantment(Enchantments.EFFICIENCY, level);
        return stack;
    }

    private static void speed(Playtest t, String name, ItemStack stack, String want) {
        t.step(name, () -> {
            String shown = "none";
            for (String line : stack.getTooltip(Minecraft.getMinecraft().player, ITooltipFlag.TooltipFlags.NORMAL)) {
                String text = TextFormatting.getTextWithoutFormattingCodes(line);
                if (text.endsWith("Mining Speed")) shown = text.replace("Mining Speed", "").trim();
            }
            Playtest.same(want, shown, "speed in the tooltip");
            return shown;
        });
    }
}
