# SEMI 26.4.1 port notes

Based on the `26.3` branch (1.1.24+26.3). Branch to publish as: `26.4`.

## Versions

| | 26.3 | 26.4.1 |
|---|---|---|
| Minecraft | 26.3 | 26.4.1 (plain 26.4 is not tested and not claimed) |
| Fabric Loader / Fabric API | see `26.3` | 0.20.1 / 0.170.1+26.4.1 |
| NeoForge | 26.3.0.x | 26.4.1.5-beta (only beta builds exist) |
| JEI API | 31.4 | 32.5.0.18 |
| ModMenu | 21.0.0-beta.1 | 22.0.0-rc.3 |
| architectury-plugin / loom-no-remap | see `26.3` | 3.5.171 / 1.17.495 |

## Decisions

- **G1. Same recipe as 26.2 and 26.3.** The community fork's 26.3 to 26.4 changes were applied on top of SEMI's `26.3`, and SEMI's own fixes won every conflict.
- **G2. `Widget#extractRenderState` with four arguments stays.** 26.4's `Renderable` has only the one argument method. `Widget` implements it by calling the four argument one, so addon widgets compile unchanged. The fork made the new method `final`; SEMI does not, so an addon can override it.
- **G3. Tooltip spacing stays as in 26.3.** The last argument of `GuiGraphicsExtractor.tooltip` went from a boolean to a number of lines before the extra space. `1` is what `true` was; the fork passes `0`.
- **G4. `FormattedText.visit` is bounded in 26.4.** JEMI uses `visitUnbounded`, which is the old behaviour.
- **G5. `EmiMath.clamp`** replaces the removed `Mth.clamp`. `Math.clamp` throws when the minimum is above the maximum, which small windows can cause; `Mth.clamp` did not.
- **G6. The screenshot recorder waits for the GPU copy** with `RenderSystem.queueFencedTask`, because `copyTextureToBuffer` no longer takes a callback.
- **G7. JEI 32 recipe buttons** (`addButton`, `addCycleButton`) return a widget that keeps its state but is not drawn, as in the fork.

## Public API

The `-api` jars of 26.3 and 26.4.1 were compared member by member on both loaders: nothing removed or changed, one addition (`Widget#extractRenderState(GuiGraphicsExtractor)`). Minecraft types in signatures changed on Minecraft's side, so addons still have to be rebuilt.

## Known issues, already in 26.3

- Hovering an item that is not in a slot (a stonecutter recipe, a villager trade) and pressing the recipe or uses key does nothing: `lastStackTooltipRendered` is cleared at the end of the frame that sets it, before any key press can read it. It has been so since the foreground pass was moved after the vanilla tooltip.
- The item tags `cluster_max_harvestables`, `completes_find_tree_tutorial` and `dampens_vibrations` have no English name.

## Testing

- Both loaders build. The repository has no unit tests.
- Dedicated server: NeoForge starts, runs commands and stops cleanly. Fabric starts and stops cleanly in GameTest mode; a normal start was only taken as far as the EULA prompt.
- Joining a server, tested on both loaders with a small protocol client instead of the game: the number provider values arrive once, during configuration, equal the server's and cover all 347 fuels and 122 compostable items; the recipes are sent; the values are sent again after `/reload`; a client without SEMI joins and is sent no values.
- Client, single player 26.4.1, same result on both loaders: item list, search (`@`, `#`, `|`, `-`), recipe key, category pages, filling a crafting table, stonecutter and furnace, recipe tree, config screen, favorites, recipe screenshots, `/reload`.
- Client, NeoForge only: tooltip search (`$`), following a slot to another recipe and back, the uses key, clicking an item in the list, dragging the recipe tree, config search. This is shared code, but it was not exercised on Fabric.
- Not tested: the game itself connected to a remote server, JEI or ModMenu installed, other mods' plugins.
- NeoForge lists 182 fuel entries and Fabric 183: fuels are grouped by item tag, and the loaders ship different tags.
