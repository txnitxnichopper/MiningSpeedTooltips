package toni.miningspeedtooltips.compat;

//? if forge || neoforge && <26.1 {
/*import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
//? if forge {
import org.violetmoon.quark.base.QuarkClient;
//?} else {
import org.violetmoon.quark.catnip.animation.AnimationTickHolder;
//?}
import org.violetmoon.quark.content.client.module.ImprovedTooltipsModule;
import toni.miningspeedtooltips.MiningSpeed;

import static org.violetmoon.quark.content.client.tooltip.AttributeTooltips.TEXTURE_DOWNGRADE;
import static org.violetmoon.quark.content.client.tooltip.AttributeTooltips.TEXTURE_UPGRADE;

// Quark's Improved Tooltips draw a row of attribute icons: the mining speed is added to it, with Quark's own
// better / worse arrow compared to the tool in the main hand. Only loaded when Quark is installed.
public class QuarkCompat {
    // Whether Quark draws its row of icons for this item now, so that the speed needs no line of its own.
    public static boolean showsRow(ItemStack stack) {
        if (!ImprovedTooltipsModule.staticEnabled || !ImprovedTooltipsModule.attributeTooltips || Screen.hasShiftDown())
            return false;

        //? if >=1.21 {
        var modifiers = stack.getAttributeModifiers();
        return modifiers.showInTooltip() && !modifiers.modifiers().isEmpty();
        //?} else {
        return true;
        //?}
    }

    private static float ticks() {
        //? if forge {
        return QuarkClient.ticker.total;
        //?} else {
        return AnimationTickHolder.getTicks(true);
        //?}
    }

    public static void onTooltip(ItemStack stack, Font font, int x, int y, GuiGraphics graphics) {
        float speed = MiningSpeed.of(stack);
        if (speed <= 0f)
            return;

        String value = MiningSpeed.format(speed);
        graphics.drawString(font, "\u2733", x, y, -1);

        if (ImprovedTooltipsModule.showUpgradeStatus) {
            var mc = Minecraft.getInstance();
            if (mc.player == null)
                return;

            ItemStack equipped = mc.player.getItemBySlot(EquipmentSlot.MAINHAND);
            float otherSpeed = MiningSpeed.of(equipped);
            if (otherSpeed > 0f) {
                ChatFormatting color = otherSpeed == speed ? ChatFormatting.WHITE : (otherSpeed > speed ? ChatFormatting.RED : ChatFormatting.GREEN);
                if (color != ChatFormatting.WHITE) {
                    int xp = x - 3;
                    int yp = y - 2;
                    if (ImprovedTooltipsModule.animateUpDownArrows && ticks() % 20.0F < 10.0F)
                        ++yp;

                    graphics.blit(color == ChatFormatting.RED ? TEXTURE_DOWNGRADE : TEXTURE_UPGRADE, xp, yp, 0.0F, 0.0F, 13, 13, 13, 13);
                }

                graphics.drawString(font, Component.literal(value).withStyle(color), x + 10, y, -1);
                return;
            }
        }

        graphics.drawString(font, value, x + 10, y, -1);
    }

    public static int getWidth(Font font, ItemStack stack) {
        float speed = MiningSpeed.of(stack);
        return speed <= 0f ? 0 : font.width(MiningSpeed.format(speed)) + 10 + 8;
    }
}
*///?}
