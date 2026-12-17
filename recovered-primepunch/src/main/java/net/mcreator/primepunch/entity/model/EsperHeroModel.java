/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  software.bernie.geckolib.model.GeoModel
 */
package net.mcreator.primepunch.entity.model;

import net.mcreator.primepunch.entity.EsperHeroEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class EsperHeroModel
extends GeoModel<EsperHeroEntity> {
    public ResourceLocation getAnimationResource(EsperHeroEntity entity) {
        return new ResourceLocation("primepunch", "animations/esperhero.animation.json");
    }

    public ResourceLocation getModelResource(EsperHeroEntity entity) {
        return new ResourceLocation("primepunch", "geo/esperhero.geo.json");
    }

    public ResourceLocation getTextureResource(EsperHeroEntity entity) {
        return new ResourceLocation("primepunch", "textures/entities/" + entity.getTexture() + ".png");
    }
}

