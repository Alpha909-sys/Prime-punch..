/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  software.bernie.geckolib.model.GeoModel
 */
package net.mcreator.primepunch.entity.model;

import net.mcreator.primepunch.entity.MartialArtistHeroEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class MartialArtistHeroModel
extends GeoModel<MartialArtistHeroEntity> {
    public ResourceLocation getAnimationResource(MartialArtistHeroEntity entity) {
        return new ResourceLocation("primepunch", "animations/martialartist.animation.json");
    }

    public ResourceLocation getModelResource(MartialArtistHeroEntity entity) {
        return new ResourceLocation("primepunch", "geo/martialartist.geo.json");
    }

    public ResourceLocation getTextureResource(MartialArtistHeroEntity entity) {
        return new ResourceLocation("primepunch", "textures/entities/" + entity.getTexture() + ".png");
    }
}

