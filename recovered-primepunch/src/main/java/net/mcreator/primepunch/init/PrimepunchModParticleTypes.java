/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.particles.ParticleType
 *  net.minecraft.core.particles.SimpleParticleType
 *  net.minecraftforge.registries.DeferredRegister
 *  net.minecraftforge.registries.ForgeRegistries
 *  net.minecraftforge.registries.IForgeRegistry
 *  net.minecraftforge.registries.RegistryObject
 */
package net.mcreator.primepunch.init;

import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.RegistryObject;

public class PrimepunchModParticleTypes {
    public static final DeferredRegister<ParticleType<?>> REGISTRY = DeferredRegister.create((IForgeRegistry)ForgeRegistries.PARTICLE_TYPES, (String)"primepunch");
    public static final RegistryObject<SimpleParticleType> ESPERSHOCK = REGISTRY.register("espershock", () -> new SimpleParticleType(false));
    public static final RegistryObject<SimpleParticleType> ROCKPARTICLES = REGISTRY.register("rockparticles", () -> new SimpleParticleType(false));
    public static final RegistryObject<SimpleParticleType> BIGROCKPARTICLES = REGISTRY.register("bigrockparticles", () -> new SimpleParticleType(false));
    public static final RegistryObject<SimpleParticleType> ESPERPARTICLETEST = REGISTRY.register("esperparticletest", () -> new SimpleParticleType(false));
    public static final RegistryObject<SimpleParticleType> METEORKABOOMS = REGISTRY.register("meteorkabooms", () -> new SimpleParticleType(false));
    public static final RegistryObject<SimpleParticleType> CYBORGFLAME = REGISTRY.register("cyborgflame", () -> new SimpleParticleType(false));
    public static final RegistryObject<SimpleParticleType> CYBORGFLAMEBOOM = REGISTRY.register("cyborgflameboom", () -> new SimpleParticleType(false));
    public static final RegistryObject<SimpleParticleType> CYBORGEMBERS = REGISTRY.register("cyborgembers", () -> new SimpleParticleType(false));
    public static final RegistryObject<SimpleParticleType> CYBORGSMOKE = REGISTRY.register("cyborgsmoke", () -> new SimpleParticleType(false));
    public static final RegistryObject<SimpleParticleType> INCINERATEGLOW = REGISTRY.register("incinerateglow", () -> new SimpleParticleType(false));
}

