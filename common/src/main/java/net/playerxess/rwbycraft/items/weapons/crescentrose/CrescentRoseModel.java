package net.playerxess.rwbycraft.items.weapons.crescentrose;

import net.minecraft.resources.ResourceLocation;
import net.playerxess.rwbycraft.RWBYCraft;
import software.bernie.geckolib.model.GeoModel;

public class CrescentRoseModel extends GeoModel<CrescentRose> {

    @Override
    public ResourceLocation getModelResource(CrescentRose animatable) {
        return ResourceLocation.fromNamespaceAndPath(RWBYCraft.MOD_ID, "geo/crescentrose.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(CrescentRose animatable) {
        return ResourceLocation.fromNamespaceAndPath(RWBYCraft.MOD_ID, "textures/crescentrose.png");
    }

    @Override
    public ResourceLocation getAnimationResource(CrescentRose animatable) {
        return ResourceLocation.fromNamespaceAndPath(RWBYCraft.MOD_ID, "animations/crescentrose.animation.json");
    }
}