/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  software.bernie.geckolib.model.GeoModel
 */
package net.mcreator.primepunch.entity.model;

import net.mcreator.primepunch.entity.DeepSeaKingEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class DeepSeaKingModel
extends GeoModel<DeepSeaKingEntity> {
    public ResourceLocation getAnimationResource(DeepSeaKingEntity entity) {
        return new ResourceLocation("primepunch", "animations/deepseaking.animation.json");
    }

    public ResourceLocation getModelResource(DeepSeaKingEntity entity) {
        return new ResourceLocation("primepunch", "geo/deepseaking.geo.json");
    }

    public ResourceLocation getTextureResource(DeepSeaKingEntity entity) {
        return new ResourceLocation("primepunch", "textures/entities/" + entity.getTexture() + ".png");
    }
}

