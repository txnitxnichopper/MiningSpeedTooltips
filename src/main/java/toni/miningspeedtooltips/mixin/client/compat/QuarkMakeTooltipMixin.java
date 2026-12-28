package toni.miningspeedtooltips.mixin.client.compat;

//? if forge && >=1.19 {
/*import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import vazkii.quark.content.client.tooltip.AttributeTooltips;
import net.minecraftforge.client.event.RenderTooltipEvent;
import toni.miningspeedtooltips.compat.QuarkCompat;

// Where Quark adds its row of attribute icons to a tooltip: the text line goes when the row is there. Skipped without Quark.
@Pseudo
@Mixin(value = AttributeTooltips.class, remap = false)
public class QuarkMakeTooltipMixin {
    @Inject(method = "makeTooltip", require = 0, at = @At("RETURN"))
    private static void miningspeedtooltips$dropLine(RenderTooltipEvent.GatherComponents event, CallbackInfo ci) {
        QuarkCompat.dropLine(event.getItemStack(), event.getTooltipElements());
    }
}
*///?}
