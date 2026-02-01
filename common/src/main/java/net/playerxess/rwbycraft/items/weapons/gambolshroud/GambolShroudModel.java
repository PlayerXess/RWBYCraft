package net.playerxess.rwbycraft.items.weapons.gambolshroud;

import net.minecraft.resources.ResourceLocation;
import net.playerxess.rwbycraft.RWBYCraft;
import software.bernie.geckolib.model.GeoModel;

public class GambolShroudModel extends GeoModel<GambolShroud> {

    @Override
    public ResourceLocation getModelResource(GambolShroud animatable) {
        return ResourceLocation.fromNamespaceAndPath(RWBYCraft.MODID, "geo/gambolshroud.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(GambolShroud animatable) {
        return ResourceLocation.fromNamespaceAndPath(RWBYCraft.MODID, "textures/gambolshroud.png");
    }

    @Override
    public ResourceLocation getAnimationResource(GambolShroud animatable) {
        return ResourceLocation.fromNamespaceAndPath(RWBYCraft.MODID, "animations/gambolshroud.animation.json");
    }
}