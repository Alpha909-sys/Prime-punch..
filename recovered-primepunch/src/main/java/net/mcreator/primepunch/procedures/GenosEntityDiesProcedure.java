/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.item.ItemEntity
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.ItemLike
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.LevelAccessor
 */
package net.mcreator.primepunch.procedures;

import net.mcreator.primepunch.PrimepunchMod;
import net.mcreator.primepunch.init.PrimepunchModItems;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;

public class GenosEntityDiesProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z) {
        PrimepunchMod.queueServerWork(20, () -> {
            ItemEntity entityToSpawn;
            ServerLevel _level;
            if (world instanceof ServerLevel) {
                _level = (ServerLevel)world;
                entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)PrimepunchModItems.S_CLASS_CARD.get()));
                entityToSpawn.m_32010_(10);
                _level.m_7967_((Entity)entityToSpawn);
            }
            if (world instanceof ServerLevel) {
                _level = (ServerLevel)world;
                entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)PrimepunchModItems.CYBORG_CORE.get()));
                entityToSpawn.m_32010_(10);
                _level.m_7967_((Entity)entityToSpawn);
            }
            if (Math.random() < 0.5 && world instanceof ServerLevel) {
                _level = (ServerLevel)world;
                entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)PrimepunchModItems.GENOS_ARMOR_HELMET.get()));
                entityToSpawn.m_32010_(10);
                _level.m_7967_((Entity)entityToSpawn);
            }
            if (Math.random() < 0.5 && world instanceof ServerLevel) {
                _level = (ServerLevel)world;
                entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)PrimepunchModItems.GENOS_ARMOR_CHESTPLATE.get()));
                entityToSpawn.m_32010_(10);
                _level.m_7967_((Entity)entityToSpawn);
            }
            if (Math.random() < 0.5 && world instanceof ServerLevel) {
                _level = (ServerLevel)world;
                entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)PrimepunchModItems.GENOS_ARMOR_LEGGINGS.get()));
                entityToSpawn.m_32010_(10);
                _level.m_7967_((Entity)entityToSpawn);
            }
            if (Math.random() < 0.5 && world instanceof ServerLevel) {
                _level = (ServerLevel)world;
                entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)PrimepunchModItems.GENOS_ARMOR_BOOTS.get()));
                entityToSpawn.m_32010_(10);
                _level.m_7967_((Entity)entityToSpawn);
            }
        });
    }
}

