package net.playerxess.rwbycraft.components;

import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.playerxess.rwbycraft.RWBYCraft;
import net.playerxess.rwbycraft.items.weapons.crescentrose.CrescentRoseModes;

import java.util.function.UnaryOperator;

public class RWBYComponents {

    public static final DataComponentType<CrescentRoseModes> CRESCENT_ROSE_MODE =
            register("crescent_rose_mode", builder -> builder
                    .persistent(CrescentRoseModes.CODEC) // Saves to NBT/Disk
                    .networkSynchronized(CrescentRoseModes.STREAM_CODEC)); // Syncs to Client (Crucial for Animation!)

    // I corrected the name "coordinates" to "crescent_rose_mode" assuming that was a copy-paste error
    private static <T> DataComponentType<T> register(String name, UnaryOperator<DataComponentType.Builder<T>> builderOperator) {
        return Registry.register(BuiltInRegistries.DATA_COMPONENT_TYPE, ResourceLocation.fromNamespaceAndPath(RWBYCraft.MOD_ID, name),
                builderOperator.apply(DataComponentType.builder()).build());
    }

    public static void register() {
        RWBYCraft.LOGGER.info("Registering Data Types...");
    }
}