# Recovered code findings

## What was recovered

- 440 Java files were decompiled from the JAR's 556 class files with CFR 0.152.
- All 554 non-class archive files were extracted unchanged into
  `src/main/resources`; a byte-for-byte comparison found no missing or changed
  entries.
- These are decompiler reconstructions, not the original MCreator sources.
  Minecraft references retain SRG names such as `m_6469_` and `f_...`; a
  remapping pass is needed before compiling against official development
  mappings.

## Saitama and ability activation

- Saitama's mob is `entity/BaldieEntity.java`, registered as `BALDIE` / `baldie`.
  Its model and renderer are `entity/model/BaldieModel.java` and
  `client/renderer/BaldieRenderer.java`. The model loads
  `assets/primepunch/geo/saitama.geo.json`,
  `assets/primepunch/animations/saitama.animation.json`, and
  `assets/primepunch/textures/entities/saitama.png`.
- The mob's tick procedure is `procedures/BaldieOnEntityTickUpdateProcedure.java`.
  It invokes Saitama's normal attack and the separate NPC Serious/Omni attack
  procedures.
- Player key mappings are in `init/PrimepunchModKeyMappings.java` (Z, X, C, V,
  G, M, R, H), with matching network messages and server-side `*OnKeyPressed`
  procedures. Player state and style/cooldown gates are in
  `network/PrimepunchModVariables.java`.
- Player Serious Punch is dispatched by `procedures/GPressedProcedure.java`
  for the `limitbroken` fighting style with `styleselected == 1` and an
  available fifth fighting-style cooldown. NPC Saitama's attack is a distinct
  path through `BaldieOnEntityTickUpdateProcedure.java`.

## Serious Punch paths

**Player move:** `GPressedProcedure` sets a 300-tick cooldown, starts the
`srspunch` Player Animator animation, applies 100-tick stun/stay-still effects,
and queues the attack. After 40 ticks it invokes
`procedures/SewiouspunchProcedure.java`, plays the wind sound, and spawns the
`SeriouspunchvfxEntity`. It then schedules smoke and hit effects. When
`mobGriefing` is enabled, it applies the related invulnerability frames and
queues `procedures/SrspunchdestructionProcedure.java`.

`SewiouspunchProcedure` ray-traces forward in steps of 1.1 blocks (up to 70
iterations), finds entities around those points, launches/stuns them, and
applies **50 + the attacker's `hugestrengthstat`** after an 80-tick delay. It
then applies the meteor visual effect and temporary invulnerability frames.

**NPC move:** `procedures/StmaseriouspunchdProcedure.java`, called from
Saitama's tick procedure, uses the same forward sweep but applies **900** damage
after its delay. The destruction helper makes 70 block explosions along the
forward path, each with a fixed power of 50; it is called only under the
`mobGriefing` game-rule gate.

The Serious Punch visual entity/model/renderer are
`entity/SeriouspunchvfxEntity.java`, `entity/model/SeriouspunchvfxModel.java`,
and `client/renderer/SeriouspunchvfxRenderer.java`. Its geo, animation, texture,
and sounds remain in the extracted resources.

## Direct damage call inventory

The scan found 102 calls to the compiled `hurt` method (`m_6469_`) in the
decompiled Java. 29 are entity damage overrides that forward the incoming
damage amount; the remaining 73 are damage applications in procedures.
Formulas below are the exact second arguments supplied at those call sites;
repeated calls are grouped.

| Damage value/formula | Procedure source files |
|---|---|
| `2 + smallstrengthstat` | `COnKeyPressedProcedure`, `MachinegunblowProcedure`, `RealCPressedProcedure`, `ZOnKeyPressedProcedure` |
| `3 + smallstrengthstat` | `CyborglaserProcedure`, `ZOnKeyPressedProcedure` |
| `4 + smallstrengthstat` | `DropkickeffectOnEffectActiveTickProcedure`, `XOnKeyPressedProcedure` |
| `5 + strengthstat` | `COnKeyPressedProcedure`, `CyborgkicksmackProcedure`, `RealCPressedProcedure`, `SonicdmgflashProcedure` |
| `6 + strengthstat` | `CyborglaserProcedure`, `RealCPressedProcedure`, `SpeedOSoundSonicOnEntityTickUpdateProcedure`, `XOnKeyPressedProcedure` |
| `10 + strengthstat` | `NrmlpunchlaeerProcedure` (two calls), `SonicultdetectionProcedure` |
| `3 + strengthstat` | `IncineratehitboxProcedure` |
| `9 + bigstrengthstat` | `FourfoldflashProcedure`, `Nrmlpnch2Procedure`, `NrmlpunchhitboxProcedure` |
| `12 + bigstrengthstat` | `Nrmlpnch2Procedure`, `NrmlpunchhitboxProcedure` |
| `5 + bigstrengthstat` | `RealCPressedProcedure` |
| `20 + bigstrengthstat` | `OmniprocedureProcedure` |
| `10 + hugestrengthstat` | `GPressedProcedure` |
| `30 + hugestrengthstat` | `MeteorBOOOOOOMProcedure` |
| `50 + hugestrengthstat` | `SewiouspunchProcedure` |
| Fixed values | `ArmorgorilatickProcedure` (14); `DeepSeaKingOnEntityTickUpdateProcedure` (8, 15); `EsperherotickupdProcedure` (4, 6, 7); `GenosTickProcedure` (20, 35); `GenosdropkickeffProcedure` (20); `GenosincineratehitboxProcedure` (17); `GenoslaserProcedure` (15); `GenosmachinegunbnlowProcedure` (15); `MartialArtistHeroOnEntityTickUpdateProcedure` (8, 9, 10, 18); `SaitamanrmlProcedure` (100); `SonicandsaitamadmgflashProcedure` (100); `SonicflashdamageProcedure` (15); `SonicfourfoldProcedure` (25); `StmaomniprocedProcedure` (450); `StmaseriouspunchdProcedure` (900); `SubterraneantickProcedure` (8, 9); `TatsumakiOnEntityTickUpdateProcedure` (25, 34, 35); `TatsumeteorboomProcedure` (120) |

These are direct procedure damage arguments, not a balance interpretation.
Minecraft armor, invulnerability, damage-source rules, and entity-specific
damage handling can change resulting health loss. Explosions also have their
own engine damage and are separate from these direct calls.

## Version and build limits

The archive proves Minecraft 1.20.1, Forge loader major 47+, and Java class-file
version 61 (Java 17). GeckoLib 4 and Player Animator APIs are referenced. The
JAR does not record exact Forge, GeckoLib, Player Animator, or MCreator build
versions. MCreator is an authoring tool, not a runtime dependency; its original
workspace/generator version is not recoverable.

The reconstructed Gradle build uses Forge 1.20.1-47.2.0, Java 17,
GeckoLib 4.4.9, and Player Animator 1.0.2+1.20.1 as compatibility-based
choices, not verified original versions. `compileJava` was attempted with
Gradle 8.8 and Java 17 but stopped during plugin resolution: ForgeGradle
`net.minecraftforge.gradle:[6.0,6.2)` could not be resolved from the Gradle
Plugin Portal or Forge Maven. The Forge, GeckoLib, and Player Animator Maven
hosts also could not be resolved from this environment. Java compilation was
therefore not reached; the SRG-name remapping requirement remains. The
included wrapper also could not download Gradle here because Java 17 rejected
the HTTPS certificate chain (`PKIX path building failed`). The standalone
Gradle 8.8 distribution did run, so the plugin-resolution error above is a
separate later build blocker.
