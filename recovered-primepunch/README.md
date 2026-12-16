# Recovered Prime Punch project

This project was reconstructed from `primepunchpatch.jar` because the original
MCreator workspace was unavailable. Java was decompiled with CFR 0.152, and all
non-class JAR entries were extracted into `src/main/resources`.

The Java is a best-effort decompilation, not original source. In particular,
Minecraft references retain SRG names in many files; MCreator procedure graphs,
workspace metadata, and the original build configuration cannot be recovered
from the JAR. The build files therefore provide a Forge 1.20.1 / Java 17
starting point, not proof of the original toolchain. The JAR does not identify
the exact Forge patch, GeckoLib version, or MCreator version. Forge 47.2.0 and
GeckoLib 4.4.9 are compatibility-based selections; MCreator is not a runtime
compile dependency.

The archive declares `primepunch`, Minecraft `[1.20.1]`, and Forge loader
`[47,)`. GeckoLib and Player Animator APIs are referenced by the compiled
classes. The original archive also lists `geckolib`, `playeranimator`, and
`use_compiled_mods` as optional mod dependencies.

## Layout

- `src/main/java/net/mcreator/primepunch/` — decompiled Java classes
- `src/main/resources/` — extracted metadata, assets, models, animations,
  textures, sounds, and data resources
- `RECOVERY_NOTES.md` — damage inventory, Saitama/Serious Punch findings, and
  build limitations

No upgrade behavior has been changed. `primepunchpatch.jar` remains the
untouched source archive.

## Build attempt

The build is configured for Forge 1.20.1, ForgeGradle 6.x, and Java 17.
Compilation still requires resolving Forge, GeckoLib, and Player Animator
artifacts from their upstream repositories. Decompiled SRG method and field
names may also need remapping before this can compile against official
development mappings. The first `compileJava` attempt stopped at ForgeGradle
plugin resolution; see `RECOVERY_NOTES.md` for the exact failure.
