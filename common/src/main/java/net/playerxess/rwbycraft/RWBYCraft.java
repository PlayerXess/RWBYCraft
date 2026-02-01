package net.playerxess.rwbycraft;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.playerxess.rwbycraft.components.RWBYComponents;
import net.playerxess.rwbycraft.items.RWBYItems;

public final class RWBYCraft {
    public static final String MOD_ID = "rwbycraft";

    public static final Logger LOGGER = LoggerFactory.getLogger("RWBYCraft");

    public static void init() {
        RWBYItems.register();
        RWBYComponents.register();
    }
}
