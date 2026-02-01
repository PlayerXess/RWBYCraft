package net.playerxess.rwbycraft.items;

import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;

import net.minecraft.world.item.Item;
import net.minecraft.core.registries.Registries;

import net.playerxess.rwbycraft.RWBYCraft;
import net.playerxess.rwbycraft.components.RWBYComponents;
import net.playerxess.rwbycraft.items.custom.Dust;
import net.playerxess.rwbycraft.items.weapons.crescentrose.CrescentRose;
import net.playerxess.rwbycraft.items.weapons.crescentrose.CrescentRoseModes;

public class RWBYItems {

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(RWBYCraft.MOD_ID, Registries.ITEM);

    public static final RegistrySupplier<Item> CRESCENT_ROSE =
            ITEMS.register(
                    "crescentrose",
                    () -> new CrescentRose(
                            new Item.Properties()
                                    .component(RWBYComponents.CRESCENT_ROSE_MODE, CrescentRoseModes.SCYTHE)
                    )
            );



    public static void register() {
        ITEMS.register();
        RWBYCraft.LOGGER.info("Registering Items...");
    }

}
