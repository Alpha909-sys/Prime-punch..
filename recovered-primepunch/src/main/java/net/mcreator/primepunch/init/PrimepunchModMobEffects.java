/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.effect.MobEffect
 *  net.minecraftforge.registries.DeferredRegister
 *  net.minecraftforge.registries.ForgeRegistries
 *  net.minecraftforge.registries.IForgeRegistry
 *  net.minecraftforge.registries.RegistryObject
 */
package net.mcreator.primepunch.init;

import net.mcreator.primepunch.potion.CanAttackMobEffect;
import net.mcreator.primepunch.potion.ClashMobEffect;
import net.mcreator.primepunch.potion.Cooldown1MobEffect;
import net.mcreator.primepunch.potion.Cooldown2MobEffect;
import net.mcreator.primepunch.potion.Cooldown3MobEffect;
import net.mcreator.primepunch.potion.Cooldown4MobEffect;
import net.mcreator.primepunch.potion.Cooldown5MobEffect;
import net.mcreator.primepunch.potion.CyborglightningMobEffect;
import net.mcreator.primepunch.potion.Downeffect2MobEffect;
import net.mcreator.primepunch.potion.DropkickeffectMobEffect;
import net.mcreator.primepunch.potion.EsperMobEffect;
import net.mcreator.primepunch.potion.ExtremeknockbackMobEffect;
import net.mcreator.primepunch.potion.FIghtcd3MobEffect;
import net.mcreator.primepunch.potion.FallMobEffect;
import net.mcreator.primepunch.potion.Fightcd1MobEffect;
import net.mcreator.primepunch.potion.Fightcd2MobEffect;
import net.mcreator.primepunch.potion.Fightcd4MobEffect;
import net.mcreator.primepunch.potion.Fightcd5MobEffect;
import net.mcreator.primepunch.potion.FlyfowrMobEffect;
import net.mcreator.primepunch.potion.GenosdropkickeffectMobEffect;
import net.mcreator.primepunch.potion.GotomeMobEffect;
import net.mcreator.primepunch.potion.HeroMobEffect;
import net.mcreator.primepunch.potion.IframeMobEffect;
import net.mcreator.primepunch.potion.IsacyborgMobEffect;
import net.mcreator.primepunch.potion.IsanesperMobEffect;
import net.mcreator.primepunch.potion.KnockbackMobEffect;
import net.mcreator.primepunch.potion.Knockbackeffect2MobEffect;
import net.mcreator.primepunch.potion.Knockbackeffect4MobEffect;
import net.mcreator.primepunch.potion.LaunchplayeralotMobEffect;
import net.mcreator.primepunch.potion.MartialartistMobEffect;
import net.mcreator.primepunch.potion.MeteorfxMobEffect;
import net.mcreator.primepunch.potion.NinjasonicMobEffect;
import net.mcreator.primepunch.potion.OmniparticleMobEffect;
import net.mcreator.primepunch.potion.OmnipunchMobEffect;
import net.mcreator.primepunch.potion.SaitamaMobEffect;
import net.mcreator.primepunch.potion.SaitamashockwaveMobEffect;
import net.mcreator.primepunch.potion.SmokekaboomeyMobEffect;
import net.mcreator.primepunch.potion.SmokepoofsMobEffect;
import net.mcreator.primepunch.potion.SoniclightningMobEffect;
import net.mcreator.primepunch.potion.SrspunchhitMobEffect;
import net.mcreator.primepunch.potion.StaystillMobEffect;
import net.mcreator.primepunch.potion.StunnedMobEffect;
import net.mcreator.primepunch.potion.Upeffect2MobEffect;
import net.mcreator.primepunch.potion.UsingmoveMobEffect;
import net.mcreator.primepunch.potion.VfxeffectMobEffect;
import net.mcreator.primepunch.potion.VillainMobEffect;
import net.minecraft.world.effect.MobEffect;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.RegistryObject;

