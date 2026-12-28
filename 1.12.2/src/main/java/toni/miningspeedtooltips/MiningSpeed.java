package toni.miningspeedtooltips;

import java.text.DecimalFormat;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.resources.I18n;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Blocks;
import net.minecraft.init.Enchantments;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemTool;
import net.minecraft.util.text.TextFormatting;

/** How fast a tool mines the blocks it is made for, and the tooltip line that says so. */
public final class MiningSpeed {
    private MiningSpeed() {
    }

    /**
     * The mining speed of a tool: that of its material, plus what Efficiency adds (level squared plus one).
     * 0 for anything that is not a mining tool (swords included).
     */
    public static float of(ItemStack stack) {
        float speed = base(stack);
        if (speed <= 0f) return 0f;

        int efficiency = EnchantmentHelper.getEnchantmentLevel(Enchantments.EFFICIENCY, stack);
        return efficiency > 0 ? speed + efficiency * efficiency + 1 : speed;
    }

    /** What the tool really mines at: tools that change their speed are not at their material's. */
    private static float base(ItemStack stack) {
        if (!(stack.getItem() instanceof ItemTool)) return 0f;

        ItemTool item = (ItemTool) stack.getItem();
        IBlockState[] samples = {Blocks.STONE.getDefaultState(), Blocks.DIRT.getDefaultState(), Blocks.LOG.getDefaultState()};
        float speed = 0f;
        for (IBlockState state : samples) speed = Math.max(speed, item.getDestroySpeed(stack, state));
        if (speed > 1f) return speed;

        try {
            return Item.ToolMaterial.valueOf(item.getToolMaterialName()).getEfficiency();
        } catch (IllegalArgumentException e) {
            return 0f; // a tool with a material name of its own
        }
    }

    public static String format(float speed) {
        return DecimalFormat.getInstance().format(speed);
    }

    /** The tooltip line, or null for an item that is not a mining tool. */
    public static String tooltipLine(ItemStack stack) {
        float speed = of(stack);
        if (speed <= 0f) return null;

        return TextFormatting.DARK_GREEN + " " + I18n.format("tooltip.miningspeedtooltips.speed", format(speed));
    }
}
