/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.EntityType$Builder
 *  net.minecraft.world.entity.MobCategory
 *  net.minecraftforge.event.entity.EntityAttributeCreationEvent
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber$Bus
 *  net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent
 *  net.minecraftforge.registries.DeferredRegister
 *  net.minecraftforge.registries.ForgeRegistries
 *  net.minecraftforge.registries.IForgeRegistry
 *  net.minecraftforge.registries.RegistryObject
 */
package net.mcreator.primepunch.init;

import net.mcreator.primepunch.entity.ArmoredGorillaEntity;
import net.mcreator.primepunch.entity.BaldieEntity;
import net.mcreator.primepunch.entity.BarragevfxEntity;
import net.mcreator.primepunch.entity.ConscpunchesEntity;
import net.mcreator.primepunch.entity.CyborgEntity;
import net.mcreator.primepunch.entity.CyborgkickvfxEntity;
import net.mcreator.primepunch.entity.CyborgmachinegunblowsEntity;
import net.mcreator.primepunch.entity.CyborgshotEntity;
import net.mcreator.primepunch.entity.CyborgthunderkickEntity;
import net.mcreator.primepunch.entity.DeepSeaKingEntity;
import net.mcreator.primepunch.entity.DoctorKusenoEntity;
import net.mcreator.primepunch.entity.DropkickvfxEntity;
import net.mcreator.primepunch.entity.EsperHeroEntity;
import net.mcreator.primepunch.entity.EspermeteorEntity;
import net.mcreator.primepunch.entity.Espermov4Entity;
import net.mcreator.primepunch.entity.Espermove3Entity;
import net.mcreator.primepunch.entity.EspervfxEntity;
import net.mcreator.primepunch.entity.FourfoldstrikeEntity;
import net.mcreator.primepunch.entity.GenosEntity;
import net.mcreator.primepunch.entity.HeavypunchvfxEntity;
import net.mcreator.primepunch.entity.IncinerateEntity;
import net.mcreator.primepunch.entity.MartialArtistHeroEntity;
import net.mcreator.primepunch.entity.NormalpunchvfxEntity;
import net.mcreator.primepunch.entity.OmnidirectpunchEntity;
import net.mcreator.primepunch.entity.SeriouspunchvfxEntity;
import net.mcreator.primepunch.entity.SlamVfxEntity;
import net.mcreator.primepunch.entity.SonicFlashVfxEntity;
import net.mcreator.primepunch.entity.SonicshurikenEntity;
import net.mcreator.primepunch.entity.SpeedOSoundSonicEntity;
import net.mcreator.primepunch.entity.SpeedofsoundvfxEntity;
import net.mcreator.primepunch.entity.SubterraneanEntity;
import net.mcreator.primepunch.entity.TatsumakiEntity;
import net.mcreator.primepunch.entity.UppercutvfxEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.RegistryObject;