public class PrimepunchModMobEffects {
    public static final DeferredRegister<MobEffect> REGISTRY = DeferredRegister.create((IForgeRegistry)ForgeRegistries.MOB_EFFECTS, (String)"primepunch");
    public static final RegistryObject<MobEffect> KNOCKBACK = REGISTRY.register("knockback", () -> new KnockbackMobEffect());
    public static final RegistryObject<MobEffect> FALL = REGISTRY.register("fall", () -> new FallMobEffect());
    public static final RegistryObject<MobEffect> IFRAME = REGISTRY.register("iframe", () -> new IframeMobEffect());
    public static final RegistryObject<MobEffect> STUNNED = REGISTRY.register("stunned", () -> new StunnedMobEffect());
    public static final RegistryObject<MobEffect> STAYSTILL = REGISTRY.register("staystill", () -> new StaystillMobEffect());
    public static final RegistryObject<MobEffect> EXTREMEKNOCKBACK = REGISTRY.register("extremeknockback", () -> new ExtremeknockbackMobEffect());
    public static final RegistryObject<MobEffect> KNOCKBACKEFFECT_2 = REGISTRY.register("knockbackeffect_2", () -> new Knockbackeffect2MobEffect());
    public static final RegistryObject<MobEffect> UPEFFECT_2 = REGISTRY.register("upeffect_2", () -> new Upeffect2MobEffect());
    public static final RegistryObject<MobEffect> DOWNEFFECT_2 = REGISTRY.register("downeffect_2", () -> new Downeffect2MobEffect());
    public static final RegistryObject<MobEffect> KNOCKBACKEFFECT_4 = REGISTRY.register("knockbackeffect_4", () -> new Knockbackeffect4MobEffect());
    public static final RegistryObject<MobEffect> MARTIALARTIST = REGISTRY.register("martialartist", () -> new MartialartistMobEffect());
    public static final RegistryObject<MobEffect> COOLDOWN_1 = REGISTRY.register("cooldown_1", () -> new Cooldown1MobEffect());
    public static final RegistryObject<MobEffect> COOLDOWN_2 = REGISTRY.register("cooldown_2", () -> new Cooldown2MobEffect());
    public static final RegistryObject<MobEffect> COOLDOWN_3 = REGISTRY.register("cooldown_3", () -> new Cooldown3MobEffect());
    public static final RegistryObject<MobEffect> COOLDOWN_4 = REGISTRY.register("cooldown_4", () -> new Cooldown4MobEffect());
    public static final RegistryObject<MobEffect> COOLDOWN_5 = REGISTRY.register("cooldown_5", () -> new Cooldown5MobEffect());
    public static final RegistryObject<MobEffect> CAN_ATTACK = REGISTRY.register("can_attack", () -> new CanAttackMobEffect());
    public static final RegistryObject<MobEffect> FLYFOWR = REGISTRY.register("flyfowr", () -> new FlyfowrMobEffect());
    public static final RegistryObject<MobEffect> GOTOME = REGISTRY.register("gotome", () -> new GotomeMobEffect());
    public static final RegistryObject<MobEffect> ESPER = REGISTRY.register("esper", () -> new EsperMobEffect());
    public static final RegistryObject<MobEffect> VFXEFFECT = REGISTRY.register("vfxeffect", () -> new VfxeffectMobEffect());
    public static final RegistryObject<MobEffect> ISANESPER = REGISTRY.register("isanesper", () -> new IsanesperMobEffect());
    public static final RegistryObject<MobEffect> LAUNCHPLAYERALOT = REGISTRY.register("launchplayeralot", () -> new LaunchplayeralotMobEffect());
    public static final RegistryObject<MobEffect> DROPKICKEFFECT = REGISTRY.register("dropkickeffect", () -> new DropkickeffectMobEffect());
    public static final RegistryObject<MobEffect> GENOSDROPKICKEFFECT = REGISTRY.register("genosdropkickeffect", () -> new GenosdropkickeffectMobEffect());
    public static final RegistryObject<MobEffect> ISACYBORG = REGISTRY.register("isacyborg", () -> new IsacyborgMobEffect());
    public static final RegistryObject<MobEffect> HERO = REGISTRY.register("hero", () -> new HeroMobEffect());
    public static final RegistryObject<MobEffect> VILLAIN = REGISTRY.register("villain", () -> new VillainMobEffect());
    public static final RegistryObject<MobEffect> FIGHTCD_1 = REGISTRY.register("fightcd_1", () -> new Fightcd1MobEffect());
    public static final RegistryObject<MobEffect> FIGHTCD_2 = REGISTRY.register("fightcd_2", () -> new Fightcd2MobEffect());
    public static final RegistryObject<MobEffect> F_IGHTCD_3 = REGISTRY.register("f_ightcd_3", () -> new FIghtcd3MobEffect());
    public static final RegistryObject<MobEffect> FIGHTCD_4 = REGISTRY.register("fightcd_4", () -> new Fightcd4MobEffect());
    public static final RegistryObject<MobEffect> FIGHTCD_5 = REGISTRY.register("fightcd_5", () -> new Fightcd5MobEffect());
    public static final RegistryObject<MobEffect> NINJASONIC = REGISTRY.register("ninjasonic", () -> new NinjasonicMobEffect());
    public static final RegistryObject<MobEffect> SAITAMA = REGISTRY.register("saitama", () -> new SaitamaMobEffect());
    public static final RegistryObject<MobEffect> SMOKEKABOOMEY = REGISTRY.register("smokekaboomey", () -> new SmokekaboomeyMobEffect());
    public static final RegistryObject<MobEffect> CYBORGLIGHTNING = REGISTRY.register("cyborglightning", () -> new CyborglightningMobEffect());
    public static final RegistryObject<MobEffect> SONICLIGHTNING = REGISTRY.register("soniclightning", () -> new SoniclightningMobEffect());
    public static final RegistryObject<MobEffect> SAITAMASHOCKWAVE = REGISTRY.register("saitamashockwave", () -> new SaitamashockwaveMobEffect());
    public static final RegistryObject<MobEffect> SMOKEPOOFS = REGISTRY.register("smokepoofs", () -> new SmokepoofsMobEffect());
    public static final RegistryObject<MobEffect> METEORFX = REGISTRY.register("meteorfx", () -> new MeteorfxMobEffect());
    public static final RegistryObject<MobEffect> OMNIPARTICLE = REGISTRY.register("omniparticle", () -> new OmniparticleMobEffect());
    public static final RegistryObject<MobEffect> OMNIPUNCH = REGISTRY.register("omnipunch", () -> new OmnipunchMobEffect());
    public static final RegistryObject<MobEffect> SRSPUNCHHIT = REGISTRY.register("srspunchhit", () -> new SrspunchhitMobEffect());
    public static final RegistryObject<MobEffect> USINGMOVE = REGISTRY.register("usingmove", () -> new UsingmoveMobEffect());
    public static final RegistryObject<MobEffect> CLASH = REGISTRY.register("clash", () -> new ClashMobEffect());
}

