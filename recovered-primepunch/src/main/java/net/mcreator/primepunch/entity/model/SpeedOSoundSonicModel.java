/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  software.bernie.geckolib.model.GeoModel
 */
package net.mcreator.primepunch.entity.model;

import net.mcreator.primepunch.entity.SpeedOSoundSonicEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class SpeedOSoundSonicModel
extends GeoModel<SpeedOSoundSonicEntity> {
    public ResourceLocation getAnimationResource(SpeedOSoundSonicEntity entity) {
        return new ResourceLocation("primepunch", "animations/speedosoundsonic.animation.json");
    }

    public ResourceLocation getModelResource(SpeedOSoundSonicEntity entity) {
        return new ResourceLocation("primepunch", "geo/speedosoundsonic.geo.json");
    }

    public ResourceLocation getTextureResource(SpeedOSoundSonicEntity entity) {
        return new ResourceLocation("primepunch", "textures/entities/" + entity.getTexture() + ".png");
    }
}

