package net.playerxess.rwbycraft.items.weapons.embercelica;

import net.minecraft.resources.ResourceLocation;
import net.playerxess.rwbycraft.RWBYCraft;
import software.bernie.geckolib.model.GeoModel;

public class EmberCelicaModel extends GeoModel<EmberCelica> {

    @Override
    public ResourceLocation getModelResource(EmberCelica animatable) {
        return ResourceLocation.fromNamespaceAndPath(RWBYCraft.MODID, "geo/embercelica.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(EmberCelica animatable) {
        return ResourceLocation.fromNamespaceAndPath(RWBYCraft.MODID, "textures/embercelica.png");
    }

    @Override
    public ResourceLocation getAnimationResource(EmberCelica animatable) {
        return ResourceLocation.fromNamespaceAndPath(RWBYCraft.MODID, "animations/embercelica.animation.json");
    }
}