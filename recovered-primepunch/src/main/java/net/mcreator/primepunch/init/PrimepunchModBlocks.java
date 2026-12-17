/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.level.block.Block
 *  net.minecraftforge.registries.DeferredRegister
 *  net.minecraftforge.registries.ForgeRegistries
 *  net.minecraftforge.registries.IForgeRegistry
 *  net.minecraftforge.registries.RegistryObject
 */
package net.mcreator.primepunch.init;

import net.mcreator.primepunch.block.CashRegisterBlock;
import net.mcreator.primepunch.block.CratesBlock;
import net.mcreator.primepunch.block.GeneratorBlock;
import net.mcreator.primepunch.block.MonitorsBlock;
import net.mcreator.primepunch.block.RepairChairBlock;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.RegistryObject;

public class PrimepunchModBlocks {
    public static final DeferredRegister<Block> REGISTRY = DeferredRegister.create((IForgeRegistry)ForgeRegistries.BLOCKS, (String)"primepunch");
    public static final RegistryObject<Block> CRATES = REGISTRY.register("crates", () -> new CratesBlock());
    public static final RegistryObject<Block> REPAIR_CHAIR = REGISTRY.register("repair_chair", () -> new RepairChairBlock());
    public static final RegistryObject<Block> GENERATOR = REGISTRY.register("generator", () -> new GeneratorBlock());
    public static final RegistryObject<Block> MONITORS = REGISTRY.register("monitors", () -> new MonitorsBlock());
    public static final RegistryObject<Block> CASH_REGISTER = REGISTRY.register("cash_register", () -> new CashRegisterBlock());
}

