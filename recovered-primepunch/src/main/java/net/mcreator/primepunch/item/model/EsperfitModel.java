/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  software.bernie.geckolib.model.GeoModel
 */
package net.mcreator.primepunch.item.model;

import net.mcreator.primepunch.item.EsperfitItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class EsperfitModel
extends GeoModel<EsperfitItem> {
    public ResourceLocation getAnimationResource(EsperfitItem object) {
        return new ResourceLocation("primepunch", "animations/tatsufit.animation.json");
    }

    public ResourceLocation getModelResource(EsperfitItem object) {
        return new ResourceLocation("primepunch", "geo/tatsufit.geo.json");
    }

    public ResourceLocation getTextureResource(EsperfitItem object) {
        return new ResourceLocation("primepunch", "textures/item/tatsufit.png");
    }
}

