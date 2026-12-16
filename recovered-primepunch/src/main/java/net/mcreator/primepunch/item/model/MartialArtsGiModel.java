/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  software.bernie.geckolib.model.GeoModel
 */
package net.mcreator.primepunch.item.model;

import net.mcreator.primepunch.item.MartialArtsGiItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class MartialArtsGiModel
extends GeoModel<MartialArtsGiItem> {
    public ResourceLocation getAnimationResource(MartialArtsGiItem object) {
        return new ResourceLocation("primepunch", "animations/martialartgithing.animation.json");
    }

    public ResourceLocation getModelResource(MartialArtsGiItem object) {
        return new ResourceLocation("primepunch", "geo/martialartgithing.geo.json");
    }

    public ResourceLocation getTextureResource(MartialArtsGiItem object) {
        return new ResourceLocation("primepunch", "textures/item/martialartgi.png");
    }
}

