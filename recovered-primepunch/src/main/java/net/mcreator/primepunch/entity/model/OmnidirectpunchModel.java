/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  software.bernie.geckolib.model.GeoModel
 */
package net.mcreator.primepunch.entity.model;

import net.mcreator.primepunch.entity.OmnidirectpunchEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class OmnidirectpunchModel
extends GeoModel<OmnidirectpunchEntity> {
    public ResourceLocation getAnimationResource(OmnidirectpunchEntity entity) {
        return new ResourceLocation("primepunch", "animations/omni.animation.json");
    }

    public ResourceLocation getModelResource(OmnidirectpunchEntity entity) {
        return new ResourceLocation("primepunch", "geo/omni.geo.json");
    }

    public ResourceLocation getTextureResource(OmnidirectpunchEntity entity) {
        return new ResourceLocation("primepunch", "textures/entities/" + entity.getTexture() + ".png");
    }
}

