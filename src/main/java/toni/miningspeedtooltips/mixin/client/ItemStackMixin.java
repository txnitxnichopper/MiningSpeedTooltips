package toni.miningspeedtooltips.mixin.client;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import toni.miningspeedtooltips.MiningSpeed;
import toni.miningspeedtooltips.platform.Platform;

import java.util.List;

/** Adds the mining speed as the last line of a tool's tooltip. */
@Mixin(ItemStack.class)
public class ItemStackMixin {
    @Inject(method = "getTooltipLines", at = @At("RETURN"))
    private void miningspeedtooltips$addSpeed(CallbackInfoReturnable<List<Component>> cir) {
        List<Component> lines = cir.getReturnValue();
        // an empty list is a hidden tooltip (and cannot be added to)
        if (lines == null || lines.isEmpty())
            return;

        //? if forge || neoforge && <26.1 {
        /*// Quark shows the speed in its own row of icons: the line is then only added while shift is held
        if (Platform.get().isModLoaded("quark") && toni.miningspeedtooltips.compat.QuarkCompat.showsRow((ItemStack) (Object) this))
            return;
        *///?}

        Component line = MiningSpeed.tooltipLine((ItemStack) (Object) this);
        if (line == null)
            return;

        try {
            // with advanced tooltips (F3+H) the item id and what follows it stay last
            String id = net.minecraft.core.registries.BuiltInRegistries.ITEM.getKey(((ItemStack) (Object) this).getItem()).toString();
            for (int i = lines.size() - 1; i > 0; i--) {
                if (lines.get(i).getString().equals(id)) {
                    lines.add(i, line);
                    return;
                }
            }
            lines.add(line);
        } catch (UnsupportedOperationException ignored) {
            // another mod returned a list that cannot be changed
        }
    }
}
