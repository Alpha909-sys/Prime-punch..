/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.item.ArmorItem$Type
 *  net.minecraft.world.item.BlockItem
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.Item$Properties
 *  net.minecraft.world.level.block.Block
 *  net.minecraftforge.common.ForgeSpawnEggItem
 *  net.minecraftforge.registries.DeferredRegister
 *  net.minecraftforge.registries.ForgeRegistries
 *  net.minecraftforge.registries.IForgeRegistry
 *  net.minecraftforge.registries.RegistryObject
 */
package net.mcreator.primepunch.init;

import net.mcreator.primepunch.init.PrimepunchModBlocks;
import net.mcreator.primepunch.init.PrimepunchModEntities;
import net.mcreator.primepunch.item.AClassCardItem;
import net.mcreator.primepunch.item.BClassCardItem;
import net.mcreator.primepunch.item.CclassCardItem;
import net.mcreator.primepunch.item.Cyborg1Item;
import net.mcreator.primepunch.item.Cyborg2Item;
import net.mcreator.primepunch.item.CyborgCoreItem;
import net.mcreator.primepunch.item.CyborgShardItem;
import net.mcreator.primepunch.item.DemonLevelThreatCardItem;
import net.mcreator.primepunch.item.DragonLevelThreatCardItem;
import net.mcreator.primepunch.item.Esper1Item;
import net.mcreator.primepunch.item.Esper2Item;
import net.mcreator.primepunch.item.EsperfitItem;
import net.mcreator.primepunch.item.GenosArmorItem;
import net.mcreator.primepunch.item.GodClassCardItem;
import net.mcreator.primepunch.item.GodLevelThreatCardItem;
import net.mcreator.primepunch.item.Human1Item;
import net.mcreator.primepunch.item.Human2Item;
import net.mcreator.primepunch.item.LimitBreakerItem;
import net.mcreator.primepunch.item.MartialArtsGiItem;
import net.mcreator.primepunch.item.MoneyItem;
import net.mcreator.primepunch.item.MonsterCellItem;
import net.mcreator.primepunch.item.SClassCardItem;
import net.mcreator.primepunch.item.SpeedOSoundKatanaItem;
import net.mcreator.primepunch.item.SpeedOSoundSonicStyleItem;
import net.mcreator.primepunch.item.SpeedofitItem;
import net.mcreator.primepunch.item.TigerLevelThreatCardItem;
import net.mcreator.primepunch.item.WolfLevelThreatCardItem;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.RegistryObject;

