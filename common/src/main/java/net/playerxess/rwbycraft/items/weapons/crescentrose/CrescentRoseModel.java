package net.playerxess.rwbycraft.items.weapons.crescentrose;

import net.minecraft.resources.ResourceLocation;
import net.playerxess.rwbycraft.RWBYCraft;
import software.bernie.geckolib.model.GeoModel;

public class CrescentRoseModel extends GeoModel<CrescentRose> {

    @Override
    public ResourceLocation getModelResource(CrescentRose animatable) {
        return ResourceLocation.fromNamespaceAndPath(RWBYCraft.MODID, "geo/crescentrose.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(CrescentRose animatable) {
        return ResourceLocation.fromNamespaceAndPath(RWBYCraft.MODID, "textures/crescentrose.png");
    }

    @Override
    public ResourceLocation getAnimationResource(CrescentRose animatable) {
        return ResourceLocation.fromNamespaceAndPath(RWBYCraft.MODID, "animations/crescentrose.animation.json");
    }
}