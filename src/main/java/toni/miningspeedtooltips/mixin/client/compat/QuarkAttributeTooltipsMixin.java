package toni.miningspeedtooltips.mixin.client.compat;

//? if forge || neoforge && <26.1 {
/*import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;
//? if forge {
import org.violetmoon.quark.content.client.resources.AttributeSlot;
//?} else {
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.component.ItemAttributeModifiers;
//?}
import org.violetmoon.quark.content.client.tooltip.AttributeTooltips;
import toni.miningspeedtooltips.compat.QuarkCompat;

// Quark (Forge 1.20.1, NeoForge 1.21.1): the mining speed goes at the end of its row of attribute icons. Skipped without Quark.
@Pseudo
@Mixin(AttributeTooltips.AttributeComponent.class)
public class QuarkAttributeTooltipsMixin {
    @Shadow(remap = false) @Final private ItemStack stack;

    //? if forge {
    // Quark ends the row with a "[+]" when an attribute has no icon: the speed goes after it
    @org.spongepowered.asm.mixin.Unique private boolean miningspeedtooltips$plusDrawn;

    @Inject(method = "renderImage", require = 0,
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphics;drawString(Lnet/minecraft/client/gui/Font;Ljava/lang/String;IIIZ)I"))
    private void miningspeedtooltips$plus(Font font, int tooltipX, int tooltipY, GuiGraphics guiGraphics, CallbackInfo ci) {
        miningspeedtooltips$plusDrawn = true;
    }

    @Inject(method = "renderImage", require = 0, locals = LocalCapture.CAPTURE_FAILSOFT,
            at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack;popPose()V"))
    private void miningspeedtooltips$draw(Font font, int tooltipX, int tooltipY, GuiGraphics guiGraphics, CallbackInfo ci,
                                          PoseStack pose, Minecraft mc, int y, AttributeSlot primarySlot, boolean showSlots, int x) {
        int plus = miningspeedtooltips$plusDrawn ? font.width("[+]") + 4 : 0;
        miningspeedtooltips$plusDrawn = false;
        QuarkCompat.onTooltip(stack, font, x + plus, tooltipY, guiGraphics);
    }
    //?} else {
    // one row per equipment slot: rowEnd and nextY are where the last row ended and where the next one would start
    @Inject(method = "renderImage", require = 0, locals = LocalCapture.CAPTURE_FAILSOFT,
            at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack;popPose()V"))
    private void miningspeedtooltips$draw(Font font, int tooltipX, int tooltipY, GuiGraphics guiGraphics, CallbackInfo ci,
                                          PoseStack pose, Minecraft mc, Player player, ItemAttributeModifiers modifiers, int rowEnd, int nextY) {
        if (QuarkCompat.showsRow(stack))
            QuarkCompat.onTooltip(stack, font, rowEnd, nextY - 9, guiGraphics);
    }
    //?}

    @Inject(method = "getWidth", require = 0, at = @At("RETURN"), cancellable = true)
    private void miningspeedtooltips$width(Font font, CallbackInfoReturnable<Integer> cir) {
        cir.setReturnValue(cir.getReturnValue() + QuarkCompat.getWidth(font, stack));
    }
}
*///?}
