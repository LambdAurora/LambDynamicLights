# LambDynamicLights changelog

## 1.0.0

- Initial release.
- Added dynamic lighting to the game.
 
## 1.1.0

- Added item frame dynamic lighting.
- Added API.
- Added more options.
  - Added entities dynamic lighting toggle.
  - Added block entities dynamic lighting toggle.
- Added block entity dynamic lighting.
  - Allow dynamic lighting for block entities without block states.
  - Should not be used in cases where block states can be used.
- Added compatibility with [Lil Tater Reloaded](https://github.com/Yoghurt4C/LilTaterReloaded).
  - Lil taters will light up the area if they hold an item emitting light.
- Fixed light not moving when light source was moving too slow.
- Fixed lighting errors with Sodium.

## 1.2.0

- Added water-sensitive check for items and light sources.
  - Added data item tag `#lambdynlights:water_sensitive` which lists every item which can't light up in the water.
  - Added an option to enable/disable the feature
- Updated [SpruceUI] to 1.5.6 to fix latest snapshots issues.
- Added "early/WIP" compatibility with [Canvas Renderer].
  - Added a warning message about performance issues. 
- Fixed a crash with [Sodium] rc7 with smooth lighting set to HIGH.
 
### 1.2.1

- Added TNT dynamic lighting.
- Added lighting options for TNT and Creepers.
- Added luminance value to Fire charge item.
- Updated [SpruceUI] to 1.5.8
- Fixed player dynamic lighting not getting tracked when changing dimensions.

### 1.2.2

- Changed video options dynamic lighting button to redirect to LambDynamicLights settings.
- Fixed random crash.

## 1.3.0

- Added Simplified Chinese translations.
- Added German translations.
- Added Mexican Spanish translations ([#13](https://github.com/LambdAurora/LambDynamicLights/pull/13)).
- Added Polish translations ([#15](https://github.com/LambdAurora/LambDynamicLights/pull/15)).
- Added Russian translations ([#9](https://github.com/LambdAurora/LambDynamicLights/pull/9)).
- Added spectral arrow as item emitting light ([#17](https://github.com/LambdAurora/LambDynamicLights/pull/17)).
- Added dynamic lighting on glowing entities ([#17](https://github.com/LambdAurora/LambDynamicLights/pull/17)).
- Updated to Minecraft 1.16.2
- Updated [SpruceUI] to 1.6.2.
- Fixed dynamic lighting update issues at chunk borders ([#12](https://github.com/LambdAurora/LambDynamicLights/issues/12)).
- Fixed water-sensitive items lighting up in water on dedicated servers. ([#3](https://github.com/LambdAurora/LambDynamicLights/issues/3))
  - Added new JSON API to add item luminance and water-sensitivity through resource packs.
  - Added `DynamicLightHandler#isWaterSensitive` to make some entities water-sensitive like the blaze.
- Fixed incompatibility with future [Sodium] versions. ([#6](https://github.com/LambdAurora/LambDynamicLights/issues/6))

### 1.3.1

- Fixed entity lighting issue with [Sodium] 0.1.0. ([#23](https://github.com/LambdAurora/LambDynamicLights/issues/23))

### 1.3.2

- Added entity lighting capabilities to minecarts.
- Added `DynamicLightsInitializer` and `dynamiclights` entrypoint.
- Added Brazilian Portuguese translations.
- Added Estonian translations.
- Added Hindi translations.
- Added Turkish translations.
- Updated French translations.
- Fixed memory leak in dynamic light source tracking. ([#30](https://github.com/LambdAurora/LambDynamicLights/issues/30))

### 1.3.3

- Added Italian translations ([#40](https://github.com/LambdAurora/LambDynamicLights/pull/40)).
- Optimized dynamic lighting update methods.
- Fixed crash when leaving world with some minimaps mods. ([#37](https://github.com/LambdAurora/LambDynamicLights/issues/37), [#41](https://github.com/LambdAurora/LambDynamicLights/issues/41))
- Fixed crash with Immersive Portals ([#39](https://github.com/LambdAurora/LambDynamicLights/issues/39)).
- Updated [SpruceUI], and Fabric API dependencies.

### 1.3.4

- Fix ghost dynamic light source ([#47](https://github.com/LambdAurora/LambDynamicLights/issues/47)).
- Fix missing background in settings screen.
- Updated [SpruceUI].

## 2.0.0

- Updated to Minecraft 1.17.
- Updated to Java 16.
- Added dynamic lighting to the Glow Squid.
- And more.

### 2.0.1

- Fixed mixin warnings ([#65](https://github.com/LambdAurora/LambDynamicLights/issues/65)).
- Removed any usage of a library.
- Updated [SpruceUI].

### 2.0.2

- Added Swedish translations ([#68](https://github.com/LambdAurora/LambDynamicLights/pull/68)).
- Block items now respect the `BlockStateTag` in item's NBT ([#71](https://github.com/LambdAurora/LambDynamicLights/issues/71)).
- Fixed glow item frames not emitting light ([#63](https://github.com/LambdAurora/LambDynamicLights/issues/63)).
- Fixed minecart not emitting light when holding a light source ([#70](https://github.com/LambdAurora/LambDynamicLights/issues/70)).
- Fixed glow berries not emitting light ([#72](https://github.com/LambdAurora/LambDynamicLights/issues/72)).
- Fixed glow squids not dimming when attacked ([#75](https://github.com/LambdAurora/LambDynamicLights/issues/75)).
- Fixed LambDynamicLights not rebuilding the correct chunks when at Y -18 or Y -50 ([#76](https://github.com/LambdAurora/LambDynamicLights/issues/76)).

## 2.1.0

- Added individual entity toggles ([#64](https://github.com/LambdAurora/LambDynamicLights/issues/64), [#79](https://github.com/LambdAurora/LambDynamicLights/issues/79)).
- Optimized hot methods `maxDynamicLightLevel` and `updateTracking` ([#84](https://github.com/LambdAurora/LambDynamicLights/pull/84)).
- Use `HashSet` for `dynamicLightSources` ([#85](https://github.com/LambdAurora/LambDynamicLights/pull/85)).
- Cache config values for better performances ([#80](https://github.com/LambdAurora/LambDynamicLights/issues/80)).

### 2.1.1

- Updated to Minecraft 1.19.
- Updated [SpruceUI].
- Updated [pridelib].

### 2.1.2

- Fixed dependencies declaration.

## 2.2.0

- Added option to disable self dynamic lighting.
- Updated Russian translations ([#116](https://github.com/LambdAurora/LambDynamicLights/pull/116), [#121](https://github.com/LambdAurora/LambDynamicLights/pull/121)).
- Added Ukrainian translations ([#120](https://github.com/LambdAurora/LambDynamicLights/pull/120)).

## 2.3.0

- Added Traditional Chinese translations ([#142](https://github.com/LambdAurora/LambDynamicLights/pull/142)).
- Updated Brazilian Portuguese translations ([#135](https://github.com/LambdAurora/LambDynamicLights/pull/135)).
- Updated Simplified Chinese translations ([#133](https://github.com/LambdAurora/LambDynamicLights/pull/133)).
- Updated to Minecraft 1.19.4 ([#144](https://github.com/LambdAurora/LambDynamicLights/pull/144)).
- Updated [SpruceUI].
- Updated [pridelib].

### 2.3.1

- Fixed ATLauncher configuration somehow ([#152](https://github.com/LambdAurora/LambDynamicLights/pull/152)).
- Updated to Minecraft 1.20 ([#156](https://github.com/LambdAurora/LambDynamicLights/pull/156))
- Updated [SpruceUI].
- Updated night config.

### 2.3.2

- Fixed Fabric API (Indigo Renderer) compatibility
  (by [#182](https://github.com/LambdAurora/LambDynamicLights/pull/182),
  issue [#172](https://github.com/LambdAurora/LambDynamicLights/issues/172)).
- Fixed Sodium compatibility
  (by [#178](https://github.com/LambdAurora/LambDynamicLights/pull/178), 
  issue [#175](https://github.com/LambdAurora/LambDynamicLights/issues/175)).
- Fixed Minecraft version restriction.
- Cleaned up some item light source code.

### 2.3.3

- Added Japanese translations ([#187](https://github.com/LambdAurora/LambDynamicLights/pull/187)).
- Updated to Minecraft 1.20.2 ([#194](https://github.com/LambdAurora/LambDynamicLights/pull/194)).
  - Fixed settings screen crash ([#186](https://github.com/LambdAurora/LambDynamicLights/issues/186)).
- Fixed usage of the Fabric mod identifier ([#188](https://github.com/LambdAurora/LambDynamicLights/issues/188)).

### 2.3.4

- Added Indonesian translations ([#203](https://github.com/LambdAurora/LambDynamicLights/pull/203)).
- Updated Ukrainian translations ([#195](https://github.com/LambdAurora/LambDynamicLights/pull/195)).
- Updated to Minecraft 1.20.4 ([#202](https://github.com/LambdAurora/LambDynamicLights/pull/202)).

## 3.0.0

- Changed how item light sources are defined in resource packs:
  - Now item light sources support a wide-range of selection predicates thanks to data-driven improvements in the base game.
    - This means enchanted items can now selectively light up, this should mostly address ([#89](https://github.com/LambdAurora/LambDynamicLights/issues/89)).
  - Please refer yourself to the documentation for more details.
- Updated to Minecraft 1.21 ([#227](https://github.com/LambdAurora/LambDynamicLights/pull/227)).
- Updated configuration library.
  - Configuration corruption should now be fixed.
- Updated Mexican Spanish translations ([#214](https://github.com/LambdAurora/LambDynamicLights/pull/214)).
- Updated Italian translations ([#232](https://github.com/LambdAurora/LambDynamicLights/pull/232)).
- Updated Polish translations ([#235](https://github.com/LambdAurora/LambDynamicLights/pull/235)).
- Removed block entity lighting as the use-case was extremely niche.
  - This may be re-introduced if a valid use-case is found.
- Switched license to [Lambda License](https://github.com/LambdAurora/LambDynamicLights/blob/bbefb8860bca2e797f8a2ba8a59d1120b6e1c7b4/LICENSE).

### 3.0.1

- Fixed crash due to Mixin plugin ([#239](https://github.com/LambdAurora/LambDynamicLights/issues/239)).

## 3.1.0

- Improved general performances, especially in worst-case scenarios.
- Added support for falling block entities ([#93](https://github.com/LambdAurora/LambDynamicLights/issues/93)).
- Added settings access in Sodium.
- Updated Simplified Chinese translations ([#242](https://github.com/LambdAurora/LambDynamicLights/pull/242)).

### 3.1.1

- Fixed in-world item light source data reload not applying.

### 3.1.2

- Added base light of 8 to allays.
- Fixed dynamic lighting of various projectiles.
- Fixed water-sensitive items lighting up underwater while they shouldn't.

### 3.1.3

- Fixed item frames and other "block-attached" entities not ticking properly on the integrated server.

### 3.1.4

- Added support for Trinkets and Accessories.

## 3.2.0

- Updated to Minecraft 1.21.2.
- Added base light of 8 to allays.
- Improved settings GUI, especially the entity dynamic light sources list.
- Tweaked the new dynamic lighting engine introduced in 3.1.0.
- Updated Estonian translations ([#243](https://github.com/LambdAurora/LambDynamicLights/pull/243)).
- Updated [SpruceUI].

### 3.2.1

- Same changes as v3.1.1 but for 1.21.3.
- Fixed in-world item light source data reload not applying.

### 3.2.2

- Same changes as v3.1.2 but for 1.21.3.
- Fixed dynamic lighting of various projectiles.
- Fixed water-sensitive items lighting up underwater while they shouldn't.

### 3.2.3

- Same changes as v3.1.3 but for 1.21.3.
- Fixed item frames and other "block-attached" entities not ticking properly on the integrated server.

### 3.2.4

- Same changes as v3.1.4 but for 1.21.3.
- Added support for Trinkets and Accessories.

## 4.0.0

- Added the ability to define entity light sources in resource packs.
  - Please refer yourself to the documentation for more details.
- Added display entities dynamic lighting ([#209](https://github.com/LambdAurora/LambDynamicLights/issues/209)).
  - This affects both block and item displays.
  - If a custom brightness is defined then dynamic lighting disables itself.
- Added a new API to define fully custom dynamic lighting of varying shapes.
  - Added dynamic lighting to Beacon beams ([#115]).
  - Added dynamic lighting to End Gateway beams ([#115]).
  - Added dynamic lighting to Guardian lasers ([#115]).
- Added debug settings and renderers to facilitate debugging.
  - Added a debug renderer of active dynamic lighting cells.
  - Added a debug renderer to display chunk rebuilds.
  - Added a debug renderer of dynamic light levels.
  - Added a debug renderer of display the bounding boxes of custom dynamic light sources.
- Updated the data displayed in the F3 HUD to show more information about dynamic lighting.
- Refactored heavily the ticking of entity dynamic lighting to make it more abstract.
- Refactored heavily how chunk rebuilds are queued and how dynamic light sources are represented.
- Fixed API publication for loom-based setups.
- Added Upside-down English translations ([#254](https://github.com/LambdAurora/LambDynamicLights/pull/254)).
- Updated Dutch translations ([#252](https://github.com/LambdAurora/LambDynamicLights/pull/252)).
- Updated German translations ([#253](https://github.com/LambdAurora/LambDynamicLights/pull/253)).
- Updated Italian translations ([#255](https://github.com/LambdAurora/LambDynamicLights/pull/255)).
- Updated [SpruceUI].

### 4.0.1

- Added Malay and Malay (Jawi) translations ([#256](https://github.com/LambdAurora/LambDynamicLights/pull/256)).
- Fixed Upside-down English translations ([#257](https://github.com/LambdAurora/LambDynamicLights/pull/257)).
- Fixed custom dynamic light sources sometimes not updating previously lit chunks.

### 4.0.2

- Improved loading/saving of the configuration file, this should significantly reduce corruption issues.
  - If the file still somehow corrupts, now the file is backed up and a default configuration is loaded instead.
- Added support for Curios. This is only relevant with Sinytra Connector or forks.
- Fixed entity dynamic light sources not being saved and loaded at/from the right path in the configuration.
- Fixed throwable item projectiles with the `Item` property set not emitting light if the item emits light ([#265](https://github.com/LambdAurora/LambDynamicLights/issues/265)).
- Updated Traditional Chinese translations ([#261](https://github.com/LambdAurora/LambDynamicLights/pull/261)).
- Updated Turkish translations ([#263](https://github.com/LambdAurora/LambDynamicLights/pull/263)).
- Updated Simplified Chinese translations ([#264](https://github.com/LambdAurora/LambDynamicLights/pull/264)).
- Updated [SpruceUI].

## 4.1.0

- Added datagen and helper methods to API ([#267](https://github.com/LambdAurora/LambDynamicLights/pull/267)).
  - This should allow any modders who wishes to datagen LambDynamicLights item or entity light source JSON files to do so easily.
- Moved `lambdynlights:glow_squid`, `lambdynlights:magma_cube`, `lambdynlights:water_sensitive`, and `lambdynlights:wet_sensitive` to the API artifact.
  - The water sensitivity setting doesn't affect entity luminance anymore (items are still affected), however this still can be tweaked through resource packs.

### 4.1.1

- Backports some changes from the v4.2.0 versions.
- Fixed `/reload` crash ([#275](https://github.com/LambdAurora/LambDynamicLights/issues/275)).
- Added Spanish translations ([#268](https://github.com/LambdAurora/LambDynamicLights/pull/268)).
- Added missing Spanish Mexican translations from Spanish translations as a stop-gap.
- Updated German translations (thanks zOnlyKroks).
- Updated Russian translations ([#269](https://github.com/LambdAurora/LambDynamicLights/pull/269)).
- Updated Brazilian Portuguese translations ([#270](https://github.com/LambdAurora/LambDynamicLights/pull/270)).
- Updated Vietnamese translations ([#276](https://github.com/LambdAurora/LambDynamicLights/pull/276)).
- Updated [Yumi Commons] for better dependency resolution.

### 4.1.2

- Updated [Yumi Commons] to fix a crash on NeoForge with Sinytra Connector due to bad handling of JPMS.

### 4.1.3

- Backports some changes from the v4.2.7:
  - Added Argentine Spanish translations ([#279](https://github.com/LambdAurora/LambDynamicLights/pull/279)).
  - Updated Chinese translations ([#281](https://github.com/LambdAurora/LambDynamicLights/pull/281)).
  - Made tab in Sodium GUI translatable ([#282](https://github.com/LambdAurora/LambDynamicLights/pull/282)).

### 4.1.4

- Backports some changes from the v4.3.1:
  - Switched to [Yumi Minecraft Foundation Library] for entrypoint management and mod discovery.
    - This allows to use entrypoints more reliably on NeoForge and with full support of Sinytra Connector.
      Such entrypoints can be added through the `yumi:entrypoints` custom property.
    - This is a step towards better and official support of NeoForge.
  - Added debug information to crash reports.
  - Updated Turkish translations ([#285](https://github.com/LambdAurora/LambDynamicLights/pull/285)).
  - Updated Chinese translations ([#286](https://github.com/LambdAurora/LambDynamicLights/pull/286)).
  - Updated Italian translations ([#287](https://github.com/LambdAurora/LambDynamicLights/pull/287)).
  - Updated Polish translations ([#288](https://github.com/LambdAurora/LambDynamicLights/pull/288)).

### 4.1.5

- Backports some fixes from v4.3.2:
  - Fixed various crashes due to early Minecraft classes being loaded ([#289](https://github.com/LambdAurora/LambDynamicLights/issues/289)).
  - Updated [Yumi Minecraft Libraries: Foundation].

### 4.1.6

- Backports some changes from the v4.3.3:
  - Fixed some crashes related to debug renderers.

## 4.2.0

- Updated to Minecraft 1.21.5.
- Added dynamic lighting to Firefly particles.
- Added support for entity component predicates.
- Updated [SpruceUI].

### 4.2.1

- Fixed a crash on start due to a bad mixin remap.
- Fixed the throwable item projectiles entity dynamic light source JSON.

### 4.2.2

- Fixed French and French Canadian translations.
- Added Spanish translations ([#268](https://github.com/LambdAurora/LambDynamicLights/pull/268)).
- Added missing Spanish Mexican translations from Spanish translations as a stop-gap.
- Updated German translations (thanks zOnlyKroks).

### 4.2.3

- Hotfix performance issues due to a wrong Mixin injection.

### 4.2.4

- Updated Russian translations ([#269](https://github.com/LambdAurora/LambDynamicLights/pull/269)).
- Updated Brazilian Portuguese translations ([#270](https://github.com/LambdAurora/LambDynamicLights/pull/270)).

### 4.2.5

- Fixed `/reload` crash ([#275](https://github.com/LambdAurora/LambDynamicLights/issues/275)).
- Updated Vietnamese translations ([#276](https://github.com/LambdAurora/LambDynamicLights/pull/276)).
- Updated [Yumi Commons] for better dependency resolution.

### 4.2.6

- Updated [Yumi Commons] to fix a crash on NeoForge with Sinytra Connector due to bad handling of JPMS.

### 4.2.7

- Added Argentine Spanish translations ([#279](https://github.com/LambdAurora/LambDynamicLights/pull/279)).
- Updated Chinese translations ([#281](https://github.com/LambdAurora/LambDynamicLights/pull/281)).
- Made tab in Sodium GUI translatable ([#282](https://github.com/LambdAurora/LambDynamicLights/pull/282)).

### 4.2.8

- Backports some changes from the v4.3.1:
  - Switched to [Yumi Minecraft Foundation Library] for entrypoint management and mod discovery.
    - This allows to use entrypoints more reliably on NeoForge and with full support of Sinytra Connector.
      Such entrypoints can be added through the `yumi:entrypoints` custom property.
    - This is a step towards better and official support of NeoForge.
  - Updated Turkish translations ([#285](https://github.com/LambdAurora/LambDynamicLights/pull/285)).
  - Updated Chinese translations ([#286](https://github.com/LambdAurora/LambDynamicLights/pull/286)).
  - Updated Italian translations ([#287](https://github.com/LambdAurora/LambDynamicLights/pull/287)).
  - Updated Polish translations ([#288](https://github.com/LambdAurora/LambDynamicLights/pull/288)).

### 4.2.9

- Backports some fixes from v4.3.2:
  - Fixed various crashes due to early Minecraft classes being loaded ([#289](https://github.com/LambdAurora/LambDynamicLights/issues/289)).
  - Updated [Yumi Minecraft Libraries: Foundation].

### 4.2.10

- Backports some changes from the v4.3.3:
  - Fixed some crashes related to debug renderers.

## 4.3.0

- Updated to Minecraft 1.21.6.
- Updated [SpruceUI].
- Updated [pridelib].

### 4.3.1

- Switched to [Yumi Minecraft Libraries: Foundation] for entrypoint management and mod discovery.
  - This allows to use entrypoints more reliably on NeoForge and with full support of Sinytra Connector.
    Such entrypoints can be added through the `yumi:entrypoints` custom property.
  - This is a step towards better and official support of NeoForge.
- Updated Turkish translations ([#285](https://github.com/LambdAurora/LambDynamicLights/pull/285)).
- Updated Chinese translations ([#286](https://github.com/LambdAurora/LambDynamicLights/pull/286)).
- Updated Italian translations ([#287](https://github.com/LambdAurora/LambDynamicLights/pull/287)).
- Updated Polish translations ([#288](https://github.com/LambdAurora/LambDynamicLights/pull/288)).
- Updated [SpruceUI].

### 4.3.2

- Fixed various crashes due to early Minecraft classes being loaded ([#289](https://github.com/LambdAurora/LambDynamicLights/issues/289)).
- Updated [Yumi Minecraft Libraries: Foundation].

### 4.3.3

- Fixed some crashes related to debug renderers.

## 4.4.0

- Added Warden Sonic Boom attack particles dynamic lighting ([#307](https://github.com/LambdAurora/LambDynamicLights/issues/307)).
- Added option to control whether the Glowing effect gives dynamic lighting to entities ([#140](https://github.com/LambdAurora/LambDynamicLights/issues/140)).
- Added a keybind to toggle ON/OFF first-person dynamic lighting.
  - This may be useful to users who use shaders with first-person dynamic lighting included.
    With the addition of an additional mod, or Vanilla in 1.21.9,
    it is also possible to bind this to the same key which toggles shaders ([#248](https://github.com/LambdAurora/LambDynamicLights/issues/248)).
- Added support for Fabric resource conditions in dynamic light source files.
  - Fixed [#309](https://github.com/LambdAurora/LambDynamicLights/issues/309).
- Improved handling of capacity limit of the spatial lookup, making it resize dynamically ([#292](https://github.com/LambdAurora/LambDynamicLights/issues/292)).
  - If you had issues with too many light sources, this should at least fix the lack of light updates,
    however this still can affect performances.
- Fixed leak of the tracking of dynamic lighting of Firefly particles.
- Updated Ukrainian translations ([#304](https://github.com/LambdAurora/LambDynamicLights/pull/304)).
- Updated [Yumi Minecraft Libraries: Foundation].

### 4.4.1

- Updated [Yumi Minecraft Libraries: Foundation].
  - This fixes a crash with some mods that specified `null` values in their custom properties.

## 4.5.0

- Added full support for NeoForge.
  - The published JAR works on both Fabric and NeoForge.
- Fixed crashes with AsyncParticles ([#312](https://github.com/LambdAurora/LambDynamicLights/issues/312)).
- Updated Vietnamese translations ([#310](https://github.com/LambdAurora/LambDynamicLights/pull/310)).
- Updated [Yumi Minecraft Libraries: Foundation].

### 4.5.1

- Fixed and improved the Maven publication metadata.
- (NeoForge) Fixed crashes with Accessories due to bad remapping.
- Updated [Yumi Minecraft Libraries: Foundation].

## 4.6.0

- API changes:
  - Deprecated for removal `ItemLightSourceManager.RegisterContext::registryAccess`
    and `EntityLightSourceManager.RegisterContext::registryAccess`
    in favor of `ItemLightSourceManager.RegisterContext::registryLookup`
    and `EntityLightSourceManager.RegisterContext::registryLookup` respectively.
- Updated [Yumi Minecraft Libraries: Foundation].
  - This may fix some synchronization issues on Fabric.

## 4.7.0

- Updated to Minecraft 1.21.9.
  - F3 debug entries are now configurable.
  - Made Copper Torch water-sensitive like the other torches.
- Made settings accessible again from the "LambDynamicLights" mod in ModMenu.
  - Since release 4.5.0 the settings were only accessible from the child mod "LambDynamicLights - Runtime".
- Updated [SpruceUI].
- Updated [Yumi Minecraft Libraries: Foundation].

### 4.7.1

- Improved reliability of mod initialization on NeoForge.

### 4.7.2

- Improved automatic deduction of dynamic lighting from block items by considering their components.
  - The Light block item now lights up with the correct luminance level with dynamic lighting.
- Fixed "Glowing Effect" option not being saved ([#316](https://github.com/LambdAurora/LambDynamicLights/issues/316)).

## 4.8.1

- Added dynamic light sources culling ([#318](https://github.com/LambdAurora/LambDynamicLights/issues/318)).
  - This should significantly reduce the amount of chunk section rebuilds processed, which has been one of the notorious sources of lag of this mod.
  - You can disable culling in the Performance tab of the mod in case there's glitches.
- Added adaptive ticking ([#319](https://github.com/LambdAurora/LambDynamicLights/issues/319)).
  - Light sources far away will tick a bit slower, slowing more the further away they are.
  - The distances (in chunks) for which light sources will begin to slow down is configurable in the new Performance tab of the mod.
  - Light sources behind the camera will tick a lot slower.
- Cleaned up a bit the settings screen and added explanations to the entities dynamic light sources tab.
- Updated German translations ([#320](https://github.com/LambdAurora/LambDynamicLights/pull/320)).
- Updated [Yumi Minecraft Libraries: Foundation].
  - Fixed crashes with the latest versions of NeoForge.

### 4.8.2

- Fixed crash due to null frustum.
  - This crash happens very inconsistently upon joining a world, when the first client tick happens but the frustum is not yet setup.

### 4.8.3

- Fixed integration with Sodium Options API.
- Updated Upside-down English translations.
- Updated Turkish translations ([#326](https://github.com/LambdAurora/LambDynamicLights/pull/326)).

### 4.8.4

- Fixed bad API identifier in NeoForge JarJar metadata.
  - This fixes some issues loading newer versions of LambDynamicLights with mods that include its API JAR on NeoForge.
- Updated Vietnamese translations ([#330](https://github.com/LambdAurora/LambDynamicLights/pull/330)).

### 4.8.5

- Fixed bad Maven metadata which prevented auto-import of some libraries needed by LambDynamicLights.
  - This update is only technical, as such this update only affects the publishing of the mod for other modders to use.

### 4.8.6

- Improved dynamic lighting crash report data to be less confusing.
- Fixed an obscure conflict with mods bundling a modified and older implementation of LambDynamicLights.
  - *Developer's Note: this issue is specifically caused by Mixin loosing track of who is the owner of a `@Unique` field across inheritance.
    The fix is to only rely on the interface methods that should be unique enough to prevent future issues.
    This also means this is an issue which is load-order dependent.*

### 4.8.7

- Fixed Warden Sonic Boom dynamic light toggle not working ([#341](https://github.com/LambdAurora/LambDynamicLights/issues/341)).
- Added Korean translations ([#333](https://github.com/LambdAurora/LambDynamicLights/pull/333)).
- Updated Ukrainian translations ([#334](https://github.com/LambdAurora/LambDynamicLights/pull/334)).
- Updated Argentine Spanish translations ([#339](https://github.com/LambdAurora/LambDynamicLights/pull/339)).

### 4.8.8

- Improved compatibility by using chainable injections.
- Backported some changes:
  - Added Czech translations ([#357](https://github.com/LambdAurora/LambDynamicLights/pull/357)).
  - Updated Ukrainian translations ([#355](https://github.com/LambdAurora/LambDynamicLights/pull/355)).
  - Updated Traditional Chinese translations ([#363](https://github.com/LambdAurora/LambDynamicLights/pull/363), [#365](https://github.com/LambdAurora/LambDynamicLights/pull/365)).
  - Updated Simplified Chinese translations ([#364](https://github.com/LambdAurora/LambDynamicLights/pull/364), [#365](https://github.com/LambdAurora/LambDynamicLights/pull/365)).
  - Updated Japanese translations ([#365](https://github.com/LambdAurora/LambDynamicLights/pull/365)).
  - Fixed Simplified Chinese translations ([#368](https://github.com/LambdAurora/LambDynamicLights/issues/368)).

### 4.8.9

- Notice: this is the End-of-Life update for LambDynamicLights on Minecraft 1.21.
- Fixed recurring crashes with `null` chunk rebuild scheduler.
- Updated Sodium configuration screen compatibility with Sodium 0.8.x ([#377](https://github.com/LambdAurora/LambDynamicLights/issues/377)).
- Backported some changes:
  - Fixed beacon beam still emitting light after being obstructed ([#381](https://github.com/LambdAurora/LambDynamicLights/issues/381)).

### 4.8.10

- Notice: this is the End-of-Life update for LambDynamicLights on Minecraft 1.21.
- Added the mod icon to the Sodium configuration screen ([#390](https://github.com/LambdAurora/LambDynamicLights/pull/390)).

### 4.8.11

- Notice: this is the End-of-Life update for LambDynamicLights on Minecraft 1.21.
- Fixed duplicate keybind corrupting `options.txt` ([#311](https://github.com/LambdAurora/LambDynamicLights/issues/311), [#386](https://github.com/LambdAurora/LambDynamicLights/issues/386)).

### 4.8.12

- Notice: this is the End-of-Life update for LambDynamicLights on Minecraft 1.21.
- Backported some changes:
  - Fix light sources not being properly cleaned up when turning off dynamic lighting ([#398](https://github.com/LambdAurora/LambDynamicLights/issues/398)).

## 4.9.0

- Updated to Minecraft 1.21.11.
- Updated [SpruceUI].
- Updated [Yumi Minecraft Libraries: Foundation].

### 4.9.1

- Fixed crash with Sodium on NeoForge ([#345](https://github.com/LambdAurora/LambDynamicLights/issues/345)).

## 4.10.0

- Updated to Minecraft 26.1.
- Added Czech translations ([#357](https://github.com/LambdAurora/LambDynamicLights/pull/357)).
- Updated Ukrainian translations ([#355](https://github.com/LambdAurora/LambDynamicLights/pull/355)).
- Updated Traditional Chinese translations ([#363](https://github.com/LambdAurora/LambDynamicLights/pull/363), [#365](https://github.com/LambdAurora/LambDynamicLights/pull/365)).
- Updated Simplified Chinese translations ([#364](https://github.com/LambdAurora/LambDynamicLights/pull/364), [#365](https://github.com/LambdAurora/LambDynamicLights/pull/365)).
- Updated Japanese translations ([#365](https://github.com/LambdAurora/LambDynamicLights/pull/365)).
- Updated [SpruceUI].
- Updated [Yumi Minecraft Libraries: Foundation].

### 4.10.1

- Readded Trinkets compatibility with Trinkets Updated ([#367](https://github.com/LambdAurora/LambDynamicLights/issues/367)).
- Fixed Simplified Chinese translations ([#368](https://github.com/LambdAurora/LambDynamicLights/issues/368)).
- Updated [Yumi Minecraft Libraries: Foundation].

### 4.10.2

- Improved compatibility by using chainable injections.

### 4.10.3

- Fixed beacon beam still emitting light after being obstructed ([#381](https://github.com/LambdAurora/LambDynamicLights/issues/381)).
- Updated [Yumi Minecraft Libraries: Foundation].

## 4.11.0

- Added `lambdynlights:block` entity luminance which provides the luminance value from a given block state.
- Added `lambdynlights:cube_mob_squish` entity luminance which provides a luminance value based on the squish of a cube mob (slime, magma cube, sulfur cube, etc.).
- Deprecated `lambdynlights:magma_cube` entity luminance, replaced by `lambdynlights:cube_mob_squish`.
- Updated particle dynamic light ticking to mitigate performance issues with Particle Core, similar to AsyncParticles.

### 4.11.1

- Backported some changes:
  - Updated Malay and Malay (Jawi) translations ([#388](https://github.com/LambdAurora/LambDynamicLights/pull/388), [#389](https://github.com/LambdAurora/LambDynamicLights/pull/389)).
  - Added the mod icon to the Sodium configuration screen ([#390](https://github.com/LambdAurora/LambDynamicLights/pull/390)).
  - Fixed version display in configuration screen being misplaced with some resolutions.
  - Fixed the configuration save task thread executor not being shutdown when closing the game ([#396](https://github.com/LambdAurora/LambDynamicLights/issues/396)).
    - The configuration saving task is now using Minecraft's own I/O thread pool, which is properly shutdown.
  - Fixed inconsistent behavior with invisible entities emitting dynamic lighting ([#394](https://github.com/LambdAurora/LambDynamicLights/issues/394)).
    - The initial intent of the check was to make sure spectator entities do not emit dynamic lighting, but some forms of invisibility do not hide items in hands which should emit light.

### 4.11.2

- Backported some changes:
  - Fixed duplicate keybind corrupting `options.txt` ([#311](https://github.com/LambdAurora/LambDynamicLights/issues/311), [#386](https://github.com/LambdAurora/LambDynamicLights/issues/386)).

### 4.11.3

- Backported some changes:
  - Fix light sources not being properly cleaned up when turning off dynamic lighting ([#398](https://github.com/LambdAurora/LambDynamicLights/issues/398)).

## 4.12.0

- Updated to Minecraft 26.2.
- Added support for Sulfur Cubes.
  - A Sulfur Cube with a block emitting light will emit light.
  - When TNT explosion is active, explosive Sulfur Cubes mimic the behavior.
- Updated Trinkets compatibility.
- Updated [SpruceUI].
- Updated [Yumi Minecraft Libraries: Foundation].

### 4.12.1

- Fixed Minecraft dependency version range on NeoForge ([#387](https://github.com/LambdAurora/LambDynamicLights/issues/387)).
- Updated Malay and Malay (Jawi) translations ([#388](https://github.com/LambdAurora/LambDynamicLights/pull/388), [#389](https://github.com/LambdAurora/LambDynamicLights/pull/389)).
- Updated pribelib to fix some flag rendering issues with Vulkan.

### 4.12.2

- Added the mod icon to the Sodium configuration screen ([#390](https://github.com/LambdAurora/LambDynamicLights/pull/390)).

### 4.12.3

- Fixed version display in configuration screen being misplaced with some resolutions.
- Fixed the configuration save task thread executor not being shutdown when closing the game ([#396](https://github.com/LambdAurora/LambDynamicLights/issues/396)).
  - The configuration saving task is now using Minecraft's own I/O thread pool, which is properly shutdown.
- Fixed inconsistent behavior with invisible entities emitting dynamic lighting ([#394](https://github.com/LambdAurora/LambDynamicLights/issues/394)).
  - The initial intent of the check was to make sure spectator entities do not emit dynamic lighting, but some forms of invisibility do not hide items in hands which should emit light.

### 4.12.4

- Fixed duplicate keybind corrupting `options.txt` ([#311](https://github.com/LambdAurora/LambDynamicLights/issues/311), [#386](https://github.com/LambdAurora/LambDynamicLights/issues/386)).

### 4.12.5

- Backported some changes:
  - Fix light sources not being properly cleaned up when turning off dynamic lighting ([#398](https://github.com/LambdAurora/LambDynamicLights/issues/398)).

## 4.13.0

- Updated to Minecraft 26.3.
- Updated [SpruceUI].
- Updated [Yumi Minecraft Libraries: Foundation].

### 4.13.1

- Fix light sources not being properly cleaned up when turning off dynamic lighting ([#398](https://github.com/LambdAurora/LambDynamicLights/issues/398)).

## 4.14.0

- Updated to Minecraft 26.4.
- Updated [SpruceUI].
- Updated [Yumi Minecraft Libraries: Foundation].

### 4.14.1

- Fixed NeoForge crash ([#407](https://github.com/LambdAurora/LambDynamicLights/issues/407)).
- Updated [Yumi Minecraft Libraries: Foundation].

## 5.0.0

- Changed how item and entity light sources are defined in resource packs:
  - Both now use a shared system of identifier-based luminance providers.
    The goal is to make the data-driven item light source system as flexible as the entity one.
    Some luminance providers are common between the two, like `lambdynlights:value`, `lambdynlights:block`, etc.
  - Use a context object for luminance providers for more API flexibility.
  - Added `lambdynlights:multiply` luminance provider.
  - Added `lambdynlights:set_water_state` luminance provider that alters whether the source is considered wet or underwater when querying the child luminance providers.
  - Added the water/wet sensitive luminance providers to items.
  - Added `lambdynlights:data_components_matchers` luminance provider which matches data components.
- Removed `lambdynlights:magma_cube` entity luminance provider (replaced by `lambdynlights:cube_mob_squish`).
- Removed dynamic light ticking for no-render particles.
- Replaced the water sensitive check option.
  - This option introduced too many complexities in the handling of water in combination with the API.
  - Instead, a built-in resource pack is now available to turn off the water sensitivity of certain dynamically lit items.
- Fixed sea pickles emitting light when they shouldn't ([#405](https://github.com/LambdAurora/LambDynamicLights/issues/405)).

[SpruceUI]: https://github.com/LambdAurora/SpruceUI "SpruceUI page"
[pridelib]: https://github.com/Queerbric/pridelib "Pridelib page"
[Yumi Commons]: https://github.com/YumiProject/yumi-commons "Yumi Commons page"
[Yumi Minecraft Libraries: Foundation]: https://github.com/YumiProject/yumi-minecraft-foundation-library "Yumi Minecraft Foundation Library page"
[Sodium]: https://modrinth.com/mod/sodium "Sodium Modrinth page"
[Canvas Renderer]: https://www.curseforge.com/minecraft/mc-mods/canvas-renderer "Canvas Renderer CurseForge page"
[#115]: https://github.com/LambdAurora/LambDynamicLights/issues/115
