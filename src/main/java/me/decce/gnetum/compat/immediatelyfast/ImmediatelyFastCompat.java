package me.decce.gnetum.compat.immediatelyfast;

import me.decce.gnetum.Gnetum;
import net.minecraft.client.gui.GuiGraphics;

public class ImmediatelyFastCompat {
    public static final boolean INSTALLED = Gnetum.platform().isModLoaded("immediatelyfast");
    public static final boolean USE_BATCHING = false;

    public static void batchIfInstalled(GuiGraphics guiGraphics, Runnable runnable) {
        guiGraphics.flush();
        runnable.run();
        guiGraphics.flush();
    }

    public static void flushIfInstalledAndUsingHudBatching(GuiGraphics guiGraphics) {
        if (INSTALLED) {
            guiGraphics.flush();
        }
    }
}
