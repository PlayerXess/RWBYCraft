package net.playerxess.rwbycraft.items.weapons.embercelica;

import software.bernie.geckolib.renderer.GeoItemRenderer;

public class EmberCelicaRenderer extends GeoItemRenderer<EmberCelica> {
    public <I extends EmberCelica> EmberCelicaRenderer() {
        super(new EmberCelicaModel());
    }
}