@Mod.EventBusSubscriber(bus=Mod.EventBusSubscriber.Bus.MOD)
public class PrimepunchModEntities {
    public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create((IForgeRegistry)ForgeRegistries.ENTITY_TYPES, (String)"primepunch");
    public static final RegistryObject<EntityType<HeavypunchvfxEntity>> HEAVYPUNCHVFX = PrimepunchModEntities.register("heavypunchvfx", EntityType.Builder.m_20704_(HeavypunchvfxEntity::new, (MobCategory)MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(HeavypunchvfxEntity::new).m_20719_().m_20699_(0.6f, 1.8f));
    public static final RegistryObject<EntityType<UppercutvfxEntity>> UPPERCUTVFX = PrimepunchModEntities.register("uppercutvfx", EntityType.Builder.m_20704_(UppercutvfxEntity::new, (MobCategory)MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(UppercutvfxEntity::new).m_20719_().m_20699_(0.6f, 1.8f));
    public static final RegistryObject<EntityType<SlamVfxEntity>> SLAM_VFX = PrimepunchModEntities.register("slam_vfx", EntityType.Builder.m_20704_(SlamVfxEntity::new, (MobCategory)MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(SlamVfxEntity::new).m_20719_().m_20699_(0.6f, 1.8f));
    public static final RegistryObject<EntityType<BarragevfxEntity>> BARRAGEVFX = PrimepunchModEntities.register("barragevfx", EntityType.Builder.m_20704_(BarragevfxEntity::new, (MobCategory)MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(BarragevfxEntity::new).m_20719_().m_20699_(0.6f, 1.8f));
    public static final RegistryObject<EntityType<DropkickvfxEntity>> DROPKICKVFX = PrimepunchModEntities.register("dropkickvfx", EntityType.Builder.m_20704_(DropkickvfxEntity::new, (MobCategory)MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(DropkickvfxEntity::new).m_20719_().m_20699_(0.6f, 1.8f));
    public static final RegistryObject<EntityType<MartialArtistHeroEntity>> MARTIAL_ARTIST_HERO = PrimepunchModEntities.register("martial_artist_hero", EntityType.Builder.m_20704_(MartialArtistHeroEntity::new, (MobCategory)MobCategory.AMBIENT).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(MartialArtistHeroEntity::new).m_20699_(0.6f, 1.8f));
    public static final RegistryObject<EntityType<EspervfxEntity>> ESPERVFX = PrimepunchModEntities.register("espervfx", EntityType.Builder.m_20704_(EspervfxEntity::new, (MobCategory)MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EspervfxEntity::new).m_20719_().m_20699_(0.6f, 1.8f));
    public static final RegistryObject<EntityType<Espermove3Entity>> ESPERMOVE_3 = PrimepunchModEntities.register("espermove_3", EntityType.Builder.m_20704_(Espermove3Entity::new, (MobCategory)MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(Espermove3Entity::new).m_20719_().m_20699_(0.6f, 1.8f));
    public static final RegistryObject<EntityType<Espermov4Entity>> ESPERMOV_4 = PrimepunchModEntities.register("espermov_4", EntityType.Builder.m_20704_(Espermov4Entity::new, (MobCategory)MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(Espermov4Entity::new).m_20719_().m_20699_(0.6f, 1.8f));
    public static final RegistryObject<EntityType<EspermeteorEntity>> ESPERMETEOR = PrimepunchModEntities.register("espermeteor", EntityType.Builder.m_20704_(EspermeteorEntity::new, (MobCategory)MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EspermeteorEntity::new).m_20719_().m_20699_(10.0f, 10.0f));
    public static final RegistryObject<EntityType<EsperHeroEntity>> ESPER_HERO = PrimepunchModEntities.register("esper_hero", EntityType.Builder.m_20704_(EsperHeroEntity::new, (MobCategory)MobCategory.AMBIENT).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EsperHeroEntity::new).m_20699_(0.6f, 1.8f));
    public static final RegistryObject<EntityType<CyborgshotEntity>> CYBORGSHOT = PrimepunchModEntities.register("projectile_cyborgshot", EntityType.Builder.m_20704_(CyborgshotEntity::new, (MobCategory)MobCategory.MISC).setCustomClientFactory(CyborgshotEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).m_20699_(0.5f, 0.5f));
    public static final RegistryObject<EntityType<CyborgkickvfxEntity>> CYBORGKICKVFX = PrimepunchModEntities.register("cyborgkickvfx", EntityType.Builder.m_20704_(CyborgkickvfxEntity::new, (MobCategory)MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CyborgkickvfxEntity::new).m_20719_().m_20699_(0.6f, 1.8f));
    public static final RegistryObject<EntityType<CyborgthunderkickEntity>> CYBORGTHUNDERKICK = PrimepunchModEntities.register("cyborgthunderkick", EntityType.Builder.m_20704_(CyborgthunderkickEntity::new, (MobCategory)MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CyborgthunderkickEntity::new).m_20719_().m_20699_(0.6f, 1.8f));
    public static final RegistryObject<EntityType<CyborgmachinegunblowsEntity>> CYBORGMACHINEGUNBLOWS = PrimepunchModEntities.register("cyborgmachinegunblows", EntityType.Builder.m_20704_(CyborgmachinegunblowsEntity::new, (MobCategory)MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CyborgmachinegunblowsEntity::new).m_20719_().m_20699_(0.6f, 1.8f));
    public static final RegistryObject<EntityType<IncinerateEntity>> INCINERATE = PrimepunchModEntities.register("incinerate", EntityType.Builder.m_20704_(IncinerateEntity::new, (MobCategory)MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(IncinerateEntity::new).m_20719_().m_20699_(0.6f, 1.8f));
    public static final RegistryObject<EntityType<GenosEntity>> GENOS = PrimepunchModEntities.register("genos", EntityType.Builder.m_20704_(GenosEntity::new, (MobCategory)MobCategory.AMBIENT).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(GenosEntity::new).m_20699_(0.6f, 1.8f));
    public static final RegistryObject<EntityType<SubterraneanEntity>> SUBTERRANEAN = PrimepunchModEntities.register("subterranean", EntityType.Builder.m_20704_(SubterraneanEntity::new, (MobCategory)MobCategory.AMBIENT).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(SubterraneanEntity::new).m_20699_(0.9f, 2.3f));
    public static final RegistryObject<EntityType<CyborgEntity>> CYBORG = PrimepunchModEntities.register("cyborg", EntityType.Builder.m_20704_(CyborgEntity::new, (MobCategory)MobCategory.AMBIENT).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CyborgEntity::new).m_20699_(0.6f, 1.8f));
    public static final RegistryObject<EntityType<ArmoredGorillaEntity>> ARMORED_GORILLA = PrimepunchModEntities.register("armored_gorilla", EntityType.Builder.m_20704_(ArmoredGorillaEntity::new, (MobCategory)MobCategory.AMBIENT).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(ArmoredGorillaEntity::new).m_20699_(2.0f, 4.0f));
    public static final RegistryObject<EntityType<DoctorKusenoEntity>> DOCTOR_KUSENO = PrimepunchModEntities.register("doctor_kuseno", EntityType.Builder.m_20704_(DoctorKusenoEntity::new, (MobCategory)MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(DoctorKusenoEntity::new).m_20699_(0.6f, 1.8f));
    public static final RegistryObject<EntityType<TatsumakiEntity>> TATSUMAKI = PrimepunchModEntities.register("tatsumaki", EntityType.Builder.m_20704_(TatsumakiEntity::new, (MobCategory)MobCategory.AMBIENT).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(TatsumakiEntity::new).m_20699_(0.6f, 1.8f));
    public static final RegistryObject<EntityType<DeepSeaKingEntity>> DEEP_SEA_KING = PrimepunchModEntities.register("deep_sea_king", EntityType.Builder.m_20704_(DeepSeaKingEntity::new, (MobCategory)MobCategory.AMBIENT).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(DeepSeaKingEntity::new).m_20699_(2.0f, 5.0f));
    public static final RegistryObject<EntityType<SonicFlashVfxEntity>> SONIC_FLASH_VFX = PrimepunchModEntities.register("sonic_flash_vfx", EntityType.Builder.m_20704_(SonicFlashVfxEntity::new, (MobCategory)MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(SonicFlashVfxEntity::new).m_20719_().m_20699_(0.6f, 1.8f));
    public static final RegistryObject<EntityType<SonicshurikenEntity>> SONICSHURIKEN = PrimepunchModEntities.register("projectile_sonicshuriken", EntityType.Builder.m_20704_(SonicshurikenEntity::new, (MobCategory)MobCategory.MISC).setCustomClientFactory(SonicshurikenEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).m_20699_(0.5f, 0.5f));
    public static final RegistryObject<EntityType<FourfoldstrikeEntity>> FOURFOLDSTRIKE = PrimepunchModEntities.register("fourfoldstrike", EntityType.Builder.m_20704_(FourfoldstrikeEntity::new, (MobCategory)MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(FourfoldstrikeEntity::new).m_20719_().m_20699_(0.6f, 1.8f));
    public static final RegistryObject<EntityType<SpeedofsoundvfxEntity>> SPEEDOFSOUNDVFX = PrimepunchModEntities.register("speedofsoundvfx", EntityType.Builder.m_20704_(SpeedofsoundvfxEntity::new, (MobCategory)MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(SpeedofsoundvfxEntity::new).m_20719_().m_20699_(0.6f, 1.8f));
    public static final RegistryObject<EntityType<NormalpunchvfxEntity>> NORMALPUNCHVFX = PrimepunchModEntities.register("normalpunchvfx", EntityType.Builder.m_20704_(NormalpunchvfxEntity::new, (MobCategory)MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(NormalpunchvfxEntity::new).m_20719_().m_20699_(0.6f, 1.8f));
    public static final RegistryObject<EntityType<ConscpunchesEntity>> CONSCPUNCHES = PrimepunchModEntities.register("conscpunches", EntityType.Builder.m_20704_(ConscpunchesEntity::new, (MobCategory)MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(ConscpunchesEntity::new).m_20719_().m_20699_(0.6f, 1.8f));
    public static final RegistryObject<EntityType<OmnidirectpunchEntity>> OMNIDIRECTPUNCH = PrimepunchModEntities.register("omnidirectpunch", EntityType.Builder.m_20704_(OmnidirectpunchEntity::new, (MobCategory)MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(OmnidirectpunchEntity::new).m_20719_().m_20699_(50.0f, 50.0f));
    public static final RegistryObject<EntityType<SeriouspunchvfxEntity>> SERIOUSPUNCHVFX = PrimepunchModEntities.register("seriouspunchvfx", EntityType.Builder.m_20704_(SeriouspunchvfxEntity::new, (MobCategory)MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(SeriouspunchvfxEntity::new).m_20719_().m_20699_(50.0f, 50.0f));
    public static final RegistryObject<EntityType<BaldieEntity>> BALDIE = PrimepunchModEntities.register("baldie", EntityType.Builder.m_20704_(BaldieEntity::new, (MobCategory)MobCategory.AMBIENT).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(BaldieEntity::new).m_20699_(0.6f, 1.8f));
    public static final RegistryObject<EntityType<SpeedOSoundSonicEntity>> SPEED_O_SOUND_SONIC = PrimepunchModEntities.register("speed_o_sound_sonic", EntityType.Builder.m_20704_(SpeedOSoundSonicEntity::new, (MobCategory)MobCategory.AMBIENT).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(SpeedOSoundSonicEntity::new).m_20699_(0.6f, 1.8f));

    private static <T extends Entity> RegistryObject<EntityType<T>> register(String registryname, EntityType.Builder<T> entityTypeBuilder) {
        return REGISTRY.register(registryname, () -> entityTypeBuilder.m_20712_(registryname));
    }

    @SubscribeEvent
    public static void init(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            HeavypunchvfxEntity.init();
            UppercutvfxEntity.init();
            SlamVfxEntity.init();
            BarragevfxEntity.init();
            DropkickvfxEntity.init();
            MartialArtistHeroEntity.init();
            EspervfxEntity.init();
            Espermove3Entity.init();
            Espermov4Entity.init();
            EspermeteorEntity.init();
            EsperHeroEntity.init();
            CyborgkickvfxEntity.init();
            CyborgthunderkickEntity.init();
            CyborgmachinegunblowsEntity.init();
            IncinerateEntity.init();
            GenosEntity.init();
            SubterraneanEntity.init();
            CyborgEntity.init();
            ArmoredGorillaEntity.init();
            DoctorKusenoEntity.init();
            TatsumakiEntity.init();
            DeepSeaKingEntity.init();
            SonicFlashVfxEntity.init();
            FourfoldstrikeEntity.init();
            SpeedofsoundvfxEntity.init();
            NormalpunchvfxEntity.init();
            ConscpunchesEntity.init();
            OmnidirectpunchEntity.init();
            SeriouspunchvfxEntity.init();
            BaldieEntity.init();
            SpeedOSoundSonicEntity.init();
        });
    }

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put((EntityType)HEAVYPUNCHVFX.get(), HeavypunchvfxEntity.createAttributes().m_22265_());
        event.put((EntityType)UPPERCUTVFX.get(), UppercutvfxEntity.createAttributes().m_22265_());
        event.put((EntityType)SLAM_VFX.get(), SlamVfxEntity.createAttributes().m_22265_());
        event.put((EntityType)BARRAGEVFX.get(), BarragevfxEntity.createAttributes().m_22265_());
        event.put((EntityType)DROPKICKVFX.get(), DropkickvfxEntity.createAttributes().m_22265_());
        event.put((EntityType)MARTIAL_ARTIST_HERO.get(), MartialArtistHeroEntity.createAttributes().m_22265_());
        event.put((EntityType)ESPERVFX.get(), EspervfxEntity.createAttributes().m_22265_());
        event.put((EntityType)ESPERMOVE_3.get(), Espermove3Entity.createAttributes().m_22265_());
        event.put((EntityType)ESPERMOV_4.get(), Espermov4Entity.createAttributes().m_22265_());
        event.put((EntityType)ESPERMETEOR.get(), EspermeteorEntity.createAttributes().m_22265_());
        event.put((EntityType)ESPER_HERO.get(), EsperHeroEntity.createAttributes().m_22265_());
        event.put((EntityType)CYBORGKICKVFX.get(), CyborgkickvfxEntity.createAttributes().m_22265_());
        event.put((EntityType)CYBORGTHUNDERKICK.get(), CyborgthunderkickEntity.createAttributes().m_22265_());
        event.put((EntityType)CYBORGMACHINEGUNBLOWS.get(), CyborgmachinegunblowsEntity.createAttributes().m_22265_());
        event.put((EntityType)INCINERATE.get(), IncinerateEntity.createAttributes().m_22265_());
        event.put((EntityType)GENOS.get(), GenosEntity.createAttributes().m_22265_());
        event.put((EntityType)SUBTERRANEAN.get(), SubterraneanEntity.createAttributes().m_22265_());
        event.put((EntityType)CYBORG.get(), CyborgEntity.createAttributes().m_22265_());
        event.put((EntityType)ARMORED_GORILLA.get(), ArmoredGorillaEntity.createAttributes().m_22265_());
        event.put((EntityType)DOCTOR_KUSENO.get(), DoctorKusenoEntity.createAttributes().m_22265_());
        event.put((EntityType)TATSUMAKI.get(), TatsumakiEntity.createAttributes().m_22265_());
        event.put((EntityType)DEEP_SEA_KING.get(), DeepSeaKingEntity.createAttributes().m_22265_());
        event.put((EntityType)SONIC_FLASH_VFX.get(), SonicFlashVfxEntity.createAttributes().m_22265_());
        event.put((EntityType)FOURFOLDSTRIKE.get(), FourfoldstrikeEntity.createAttributes().m_22265_());
        event.put((EntityType)SPEEDOFSOUNDVFX.get(), SpeedofsoundvfxEntity.createAttributes().m_22265_());
        event.put((EntityType)NORMALPUNCHVFX.get(), NormalpunchvfxEntity.createAttributes().m_22265_());
        event.put((EntityType)CONSCPUNCHES.get(), ConscpunchesEntity.createAttributes().m_22265_());
        event.put((EntityType)OMNIDIRECTPUNCH.get(), OmnidirectpunchEntity.createAttributes().m_22265_());
        event.put((EntityType)SERIOUSPUNCHVFX.get(), SeriouspunchvfxEntity.createAttributes().m_22265_());
        event.put((EntityType)BALDIE.get(), BaldieEntity.createAttributes().m_22265_());
        event.put((EntityType)SPEED_O_SOUND_SONIC.get(), SpeedOSoundSonicEntity.createAttributes().m_22265_());
    }
}

