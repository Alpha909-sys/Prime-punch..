/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraftforge.registries.DeferredRegister
 *  net.minecraftforge.registries.ForgeRegistries
 *  net.minecraftforge.registries.IForgeRegistry
 *  net.minecraftforge.registries.RegistryObject
 */
package net.mcreator.primepunch.init;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.RegistryObject;

public class PrimepunchModSounds {
    public static final DeferredRegister<SoundEvent> REGISTRY = DeferredRegister.create((IForgeRegistry)ForgeRegistries.SOUND_EVENTS, (String)"primepunch");
    public static final RegistryObject<SoundEvent> HARDPUNCH = REGISTRY.register("hardpunch", () -> SoundEvent.m_262824_((ResourceLocation)new ResourceLocation("primepunch", "hardpunch")));
    public static final RegistryObject<SoundEvent> UPPERCUT = REGISTRY.register("uppercut", () -> SoundEvent.m_262824_((ResourceLocation)new ResourceLocation("primepunch", "uppercut")));
    public static final RegistryObject<SoundEvent> CRUMBLE = REGISTRY.register("crumble", () -> SoundEvent.m_262824_((ResourceLocation)new ResourceLocation("primepunch", "crumble")));
    public static final RegistryObject<SoundEvent> RAPIDPUNCH = REGISTRY.register("rapidpunch", () -> SoundEvent.m_262824_((ResourceLocation)new ResourceLocation("primepunch", "rapidpunch")));
    public static final RegistryObject<SoundEvent> DROPKICK = REGISTRY.register("dropkick", () -> SoundEvent.m_262824_((ResourceLocation)new ResourceLocation("primepunch", "dropkick")));
    public static final RegistryObject<SoundEvent> ESPERPUSH = REGISTRY.register("esperpush", () -> SoundEvent.m_262824_((ResourceLocation)new ResourceLocation("primepunch", "esperpush")));
    public static final RegistryObject<SoundEvent> ESPERBOOM = REGISTRY.register("esperboom", () -> SoundEvent.m_262824_((ResourceLocation)new ResourceLocation("primepunch", "esperboom")));
    public static final RegistryObject<SoundEvent> ESPERTHUD = REGISTRY.register("esperthud", () -> SoundEvent.m_262824_((ResourceLocation)new ResourceLocation("primepunch", "esperthud")));
    public static final RegistryObject<SoundEvent> ESPERTARGET = REGISTRY.register("espertarget", () -> SoundEvent.m_262824_((ResourceLocation)new ResourceLocation("primepunch", "espertarget")));
    public static final RegistryObject<SoundEvent> ESPERMETEORPULL = REGISTRY.register("espermeteorpull", () -> SoundEvent.m_262824_((ResourceLocation)new ResourceLocation("primepunch", "espermeteorpull")));
    public static final RegistryObject<SoundEvent> METEORKABOOM = REGISTRY.register("meteorkaboom", () -> SoundEvent.m_262824_((ResourceLocation)new ResourceLocation("primepunch", "meteorkaboom")));
    public static final RegistryObject<SoundEvent> CYBORGDROPKICK = REGISTRY.register("cyborgdropkick", () -> SoundEvent.m_262824_((ResourceLocation)new ResourceLocation("primepunch", "cyborgdropkick")));
    public static final RegistryObject<SoundEvent> CYBORGSHIFTING = REGISTRY.register("cyborgshifting", () -> SoundEvent.m_262824_((ResourceLocation)new ResourceLocation("primepunch", "cyborgshifting")));
    public static final RegistryObject<SoundEvent> BLITZSHOT = REGISTRY.register("blitzshot", () -> SoundEvent.m_262824_((ResourceLocation)new ResourceLocation("primepunch", "blitzshot")));
    public static final RegistryObject<SoundEvent> CYBORGLAUNCH = REGISTRY.register("cyborglaunch", () -> SoundEvent.m_262824_((ResourceLocation)new ResourceLocation("primepunch", "cyborglaunch")));
    public static final RegistryObject<SoundEvent> CYBORGTHUNDERKICK = REGISTRY.register("cyborgthunderkick", () -> SoundEvent.m_262824_((ResourceLocation)new ResourceLocation("primepunch", "cyborgthunderkick")));
    public static final RegistryObject<SoundEvent> CYBORGLASERSFX = REGISTRY.register("cyborglasersfx", () -> SoundEvent.m_262824_((ResourceLocation)new ResourceLocation("primepunch", "cyborglasersfx")));
    public static final RegistryObject<SoundEvent> MACHINBLOWS = REGISTRY.register("machinblows", () -> SoundEvent.m_262824_((ResourceLocation)new ResourceLocation("primepunch", "machinblows")));
    public static final RegistryObject<SoundEvent> INCINERATE1 = REGISTRY.register("incinerate1", () -> SoundEvent.m_262824_((ResourceLocation)new ResourceLocation("primepunch", "incinerate1")));
    public static final RegistryObject<SoundEvent> INCINERATE2 = REGISTRY.register("incinerate2", () -> SoundEvent.m_262824_((ResourceLocation)new ResourceLocation("primepunch", "incinerate2")));
    public static final RegistryObject<SoundEvent> SONICBASS = REGISTRY.register("sonicbass", () -> SoundEvent.m_262824_((ResourceLocation)new ResourceLocation("primepunch", "sonicbass")));
    public static final RegistryObject<SoundEvent> SONICFINALSLICE = REGISTRY.register("sonicfinalslice", () -> SoundEvent.m_262824_((ResourceLocation)new ResourceLocation("primepunch", "sonicfinalslice")));
    public static final RegistryObject<SoundEvent> SONICFOURFOLD = REGISTRY.register("sonicfourfold", () -> SoundEvent.m_262824_((ResourceLocation)new ResourceLocation("primepunch", "sonicfourfold")));
    public static final RegistryObject<SoundEvent> SONICLAUNCH = REGISTRY.register("soniclaunch", () -> SoundEvent.m_262824_((ResourceLocation)new ResourceLocation("primepunch", "soniclaunch")));
    public static final RegistryObject<SoundEvent> SONICRAPIDSLICE = REGISTRY.register("sonicrapidslice", () -> SoundEvent.m_262824_((ResourceLocation)new ResourceLocation("primepunch", "sonicrapidslice")));
    public static final RegistryObject<SoundEvent> SONICSLICE = REGISTRY.register("sonicslice", () -> SoundEvent.m_262824_((ResourceLocation)new ResourceLocation("primepunch", "sonicslice")));
    public static final RegistryObject<SoundEvent> SONICSLICE2 = REGISTRY.register("sonicslice2", () -> SoundEvent.m_262824_((ResourceLocation)new ResourceLocation("primepunch", "sonicslice2")));
    public static final RegistryObject<SoundEvent> SONICSLICE3 = REGISTRY.register("sonicslice3", () -> SoundEvent.m_262824_((ResourceLocation)new ResourceLocation("primepunch", "sonicslice3")));
    public static final RegistryObject<SoundEvent> SONICULTTHEME = REGISTRY.register("soniculttheme", () -> SoundEvent.m_262824_((ResourceLocation)new ResourceLocation("primepunch", "soniculttheme")));
    public static final RegistryObject<SoundEvent> ESPERULT = REGISTRY.register("esperult", () -> SoundEvent.m_262824_((ResourceLocation)new ResourceLocation("primepunch", "esperult")));
    public static final RegistryObject<SoundEvent> GENOSULT = REGISTRY.register("genosult", () -> SoundEvent.m_262824_((ResourceLocation)new ResourceLocation("primepunch", "genosult")));
    public static final RegistryObject<SoundEvent> HUMANULT = REGISTRY.register("humanult", () -> SoundEvent.m_262824_((ResourceLocation)new ResourceLocation("primepunch", "humanult")));
    public static final RegistryObject<SoundEvent> OMNIFINISH = REGISTRY.register("omnifinish", () -> SoundEvent.m_262824_((ResourceLocation)new ResourceLocation("primepunch", "omnifinish")));
    public static final RegistryObject<SoundEvent> OMNIJUMPING = REGISTRY.register("omnijumping", () -> SoundEvent.m_262824_((ResourceLocation)new ResourceLocation("primepunch", "omnijumping")));
    public static final RegistryObject<SoundEvent> OMNITHEME = REGISTRY.register("omnitheme", () -> SoundEvent.m_262824_((ResourceLocation)new ResourceLocation("primepunch", "omnitheme")));
    public static final RegistryObject<SoundEvent> SRSPUNCH1 = REGISTRY.register("srspunch1", () -> SoundEvent.m_262824_((ResourceLocation)new ResourceLocation("primepunch", "srspunch1")));
    public static final RegistryObject<SoundEvent> SRSWIND = REGISTRY.register("srswind", () -> SoundEvent.m_262824_((ResourceLocation)new ResourceLocation("primepunch", "srswind")));
    public static final RegistryObject<SoundEvent> OPMKNUCKLE = REGISTRY.register("opmknuckle", () -> SoundEvent.m_262824_((ResourceLocation)new ResourceLocation("primepunch", "opmknuckle")));
    public static final RegistryObject<SoundEvent> OPMNORMAL = REGISTRY.register("opmnormal", () -> SoundEvent.m_262824_((ResourceLocation)new ResourceLocation("primepunch", "opmnormal")));
    public static final RegistryObject<SoundEvent> OPMBARAGE = REGISTRY.register("opmbarage", () -> SoundEvent.m_262824_((ResourceLocation)new ResourceLocation("primepunch", "opmbarage")));
}

