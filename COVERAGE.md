# Coverage — can this schema handle another screen?

Short answer: for another Cars24-style marketing / listing page, mostly yes. For maps, EMI math, or KYC camera flows, no — those need new client code.

## What’s registered today

Layouts: `Column`, `Row`, `Box`, `Container`, `LazyColumn`, `LazyRow`, `Grid`, `Carousel`, `Tabs`

Display: `Text`, `Image`, `Icon`, `Badge`, `Divider`, `Spacer`

Input / CTA: `Button`, `Chip`, `SearchBar`

Anything else: mapped to `UnknownComponent` and shown as a fallback card so the page doesn’t die.

## What you can already express

- Nested layouts as deep as you want
- Vertical feeds with horizontal rails and grids on the same screen
- Padding, margin, color, radius, elevation, size, weight, visibility via `style`
- Actions: navigate, open bottom sheet, analytics, API
- Screen `version` + `screenId`, plus metadata for debugging
- Unknown types without crashing

What’s *not* first-class yet (and I didn’t fake it): conditionals / expressions, real two-way form binding, gradient tokens, rich type scales, Lottie.

## Honest estimate for a screen I haven’t built

| Likely outcome                | Rough guess                                                              |
|-------------------------------|--------------------------------------------------------------------------|
| JSON only                     | ~70–85% of a list / rail / grid / text / image / CTA marketing page      |
| Small mapper + renderer tweak | New props on existing types (e.g. more text styling) — hours, not days   |
| New client renderer           | Maps, video, custom charts, EMI slider with live math, native payment UI |

### Usually JSON-only

Headers, search, chips, carousels, product cards composed from Column/Image/Text, promo banners, simple “forms” that are really buttons, bottom nav as a Row of icons + labels.

### Usually needs code

- Interactive EMI calculator
- Map / directions
- Camera / KYC
- Dense charts
- Brand motion that goes past what Modifier can do

## How I’d approach a surprise screen

1. Sketch it as a tree of primitives first — don’t invent a new type on day one.
2. Write the JSON, run it, see what shows up as unsupported.
3. Only add a renderer if composition looks ugly or is actually impossible.
4. Prefer extending `Style` / props over growing the sealed hierarchy.

That’s the whole point of keeping the schema generic: the next screen should mostly be a JSON authoring problem, not a Kotlin rewrite.
