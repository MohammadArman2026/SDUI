# Cars24 SDUI (Android)

Server-driven UI engine built in Kotlin + Jetpack Compose. The client downloads (or loads) a JSON screen description and turns it into real Compose UI — without baking the Cars24 home layout into Kotlin.

## Why Cars24 Home

I picked the **Cars24 Home / Landing** screen because one page already has enough going on: search, tabs, image rails, grids, a car card, promo carousel, showrooms, branding, and bottom nav. If the schema can express this without inventing a `CarCardComponent`, it can probably express the next marketing page too.

## How to run

1. Open the project in Android Studio (AGP 8.12+).
2. Sync Gradle and run the `app` module.
3. Use the **SDUI / Static** toggle in the top bar to flip between the JSON-driven screen and the hand-written baseline.

Images come from Unsplash, so the device needs network. The mock “server” is just `app/src/main/assets/home.json` — edit that file, re-run, and the UI changes with no Kotlin edits.

## How it works

```
home.json
  → JsonParser        (DTO tree)
  → ComponentMapper   (sealed Component / Screen)
  → RendererEngine
  → ComponentRegistry (KClass → renderer)
  → Compose
```

A few rules I stuck to:

- Renderers never touch DTOs. They only see domain models.
- Lookup is O(1) by `KClass` — no giant `when (component)` in the render path.
- Children always go back through `RendererEngine`, so nesting stays recursive.
- Styles go through `StyleMapper`. Actions go through `ActionDispatcher` into ports (`Navigator`, `Analytics`, `ApiClient`, `Logger`) — no `NavController` leaking into renderers.
- Unknown JSON types become `UnknownComponent` and show a fallback card. The rest of the page still renders. There’s a deliberate `FutureWidget` in `home.json` to demo that.

### Packages

| Package                    | What lives there                    |
|----------------------------|-------------------------------------|
| `core/model`               | Sealed components, screen, style    |
| `core/dto` + `core/parser` | JSON shapes + parse                 |
| `core/ComponentMapper`     | DTO → domain                        |
| `core/registry`            | Renderer registration               |
| `core/renderer`            | Engine + per-type Compose renderers |
| `core/style`               | Style → Modifier                    |
| `core/action`              | Actions + dispatcher + ports        |
| `app/`                     | Wiring + Android adapters           |
| `feature/home`             | Home screen (SDUI + static)         |

## Schema shape

Every node looks roughly like this:

```json
{
  "id": "buy_rail",
  "type": "LazyRow",
  "props": { },
  "style": { },
  "action": { "type": "navigate", "route": "…" },
  "children": [ ]
}
```

`type` only exists on the wire. Once mapped, you get a sealed Kotlin type. I deliberately avoided app-specific types — a car card is just `Column` + `Image` + `Text` + `Chip` + `Button` stacked together. The screen envelope carries `version`, `screenId`, and `components`.

## Versioning (what I’d do in production)

- `Screen.version` lets the client reject or migrate payloads it doesn’t understand.
- Unknown `type` → fallback card, not a crash.
- `ignoreUnknownKeys` so new JSON fields don’t break old apps.
- Additive props are fine for old clients; breaking changes bump major and keep dual payloads until old app share drops.

## Trade-offs I made

| Chose                       | Instead of                    | Why                                          |
|-----------------------------|-------------------------------|----------------------------------------------|
| Generic primitives          | Domain widgets like `CarCard` | Keeps surprise screens possible              |
| Asset JSON                  | Live API                      | Enough for the assignment; no backend needed |
| Toast navigator             | Real NavHost                  | Timeboxed; ports stay swappable later        |
| Coil inside `ImageRenderer` | Pure `ImageLoader` port       | Ship images fast; still a DIP debt           |
| Nested LazyColumn + LazyRow | Flat pager feed               | Matches how Cars24 actually lays out rails   |

## Quick demo checklist

1. Cold open — home comes from JSON.
2. Tap a card / chip — action fires (toast / log).
3. Scroll to the **Unsupported Component** (`FutureWidget`) card.
4. Change a string in `home.json`, re-run — UI updates, no Kotlin change.
5. Toggle **Static** vs **SDUI** — Static skips the JSON pipeline; numbers are in `PERF.md`.

More detail: `COVERAGE.md`, `PERF.md` (measured SDUI cold/warm + jank from Logcat), `AI_WORKFLOW.md`.
