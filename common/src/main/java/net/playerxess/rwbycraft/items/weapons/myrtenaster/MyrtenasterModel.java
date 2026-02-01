package net.playerxess.rwbycraft.items.weapons.myrtenaster;

import net.minecraft.resources.ResourceLocation;
import net.playerxess.rwbycraft.RWBYCraft;
import software.bernie.geckolib.model.GeoModel;

public class MyrtenasterModel extends GeoModel<Myrtenaster> {

    @Override
    public ResourceLocation getModelResource(Myrtenaster animatable) {
        return ResourceLocation.fromNamespaceAndPath(RWBYCraft.MOD_ID, "geo/crescentrose.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(Myrtenaster animatable) {
        return ResourceLocation.fromNamespaceAndPath(RWBYCraft.MOD_ID, "textures/crescentrose.png");
    }

    @Override
    public ResourceLocation getAnimationResource(Myrtenaster animatable) {
        return ResourceLocation.fromNamespaceAndPath(RWBYCraft.MOD_ID, "animations/crescentrose.animation.json");
    }
}