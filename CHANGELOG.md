### SEMI
* SEMI (Seasonal EMI) is an unofficial, AI-assisted continuation of EMI by Emi (emilyploszaj). It keeps the `emi` mod id and API; do not install it alongside the original EMI.

### Port
* Ported to Minecraft 26.4.1 for Fabric and NeoForge (Java 25). Built against Fabric API 0.170.1+26.4.1, NeoForge 26.4.1.5-beta (NeoForge has only published beta builds for 26.4.1 so far; any 26.4.x from 26.4.1 on is accepted), the JEI 32.5 API and ModMenu 22.0.0-rc.3, on top of the MIT community port by link-fgfgui, merged with full attribution. Plain 26.4 is not supported.
* Rendering: 26.4 passes only the graphics extractor to widgets and screens, and the mouse position and partial tick are read from it. EMI's screens, widgets and hooks were adapted. Plugin authors: `Widget` keeps its four argument `extractRenderState`, so existing widgets compile unchanged; the new one argument version calls it.
* Container slots are widgets in 26.4, with their own hover and keyboard focus. The hovered slot lookup and the recipe book and status effect hooks follow that.
* Tooltip spacing, the recipe screenshot recorder and the config screens keep their 26.3 look on the changed vanilla methods.
* Named the 5 item tags and the fluid tag vanilla 26.4 added, and the 2 fluid tags NeoForge added, so they do not show as untranslated.

### Beta
* This is a beta. The item list, recipes, recipe filling, recipe tree and config were checked in game on both loaders in singleplayer. What a server sends to a joining client was checked without the game, so please report anything missing from the recipe lists when playing on a remote server. Running together with JEI, ModMenu or other EMI plugins is not tested on 26.4.1 yet.

### Tweaks
* JEMI (JEI compatibility) compiles against the JEI 32.5 API. The buttons that JEI 32 lets plugins add to a recipe are accepted but not drawn in EMI.
