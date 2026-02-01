package net.playerxess.rwbycraft.items.weapons.crescentrose;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.StringRepresentable;
import org.jetbrains.annotations.NotNull;

import java.util.function.IntFunction;

public enum CrescentRoseModes implements StringRepresentable {
    SCYTHE("scythe"),
    RIFLE("rifle"),
    WARSCYTHE("warscythe");

    private final String id;

    CrescentRoseModes(String id) {
        this.id = id;
    }

    @Override
    public @NotNull String getSerializedName() {
        return this.id;
    }

    // 1. Define the IntFunction correctly (takes an ID, returns the Enum)
    public static final IntFunction<CrescentRoseModes> BY_ID = id -> values()[id % values().length];

    // 2. Standard Codec for NBT/JSON
    public static final Codec<CrescentRoseModes> CODEC = StringRepresentable.fromEnum(CrescentRoseModes::values);

    // 3. Stream Codec for Networking
    // usage: idMapper(Function<ID -> Enum>, Function<Enum -> ID>)
    public static final StreamCodec<ByteBuf, CrescentRoseModes> STREAM_CODEC =
            ByteBufCodecs.idMapper(BY_ID, CrescentRoseModes::ordinal);

    public static CrescentRoseModes next(CrescentRoseModes m) {
        return values()[(m.ordinal() + 1) % values().length];
    }
}