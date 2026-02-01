package net.playerxess.rwbycraft.items.weapons.myrtenaster;

import software.bernie.geckolib.renderer.GeoItemRenderer;

public class MyrtenasterRenderer extends GeoItemRenderer<Myrtenaster> {
    public <I extends Myrtenaster> MyrtenasterRenderer() {
        super(new MyrtenasterModel());
    }
}
