package net.playerxess.rwbycraft.items.weapons.myrtenaster;

import net.minecraft.resources.ResourceLocation;
import net.playerxess.rwbycraft.RWBYCraft;
import software.bernie.geckolib.model.GeoModel;

public class MyrtenasterModel extends GeoModel<Myrtenaster> {

    @Override
    public ResourceLocation getModelResource(Myrtenaster animatable) {
        return ResourceLocation.fromNamespaceAndPath(RWBYCraft.MODID, "geo/crescentrose.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(Myrtenaster animatable) {
        return ResourceLocation.fromNamespaceAndPath(RWBYCraft.MODID, "textures/crescentrose.png");
    }

    @Override
    public ResourceLocation getAnimationResource(Myrtenaster animatable) {
        return ResourceLocation.fromNamespaceAndPath(RWBYCraft.MODID, "animations/crescentrose.animation.json");
    }
}