public class PrimepunchModItems {
    public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create((IForgeRegistry)ForgeRegistries.ITEMS, (String)"primepunch");
    public static final RegistryObject<Item> HUMAN_2 = REGISTRY.register("human_2", () -> new Human2Item());
    public static final RegistryObject<Item> HEAVYPUNCHVFX_SPAWN_EGG = REGISTRY.register("heavypunchvfx_spawn_egg", () -> new ForgeSpawnEggItem(PrimepunchModEntities.HEAVYPUNCHVFX, -1, -1, new Item.Properties()));
    public static final RegistryObject<Item> UPPERCUTVFX_SPAWN_EGG = REGISTRY.register("uppercutvfx_spawn_egg", () -> new ForgeSpawnEggItem(PrimepunchModEntities.UPPERCUTVFX, -1, -1, new Item.Properties()));
    public static final RegistryObject<Item> SLAM_VFX_SPAWN_EGG = REGISTRY.register("slam_vfx_spawn_egg", () -> new ForgeSpawnEggItem(PrimepunchModEntities.SLAM_VFX, -1, -1, new Item.Properties()));
    public static final RegistryObject<Item> BARRAGEVFX_SPAWN_EGG = REGISTRY.register("barragevfx_spawn_egg", () -> new ForgeSpawnEggItem(PrimepunchModEntities.BARRAGEVFX, -1, -1, new Item.Properties()));
    public static final RegistryObject<Item> DROPKICKVFX_SPAWN_EGG = REGISTRY.register("dropkickvfx_spawn_egg", () -> new ForgeSpawnEggItem(PrimepunchModEntities.DROPKICKVFX, -1, -1, new Item.Properties()));
    public static final RegistryObject<MartialArtsGiItem> MARTIAL_ARTS_GI_CHESTPLATE = REGISTRY.register("martial_arts_gi_chestplate", () -> new MartialArtsGiItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<MartialArtsGiItem> MARTIAL_ARTS_GI_LEGGINGS = REGISTRY.register("martial_arts_gi_leggings", () -> new MartialArtsGiItem(ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<Item> MARTIAL_ARTIST_HERO_SPAWN_EGG = REGISTRY.register("martial_artist_hero_spawn_egg", () -> new ForgeSpawnEggItem(PrimepunchModEntities.MARTIAL_ARTIST_HERO, -1, -14935012, new Item.Properties()));
    public static final RegistryObject<Item> B_CLASS_CARD = REGISTRY.register("b_class_card", () -> new BClassCardItem());
    public static final RegistryObject<Item> CCLASS_CARD = REGISTRY.register("cclass_card", () -> new CclassCardItem());
    public static final RegistryObject<Item> A_CLASS_CARD = REGISTRY.register("a_class_card", () -> new AClassCardItem());
    public static final RegistryObject<Item> S_CLASS_CARD = REGISTRY.register("s_class_card", () -> new SClassCardItem());
    public static final RegistryObject<Item> GOD_CLASS_CARD = REGISTRY.register("god_class_card", () -> new GodClassCardItem());
    public static final RegistryObject<Item> HUMAN_1 = REGISTRY.register("human_1", () -> new Human1Item());
    public static final RegistryObject<Item> ESPER_2 = REGISTRY.register("esper_2", () -> new Esper2Item());
    public static final RegistryObject<Item> ESPERVFX_SPAWN_EGG = REGISTRY.register("espervfx_spawn_egg", () -> new ForgeSpawnEggItem(PrimepunchModEntities.ESPERVFX, -1, -1, new Item.Properties()));
    public static final RegistryObject<Item> ESPERMOVE_3_SPAWN_EGG = REGISTRY.register("espermove_3_spawn_egg", () -> new ForgeSpawnEggItem(PrimepunchModEntities.ESPERMOVE_3, -1, -1, new Item.Properties()));
    public static final RegistryObject<Item> ESPERMOV_4_SPAWN_EGG = REGISTRY.register("espermov_4_spawn_egg", () -> new ForgeSpawnEggItem(PrimepunchModEntities.ESPERMOV_4, -1, -1, new Item.Properties()));
    public static final RegistryObject<Item> ESPERMETEOR_SPAWN_EGG = REGISTRY.register("espermeteor_spawn_egg", () -> new ForgeSpawnEggItem(PrimepunchModEntities.ESPERMETEOR, -1, -1, new Item.Properties()));
    public static final RegistryObject<Item> ESPER_HERO_SPAWN_EGG = REGISTRY.register("esper_hero_spawn_egg", () -> new ForgeSpawnEggItem(PrimepunchModEntities.ESPER_HERO, -13369600, -14409169, new Item.Properties()));
    public static final RegistryObject<Item> ESPER_1 = REGISTRY.register("esper_1", () -> new Esper1Item());
    public static final RegistryObject<Item> CYBORG_2 = REGISTRY.register("cyborg_2", () -> new Cyborg2Item());
    public static final RegistryObject<Item> CYBORGKICKVFX_SPAWN_EGG = REGISTRY.register("cyborgkickvfx_spawn_egg", () -> new ForgeSpawnEggItem(PrimepunchModEntities.CYBORGKICKVFX, -1, -1, new Item.Properties()));
    public static final RegistryObject<Item> CYBORGTHUNDERKICK_SPAWN_EGG = REGISTRY.register("cyborgthunderkick_spawn_egg", () -> new ForgeSpawnEggItem(PrimepunchModEntities.CYBORGTHUNDERKICK, -1, -1, new Item.Properties()));
    public static final RegistryObject<Item> CYBORGMACHINEGUNBLOWS_SPAWN_EGG = REGISTRY.register("cyborgmachinegunblows_spawn_egg", () -> new ForgeSpawnEggItem(PrimepunchModEntities.CYBORGMACHINEGUNBLOWS, -1, -1, new Item.Properties()));
    public static final RegistryObject<Item> INCINERATE_SPAWN_EGG = REGISTRY.register("incinerate_spawn_egg", () -> new ForgeSpawnEggItem(PrimepunchModEntities.INCINERATE, -1, -1, new Item.Properties()));
    public static final RegistryObject<Item> GENOS_SPAWN_EGG = REGISTRY.register("genos_spawn_egg", () -> new ForgeSpawnEggItem(PrimepunchModEntities.GENOS, -15000543, -18432, new Item.Properties()));
    public static final RegistryObject<Item> SUBTERRANEAN_SPAWN_EGG = REGISTRY.register("subterranean_spawn_egg", () -> new ForgeSpawnEggItem(PrimepunchModEntities.SUBTERRANEAN, -14277330, -10659249, new Item.Properties()));
    public static final RegistryObject<Item> CYBORG_1 = REGISTRY.register("cyborg_1", () -> new Cyborg1Item());
    public static final RegistryObject<Item> CYBORG_SPAWN_EGG = REGISTRY.register("cyborg_spawn_egg", () -> new ForgeSpawnEggItem(PrimepunchModEntities.CYBORG, -14277330, -39424, new Item.Properties()));
    public static final RegistryObject<Item> CYBORG_SHARD = REGISTRY.register("cyborg_shard", () -> new CyborgShardItem());
    public static final RegistryObject<Item> CYBORG_CORE = REGISTRY.register("cyborg_core", () -> new CyborgCoreItem());
    public static final RegistryObject<Item> ARMORED_GORILLA_SPAWN_EGG = REGISTRY.register("armored_gorilla_spawn_egg", () -> new ForgeSpawnEggItem(PrimepunchModEntities.ARMORED_GORILLA, -14277330, -13619149, new Item.Properties()));
    public static final RegistryObject<Item> GENOS_ARMOR_HELMET = REGISTRY.register("genos_armor_helmet", () -> new GenosArmorItem.Helmet());
    public static final RegistryObject<Item> GENOS_ARMOR_CHESTPLATE = REGISTRY.register("genos_armor_chestplate", () -> new GenosArmorItem.Chestplate());
    public static final RegistryObject<Item> GENOS_ARMOR_LEGGINGS = REGISTRY.register("genos_armor_leggings", () -> new GenosArmorItem.Leggings());
    public static final RegistryObject<Item> GENOS_ARMOR_BOOTS = REGISTRY.register("genos_armor_boots", () -> new GenosArmorItem.Boots());
    public static final RegistryObject<Item> DOCTOR_KUSENO_SPAWN_EGG = REGISTRY.register("doctor_kuseno_spawn_egg", () -> new ForgeSpawnEggItem(PrimepunchModEntities.DOCTOR_KUSENO, -1, -7962260, new Item.Properties()));
    public static final RegistryObject<Item> CRATES = PrimepunchModItems.block(PrimepunchModBlocks.CRATES);
    public static final RegistryObject<Item> REPAIR_CHAIR = PrimepunchModItems.block(PrimepunchModBlocks.REPAIR_CHAIR);
    public static final RegistryObject<Item> GENERATOR = PrimepunchModItems.block(PrimepunchModBlocks.GENERATOR);
    public static final RegistryObject<Item> MONITORS = PrimepunchModItems.block(PrimepunchModBlocks.MONITORS);
    public static final RegistryObject<Item> TATSUMAKI_SPAWN_EGG = REGISTRY.register("tatsumaki_spawn_egg", () -> new ForgeSpawnEggItem(PrimepunchModEntities.TATSUMAKI, -15000543, -13369549, new Item.Properties()));
    public static final RegistryObject<Item> DEEP_SEA_KING_SPAWN_EGG = REGISTRY.register("deep_sea_king_spawn_egg", () -> new ForgeSpawnEggItem(PrimepunchModEntities.DEEP_SEA_KING, -13082812, -6617594, new Item.Properties()));
    public static final RegistryObject<Item> MONSTER_CELL = REGISTRY.register("monster_cell", () -> new MonsterCellItem());
    public static final RegistryObject<Item> SPEED_O_SOUND_SONIC_STYLE = REGISTRY.register("speed_o_sound_sonic_style", () -> new SpeedOSoundSonicStyleItem());
    public static final RegistryObject<Item> SPEED_O_SOUND_KATANA = REGISTRY.register("speed_o_sound_katana", () -> new SpeedOSoundKatanaItem());
    public static final RegistryObject<Item> SONIC_FLASH_VFX_SPAWN_EGG = REGISTRY.register("sonic_flash_vfx_spawn_egg", () -> new ForgeSpawnEggItem(PrimepunchModEntities.SONIC_FLASH_VFX, -1, -1, new Item.Properties()));
    public static final RegistryObject<Item> FOURFOLDSTRIKE_SPAWN_EGG = REGISTRY.register("fourfoldstrike_spawn_egg", () -> new ForgeSpawnEggItem(PrimepunchModEntities.FOURFOLDSTRIKE, -1, -1, new Item.Properties()));
    public static final RegistryObject<Item> SPEEDOFSOUNDVFX_SPAWN_EGG = REGISTRY.register("speedofsoundvfx_spawn_egg", () -> new ForgeSpawnEggItem(PrimepunchModEntities.SPEEDOFSOUNDVFX, -1, -1, new Item.Properties()));
    public static final RegistryObject<Item> WOLF_LEVEL_THREAT_CARD = REGISTRY.register("wolf_level_threat_card", () -> new WolfLevelThreatCardItem());
    public static final RegistryObject<Item> TIGER_LEVEL_THREAT_CARD = REGISTRY.register("tiger_level_threat_card", () -> new TigerLevelThreatCardItem());
    public static final RegistryObject<Item> DEMON_LEVEL_THREAT_CARD = REGISTRY.register("demon_level_threat_card", () -> new DemonLevelThreatCardItem());
    public static final RegistryObject<Item> DRAGON_LEVEL_THREAT_CARD = REGISTRY.register("dragon_level_threat_card", () -> new DragonLevelThreatCardItem());
    public static final RegistryObject<Item> GOD_LEVEL_THREAT_CARD = REGISTRY.register("god_level_threat_card", () -> new GodLevelThreatCardItem());
    public static final RegistryObject<Item> NORMALPUNCHVFX_SPAWN_EGG = REGISTRY.register("normalpunchvfx_spawn_egg", () -> new ForgeSpawnEggItem(PrimepunchModEntities.NORMALPUNCHVFX, -1, -1, new Item.Properties()));
    public static final RegistryObject<Item> LIMIT_BREAKER = REGISTRY.register("limit_breaker", () -> new LimitBreakerItem());
    public static final RegistryObject<Item> CONSCPUNCHES_SPAWN_EGG = REGISTRY.register("conscpunches_spawn_egg", () -> new ForgeSpawnEggItem(PrimepunchModEntities.CONSCPUNCHES, -1, -1, new Item.Properties()));
    public static final RegistryObject<Item> OMNIDIRECTPUNCH_SPAWN_EGG = REGISTRY.register("omnidirectpunch_spawn_egg", () -> new ForgeSpawnEggItem(PrimepunchModEntities.OMNIDIRECTPUNCH, -1, -1, new Item.Properties()));
    public static final RegistryObject<Item> SERIOUSPUNCHVFX_SPAWN_EGG = REGISTRY.register("seriouspunchvfx_spawn_egg", () -> new ForgeSpawnEggItem(PrimepunchModEntities.SERIOUSPUNCHVFX, -1, -1, new Item.Properties()));
    public static final RegistryObject<Item> BALDIE_SPAWN_EGG = REGISTRY.register("baldie_spawn_egg", () -> new ForgeSpawnEggItem(PrimepunchModEntities.BALDIE, -5036, -457724, new Item.Properties()));
    public static final RegistryObject<Item> CASH_REGISTER = PrimepunchModItems.block(PrimepunchModBlocks.CASH_REGISTER);
    public static final RegistryObject<Item> MONEY = REGISTRY.register("money", () -> new MoneyItem());
    public static final RegistryObject<Item> SPEED_O_SOUND_SONIC_SPAWN_EGG = REGISTRY.register("speed_o_sound_sonic_spawn_egg", () -> new ForgeSpawnEggItem(PrimepunchModEntities.SPEED_O_SOUND_SONIC, -15000543, -4980496, new Item.Properties()));
    public static final RegistryObject<SpeedofitItem> SPEEDOFIT_CHESTPLATE = REGISTRY.register("speedofit_chestplate", () -> new SpeedofitItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<SpeedofitItem> SPEEDOFIT_LEGGINGS = REGISTRY.register("speedofit_leggings", () -> new SpeedofitItem(ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<EsperfitItem> ESPERFIT_CHESTPLATE = REGISTRY.register("esperfit_chestplate", () -> new EsperfitItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<EsperfitItem> ESPERFIT_BOOTS = REGISTRY.register("esperfit_boots", () -> new EsperfitItem(ArmorItem.Type.BOOTS, new Item.Properties()));

    private static RegistryObject<Item> block(RegistryObject<Block> block) {
        return REGISTRY.register(block.getId().m_135815_(), () -> new BlockItem((Block)block.get(), new Item.Properties()));
    }
}

