package toni.miningspeedtooltips;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;

/** Client-only: adds the mining speed to the tooltips of tools. */
@Mod(modid = MiningSpeedTooltips.MOD_ID, useMetadata = true, clientSideOnly = true, acceptableRemoteVersions = "*")
public final class MiningSpeedTooltips {
    public static final String MOD_ID = "miningspeedtooltips";

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register(this);
    }

    @SubscribeEvent(priority = EventPriority.LOW)
    public void onTooltip(ItemTooltipEvent event) {
        // an empty list is a hidden tooltip
        if (event.getToolTip().isEmpty()) return;
        String line = MiningSpeed.tooltipLine(event.getItemStack());
        if (line == null) return;

        // with advanced tooltips (F3+H) the item id and what follows it stay last
        ResourceLocation id = event.getItemStack().getItem().getRegistryName();
        if (id != null) {
            for (int i = event.getToolTip().size() - 1; i > 0; i--) {
                if (id.toString().equals(net.minecraft.util.text.TextFormatting.getTextWithoutFormattingCodes(event.getToolTip().get(i)))) {
                    event.getToolTip().add(i, line);
                    return;
                }
            }
        }
        event.getToolTip().add(line);
    }
}
