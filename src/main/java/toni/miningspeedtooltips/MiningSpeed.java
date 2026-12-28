package toni.miningspeedtooltips;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantments;

import java.text.DecimalFormat;

//? if >=1.21 {
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.component.Tool;
//?} else {
/*import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
*///?}

/** How fast a tool mines the blocks it is made for, and the tooltip line that says so. */
public final class MiningSpeed {
    private static final String LINE_KEY = "tooltip.miningspeedtooltips.speed";

    private MiningSpeed() {
    }

    /** Whether this is a line made by {@link #tooltipLine}. */
    public static boolean isTooltipLine(Object text) {
        return text instanceof Component line && line.getSiblings().size() == 1
            && line.getSiblings().get(0).getContents() instanceof net.minecraft.network.chat.contents.TranslatableContents contents
            && contents.getKey().equals(LINE_KEY);
    }

    /**
     * The mining speed of a tool: that of its material, plus what Efficiency adds (level squared plus one).
     * 0 for anything that is not a mining tool (swords included).
     */
    public static float of(ItemStack stack) {
        float speed = base(stack);
        if (speed <= 0f)
            return 0f;

        int efficiency = efficiency(stack);
        return efficiency > 0 ? speed + efficiency * efficiency + 1 : speed;
    }

    //? if >=1.21 {
    private static float base(ItemStack stack) {
        Tool tool = stack.get(DataComponents.TOOL);
        if (tool == null)
            return 0f;

        float speed = 0f;
        for (var rule : tool.rules()) {
            var tag = rule.blocks().unwrapKey();
            if (tag.isPresent() && tag.get().location().getPath().equals("sword_efficient"))
                return 0f;

            if (rule.speed().isPresent() && rule.speed().get() > speed)
                speed = rule.speed().get();
        }
        return speed;
    }

    private static int efficiency(ItemStack stack) {
        for (var entry : stack.getEnchantments().entrySet()) {
            if (entry.getKey().is(Enchantments.EFFICIENCY))
                return entry.getIntValue();
        }
        return 0;
    }
    //?} else {
    /*// what the tool really mines at: tools that change getDestroySpeed (Advanced Netherite) are not the tier's speed
    private static final net.minecraft.world.level.block.state.BlockState[] SAMPLES = {
        net.minecraft.world.level.block.Blocks.STONE.defaultBlockState(), net.minecraft.world.level.block.Blocks.DIRT.defaultBlockState(),
        net.minecraft.world.level.block.Blocks.OAK_LOG.defaultBlockState(), net.minecraft.world.level.block.Blocks.HAY_BLOCK.defaultBlockState()};

    private static float base(ItemStack stack) {
        if (!(stack.getItem() instanceof DiggerItem item))
            return 0f;

        float speed = 0f;
        for (var state : SAMPLES)
            speed = Math.max(speed, item.getDestroySpeed(stack, state));
        return speed > 1f ? speed : item.getTier().getSpeed();
    }

    private static int efficiency(ItemStack stack) {
        return EnchantmentHelper.getItemEnchantmentLevel(Enchantments.BLOCK_EFFICIENCY, stack);
    }
    *///?}

    public static String format(float speed) {
        return DecimalFormat.getInstance().format(speed);
    }

    /**
     * The tooltip line, or null for an item that is not a mining tool. With its English text as the fallback: on
     * Fabric a mod's language files are only loaded when Fabric API is installed.
     */
    public static Component tooltipLine(ItemStack stack) {
        float speed = of(stack);
        if (speed <= 0f)
            return null;

        return Component.literal(" ").append(Component.translatableWithFallback(LINE_KEY, "%s Mining Speed", format(speed)))
            .withStyle(ChatFormatting.DARK_GREEN);
    }
}
