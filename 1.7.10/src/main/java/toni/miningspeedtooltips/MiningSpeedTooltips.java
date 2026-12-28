package toni.miningspeedtooltips;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.eventhandler.EventPriority;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;

/** Client-only: adds the mining speed to the tooltips of tools. */
@Mod(modid = MiningSpeedTooltips.MOD_ID, useMetadata = true, acceptableRemoteVersions = "*")
public final class MiningSpeedTooltips {
    public static final String MOD_ID = "miningspeedtooltips";

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register(this);
    }

    @SubscribeEvent(priority = EventPriority.LOW)
    public void onTooltip(ItemTooltipEvent event) {
        // an empty list is a hidden tooltip
        if (event.toolTip.isEmpty()) return;
        String line = MiningSpeed.tooltipLine(event.itemStack);
        if (line != null) event.toolTip.add(line);
    }
}
