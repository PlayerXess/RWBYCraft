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
import net.playerxess.rwbycraft.items.weapons.embercelica.EmberCelica;
import net.playerxess.rwbycraft.items.weapons.gambolshroud.GambolShroud;
import net.playerxess.rwbycraft.items.weapons.myrtenaster.Myrtenaster;

public class RWBYItems {

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(RWBYCraft.MODID, Registries.ITEM);

    public static final RegistrySupplier<Item> CRESCENTROSE =
            ITEMS.register(
                    "crescentrose",
                    () -> new CrescentRose(
                            new Item.Properties()
                                    .component(RWBYComponents.CRESCENTROSEMODE, CrescentRoseModes.SCYTHE)
                    )
            );

    public static final RegistrySupplier<Item> MYRTENASTER =
            ITEMS.register(
                    "myrtenaster",
                    () -> new Myrtenaster(
                            new Item.Properties()
                    )
            );

    public static final RegistrySupplier<Item> EMBERCELICA =
            ITEMS.register(
                    "embercelica",
                    () -> new EmberCelica(
                            new Item.Properties()
                    )
            );

    public static final RegistrySupplier<Item> GAMBOLSHROUD =
            ITEMS.register(
                    "gambolshroud",
                    () -> new GambolShroud(
                            new Item.Properties()
                    )
            );

    public static void register() {
        ITEMS.register();
        RWBYCraft.LOGGER.info("Registering Items...");
    }

}
