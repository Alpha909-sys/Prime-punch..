/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.registries.Registries
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.world.item.CreativeModeTab
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.ItemLike
 *  net.minecraftforge.registries.DeferredRegister
 *  net.minecraftforge.registries.RegistryObject
 */
package net.mcreator.primepunch.init;

import net.mcreator.primepunch.init.PrimepunchModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class PrimepunchModTabs {
    public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create((ResourceKey)Registries.f_279569_, (String)"primepunch");
    public static final RegistryObject<CreativeModeTab> STYLES_AND_RACES = REGISTRY.register("styles_and_races", () -> CreativeModeTab.builder().m_257941_((Component)Component.m_237115_((String)"item_group.primepunch.styles_and_races")).m_257737_(() -> new ItemStack((ItemLike)PrimepunchModItems.CYBORG_2.get())).m_257501_((parameters, tabData) -> {
        tabData.m_246326_((ItemLike)PrimepunchModItems.HUMAN_2.get());
        tabData.m_246326_((ItemLike)PrimepunchModItems.HUMAN_1.get());
        tabData.m_246326_((ItemLike)PrimepunchModItems.ESPER_2.get());
        tabData.m_246326_((ItemLike)PrimepunchModItems.ESPER_1.get());
        tabData.m_246326_((ItemLike)PrimepunchModItems.CYBORG_2.get());
        tabData.m_246326_((ItemLike)PrimepunchModItems.CYBORG_1.get());
        tabData.m_246326_((ItemLike)PrimepunchModItems.SPEED_O_SOUND_SONIC_STYLE.get());
        tabData.m_246326_((ItemLike)PrimepunchModItems.LIMIT_BREAKER.get());
    }).m_257652_());
    public static final RegistryObject<CreativeModeTab> XP_AND_REPUTATION = REGISTRY.register("xp_and_reputation", () -> CreativeModeTab.builder().m_257941_((Component)Component.m_237115_((String)"item_group.primepunch.xp_and_reputation")).m_257737_(() -> new ItemStack((ItemLike)PrimepunchModItems.S_CLASS_CARD.get())).m_257501_((parameters, tabData) -> {
        tabData.m_246326_((ItemLike)PrimepunchModItems.B_CLASS_CARD.get());
        tabData.m_246326_((ItemLike)PrimepunchModItems.CCLASS_CARD.get());
        tabData.m_246326_((ItemLike)PrimepunchModItems.A_CLASS_CARD.get());
        tabData.m_246326_((ItemLike)PrimepunchModItems.S_CLASS_CARD.get());
        tabData.m_246326_((ItemLike)PrimepunchModItems.GOD_CLASS_CARD.get());
        tabData.m_246326_((ItemLike)PrimepunchModItems.WOLF_LEVEL_THREAT_CARD.get());
        tabData.m_246326_((ItemLike)PrimepunchModItems.TIGER_LEVEL_THREAT_CARD.get());
        tabData.m_246326_((ItemLike)PrimepunchModItems.DEMON_LEVEL_THREAT_CARD.get());
        tabData.m_246326_((ItemLike)PrimepunchModItems.DRAGON_LEVEL_THREAT_CARD.get());
        tabData.m_246326_((ItemLike)PrimepunchModItems.GOD_LEVEL_THREAT_CARD.get());
    }).m_257652_());
    public static final RegistryObject<CreativeModeTab> CHARACTERS = REGISTRY.register("characters", () -> CreativeModeTab.builder().m_257941_((Component)Component.m_237115_((String)"item_group.primepunch.characters")).m_257737_(() -> new ItemStack((ItemLike)PrimepunchModItems.SUBTERRANEAN_SPAWN_EGG.get())).m_257501_((parameters, tabData) -> {
        tabData.m_246326_((ItemLike)PrimepunchModItems.MARTIAL_ARTIST_HERO_SPAWN_EGG.get());
        tabData.m_246326_((ItemLike)PrimepunchModItems.ESPER_HERO_SPAWN_EGG.get());
        tabData.m_246326_((ItemLike)PrimepunchModItems.GENOS_SPAWN_EGG.get());
        tabData.m_246326_((ItemLike)PrimepunchModItems.SUBTERRANEAN_SPAWN_EGG.get());
        tabData.m_246326_((ItemLike)PrimepunchModItems.CYBORG_SPAWN_EGG.get());
        tabData.m_246326_((ItemLike)PrimepunchModItems.ARMORED_GORILLA_SPAWN_EGG.get());
        tabData.m_246326_((ItemLike)PrimepunchModItems.DOCTOR_KUSENO_SPAWN_EGG.get());
        tabData.m_246326_((ItemLike)PrimepunchModItems.TATSUMAKI_SPAWN_EGG.get());
        tabData.m_246326_((ItemLike)PrimepunchModItems.DEEP_SEA_KING_SPAWN_EGG.get());
        tabData.m_246326_((ItemLike)PrimepunchModItems.BALDIE_SPAWN_EGG.get());
        tabData.m_246326_((ItemLike)PrimepunchModItems.SPEED_O_SOUND_SONIC_SPAWN_EGG.get());
    }).m_257652_());
    public static final RegistryObject<CreativeModeTab> FITS = REGISTRY.register("fits", () -> CreativeModeTab.builder().m_257941_((Component)Component.m_237115_((String)"item_group.primepunch.fits")).m_257737_(() -> new ItemStack((ItemLike)PrimepunchModItems.MARTIAL_ARTS_GI_CHESTPLATE.get())).m_257501_((parameters, tabData) -> {
        tabData.m_246326_((ItemLike)PrimepunchModItems.MARTIAL_ARTS_GI_CHESTPLATE.get());
        tabData.m_246326_((ItemLike)PrimepunchModItems.MARTIAL_ARTS_GI_LEGGINGS.get());
        tabData.m_246326_((ItemLike)PrimepunchModItems.GENOS_ARMOR_HELMET.get());
        tabData.m_246326_((ItemLike)PrimepunchModItems.GENOS_ARMOR_CHESTPLATE.get());
        tabData.m_246326_((ItemLike)PrimepunchModItems.GENOS_ARMOR_LEGGINGS.get());
        tabData.m_246326_((ItemLike)PrimepunchModItems.GENOS_ARMOR_BOOTS.get());
        tabData.m_246326_((ItemLike)PrimepunchModItems.SPEEDOFIT_CHESTPLATE.get());
        tabData.m_246326_((ItemLike)PrimepunchModItems.SPEEDOFIT_LEGGINGS.get());
        tabData.m_246326_((ItemLike)PrimepunchModItems.ESPERFIT_CHESTPLATE.get());
        tabData.m_246326_((ItemLike)PrimepunchModItems.ESPERFIT_BOOTS.get());
    }).m_257652_());
    public static final RegistryObject<CreativeModeTab> ITEMS_AND_UTILITIES = REGISTRY.register("items_and_utilities", () -> CreativeModeTab.builder().m_257941_((Component)Component.m_237115_((String)"item_group.primepunch.items_and_utilities")).m_257737_(() -> new ItemStack((ItemLike)PrimepunchModItems.MONSTER_CELL.get())).m_257501_((parameters, tabData) -> {
        tabData.m_246326_((ItemLike)PrimepunchModItems.CYBORG_SHARD.get());
        tabData.m_246326_((ItemLike)PrimepunchModItems.CYBORG_CORE.get());
        tabData.m_246326_((ItemLike)PrimepunchModItems.MONSTER_CELL.get());
        tabData.m_246326_((ItemLike)PrimepunchModItems.SPEED_O_SOUND_KATANA.get());
        tabData.m_246326_((ItemLike)PrimepunchModItems.MONEY.get());
    }).m_257652_());
}

