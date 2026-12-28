package toni.miningspeedtooltips.mixin.client.compat;

//? if forge && >=1.19 {
/*import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import toni.miningspeedtooltips.legacy.GuiGraphics;
import net.minecraft.client.renderer.entity.ItemRenderer;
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
import vazkii.quark.content.client.resources.AttributeSlot;
import vazkii.quark.content.client.tooltip.AttributeTooltips;
import toni.miningspeedtooltips.compat.QuarkCompat;

// Quark on Forge 1.19.2: the mining speed goes at the end of its row of attribute icons. Skipped without Quark.
// Older Quark versions draw their row in another way: there the text line stays.
@Pseudo
@Mixin(AttributeTooltips.AttributeComponent.class)
public class QuarkAttributeTooltipsMixin {
    @Shadow(remap = false) @Final private ItemStack stack;

    // Quark ends the row with a "[+]" when an attribute has no icon: the speed goes after it
    @org.spongepowered.asm.mixin.Unique private boolean miningspeedtooltips$plusDrawn;

    @Inject(method = "renderImage", require = 0,
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Font;drawShadow(Lcom/mojang/blaze3d/vertex/PoseStack;Ljava/lang/String;FFI)I"))
    private void miningspeedtooltips$plus(Font font, int tooltipX, int tooltipY, PoseStack poseStack, ItemRenderer itemRenderer, int z, CallbackInfo ci) {
        miningspeedtooltips$plusDrawn = true;
    }

    @Inject(method = "renderImage", require = 0, locals = LocalCapture.CAPTURE_FAILSOFT,
            at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack;popPose()V"))
    private void miningspeedtooltips$draw(Font font, int tooltipX, int tooltipY, PoseStack poseStack, ItemRenderer itemRenderer, int z, CallbackInfo ci,
                                          Minecraft mc, int y, AttributeSlot primarySlot, boolean showSlots, int x) {
        int plus = miningspeedtooltips$plusDrawn ? font.width("[+]") + 4 : 0;
        miningspeedtooltips$plusDrawn = false;
        QuarkCompat.onTooltip(stack, font, x + plus, tooltipY, new GuiGraphics(poseStack));
    }

    @Inject(method = "getWidth", require = 0, at = @At("RETURN"), cancellable = true)
    private void miningspeedtooltips$width(Font font, CallbackInfoReturnable<Integer> cir) {
        cir.setReturnValue(cir.getReturnValue() + QuarkCompat.getWidth(font, stack));
    }
}
*///?}
