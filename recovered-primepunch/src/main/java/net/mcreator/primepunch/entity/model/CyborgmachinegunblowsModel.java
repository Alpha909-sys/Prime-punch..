/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  software.bernie.geckolib.constant.DataTickets
 *  software.bernie.geckolib.core.animatable.model.CoreGeoBone
 *  software.bernie.geckolib.core.animation.AnimationState
 *  software.bernie.geckolib.model.GeoModel
 *  software.bernie.geckolib.model.data.EntityModelData
 */
package net.mcreator.primepunch.entity.model;

import net.mcreator.primepunch.entity.CyborgmachinegunblowsEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.constant.DataTickets;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.model.data.EntityModelData;

public class CyborgmachinegunblowsModel
extends GeoModel<CyborgmachinegunblowsEntity> {
    public ResourceLocation getAnimationResource(CyborgmachinegunblowsEntity entity) {
        return new ResourceLocation("primepunch", "animations/machinegun.animation.json");
    }

    public ResourceLocation getModelResource(CyborgmachinegunblowsEntity entity) {
        return new ResourceLocation("primepunch", "geo/machinegun.geo.json");
    }

    public ResourceLocation getTextureResource(CyborgmachinegunblowsEntity entity) {
        return new ResourceLocation("primepunch", "textures/entities/" + entity.getTexture() + ".png");
    }

    public void setCustomAnimations(CyborgmachinegunblowsEntity animatable, long instanceId, AnimationState animationState) {
        CoreGeoBone head = this.getAnimationProcessor().getBone("Head");
        if (head != null) {
            EntityModelData entityData = (EntityModelData)animationState.getData(DataTickets.ENTITY_MODEL_DATA);
            head.setRotX(entityData.headPitch() * ((float)Math.PI / 180));
            head.setRotY(entityData.netHeadYaw() * ((float)Math.PI / 180));
        }
    }
}

