package net.playerxess.rwbycraft.items.weapons.gambolshroud;

import software.bernie.geckolib.renderer.GeoItemRenderer;

public class GambolShroudRenderer extends GeoItemRenderer<GambolShroud> {
    public <I extends GambolShroud> GambolShroudRenderer() {
        super(new GambolShroudModel());
    }
}
