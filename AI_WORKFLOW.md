# AI workflow

I built this with Cursor as a coding partner and Android Studio for run / inspect / profile. Below is how I briefed the model, what I kept vs rejected, and — because the assignment grades AI collaboration — the **full Cars24 brief** plus **every prompt I actually sent** while building.

## Tools

- **Cursor** — architecture, scaffolding, renderers, `home.json`, docs
- **Android Studio** — run, Layout Inspector, Profiler
- **Logcat** — `PERF` timings, analytics stubs, unknown-component warnings

## Guardrails I kept repeating

Without these, AI happily builds a hardcoded screen dressed up as JSON:

- Clean pipeline: JSON → DTO → Mapper → Domain → Renderer
- Renderers don’t import DTOs; no giant `when (component)` in the render path
- Registry + recursion through `RendererEngine`
- Styles only via `StyleMapper`; actions only via `ActionDispatcher`
- No app-specific types (`CarCardComponent` is banned)
- Unknown types must not crash the page
- Compose Material3 + kotlinx.serialization

## Three prompt → outcome stories

### 1. Core engine

**Asked for:** production SDUI core — sealed `Component`, DTO/mapper split, registry by `KClass`, no reflection.

**Got:** package layout, sealed models, `ComponentRegistry`, `RendererEngine`, action ports.

**Rejected / rewrote:** early drafts that kept a string `type` on the domain model — that fought the registry design.

### 2. Layout renderers

**Asked for:** Column / Row / Box / Lazy* / Grid, children only via `RendererEngine`.

**Got:** separate renderers + weight/align child slots.

**Rejected / rewrote:** applying full `StyleMapper` on parent *and* child slots (double padding). Kept weight/align on the slot only.

### 3. Cars24 home from the assignment

**Asked for:** build home from screenshots using only JSON primitives + README / PERF / COVERAGE / AI_WORKFLOW.

**Got:** `home.json`, parser/mapper wiring, SDUI + static screens, docs.

**Rejected / rewrote:** temptation to add `CarCardRenderer` / `ShowroomRenderer`. Cards stay composed from Column / Image / Text / Chip.

## One AI failure

AI tried `BuildConfig.DEBUG` inside `UnknownComponentRenderer`, and earlier wired Coil + `LocalContext` too tightly into core image rendering.

That’s wrong — core shouldn’t depend on `:app` or a specific image stack. Caught it with a checklist: Android stays out of domain, ports for side effects. `showMetadata` is injected now; Coil in `ImageRenderer` is still called out as debt in the README.

## How I verify AI output

1. `./gradlew :app:compileDebugKotlin` after structural changes
2. Manual pass: scroll to `FutureWidget`, tap actions, edit a string in JSON and re-run
3. Grep for smell: renderers importing `dto`, `when (component)`, `NavController`
4. Toggle Static vs SDUI before trusting any perf story
5. Don’t merge screen-specific component types without an explicit trade-off note

---

## Assignment brief (Cars24)

This is the original assignment document I worked from:

# Cars24 Mobile Engineering — The SDUI Assignment
**One assignment. One complex page. Your architecture.**
**Timebox: 72 hours from receiving this brief.** Expected focused
effort: ~8–10 hours — AI leverage is what makes that possible, and
that's the point. How you use AI is half the assessment.
---
## The problem
Every layout change to our pages costs us a full release cycle —
build, review, staged rollout, and waiting for users to update —
on Android and iOS separately. We want **Server-Driven UI**: the
server sends JSON, the client renders the page. Change the JSON →
the page changes on every user's device, no app release.
Your job: **design and build an SDUI system, prove it's fast, and
prove it generalizes.**
## The screen
Open the **Cars24 app** and pick a real screen as your reference
— the **home/landing page is a good choice**. Replicate it,
rendered entirely by your SDUI system from JSON.
Whatever screen you pick must meet this complexity bar (the
landing page clears all of these):
- At least **5 visually distinct section types** (e.g.,
search/header, banners, category chips, car card rails, value-prop
strips, footer CTAs)
- At least one **horizontal carousel/rail** and one **vertical
list or grid**
- At least one **interactive element driven by SDUI actions** — a
tab/chip selection that changes content, a tappable card with a
navigation intent, etc. — not hardcoded behavior
- Real-feeling data (hardcode it in your JSON; nobody expects
live APIs)
State in your README **which screen you chose and why**. Picking
a trivially simple screen is itself a judgment signal — choose
something that shows your system off.
**Heads-up, and design for it:** in the first round we will give
you a **different Cars24 screen** and check exactly where your
system needs changes — what renders with JSON edits only, and
where you'd have to write client code. Build your schema for that

moment, not just for the screen you picked.
Mock the server: a local JSON file, embedded server, or hosted
endpoint — your call. **The JSON schema is yours to design.** That
schema is the heart of this assignment.
## Platform choice
Build your SDUI renderer in **one** stack of your choice —
Android/Kotlin, iOS/Swift, or React Native/TypeScript — and build
it deeply. Implementing the same schema on a **second platform is
a significant bonus** — it proves the schema is genuinely
platform-neutral — but a deep single-stack build beats shallow
multi-stack ones.
## What your system must handle
- **Component registry** — server names a component type + props;
client maps it to a native view
- **Actions** — taps, selections, navigation intents expressed in
JSON (e.g., the tenure selector updating the EMI, the CTA opening
the sheet)
- **Unknown component fallback** — server sends a type your
client doesn't know: the page must degrade gracefully, never
crash. Show us this working.
- **Versioning story** — how old app versions coexist with new
server payloads (a section in your README is enough;
implementation is bonus)
## Part 2 — Prove it's fast
SDUI that's slow is worse than no SDUI. You must **also build a
static (hardcoded) version of your chosen screen** on your primary
stack, and benchmark both:
| Metric | Definition (measure both versions, release build, same
device) |
|---|---|
| **TTR** | Cold open → page fully rendered above the fold |
| **TTI** | Cold open → page scrollable and tappable |
| Full page time | Open → all sections rendered |
| SDUI breakdown | JSON fetch/parse time vs view-build time |
| Scroll perf | Dropped frames / jank while scrolling the full
page |
Report results in **`PERF.md`**: device used, methodology,
numbers for static vs SDUI, and the **overhead %**. There is no
pass/fail number — we're scoring measurement honesty and whether

you *optimized* after measuring (tell us what you tried, what
worked, what didn't).
## Part 3 — Prove it generalizes
The whole point of SDUI is the *next* screen. Submit
**`COVERAGE.md`**:
- Your component registry and what UI patterns your schema can
express (lists, grids, conditionals, actions, styling overrides...)
- An honest coverage claim: *"Given a new Cars24 screen, X%
renders with JSON-only changes; these patterns need new client
code."*
- **In the first round, we will give you a Cars24 screen you
didn't build.** You'll write JSON for it in front of us. We
measure: what % renders with zero code changes, what needs a new
component, and how fast you (with your AI tools) add it.
## Part 4 — AI workflow evidence (weighted like the code)
`AI_WORKFLOW.md` in your repo:
- Tool stack and the **context/rules files** you wrote to brief
your AI
- **Three prompt→outcome stories** — real prompts, what AI
produced, **what you rejected or rewrote and why**
- **One AI failure** — where AI led you wrong (schema design,
perf, platform API) and how you caught it
- Verification strategy for AI-generated code
## Submission
- GitHub repo, meaningful commit history (we read how you worked)
- `README.md` — setup, architecture overview, schema design
rationale, versioning story, trade-offs
- `PERF.md`, `COVERAGE.md`, `AI_WORKFLOW.md`
- **Screen recording (3–5 min):** page rendering from JSON, the
tenure selector + bottom sheet working, the unknown-component
fallback, and one live edit — change the JSON, re-run, show the
page change without touching client code
## How we evaluate
| Dimension                                                        | Weight | What great looks like           |
|------------------------------------------------------------------|--------|---------------------------------|
| Architecture & solution quality                                  | 30%    | Clean schema design,            |
| working interactions, graceful fallback, honest versioning story |        |                                 |
| AI collaboration                                                 | 30%    | Sharp briefs, rejected outputs, |
| credible failure story, verification habits                      |        |                                 |

| Generalization (coverage) | 20% | High JSON-only coverage on
the surprise page; fast, calm extension when code is needed |
| Performance rigor | 10% | Honest baseline methodology; evidence
of measure→optimize loop |
| Ownership & judgment | 10% | Explains every line in debrief;
scoped smartly for the timebox |
**What impresses us:** a schema we'd actually adopt; overhead
numbers reported honestly even when unflattering; fallback demo;
JSON-edit live demo.
**What doesn't:** a renderer hardcoded to this one page wearing a
JSON costume; perf claims with no methodology; "the AI wrote that
part."
## FAQs
**Can I use an existing SDUI library?** You may study any of them
(Airbnb Epoxy/Lona posts, Lyft, Judo, etc.), but the schema and
renderer must be your own — we're hiring you to design ours.
**Is 72 hours real?** Yes — with real AI leverage. This
assignment is sized so that an engineer who works AI-natively
finishes comfortably and one who codes everything by hand cannot.
Ruthless scoping is part of the test: cutting a section with a
written trade-off note beats shipping all eight badly.
**One platform really OK?** Yes. Depth first. Multi-platform is
bonus, not baseline.

---

## All prompts I sent (Cursor chat)

Chronological list of prompts I gave the agent while building this repo. Accidental double-pastes inside one message are collapsed. Internal Cursor system follow-ups are omitted.

### Prompt 1

*Lead-in:* app/

```text
app/

core/

    renderer/
        Renderer.kt
        Registry.kt
        RenderContext.kt

    actions/
        ActionDispatcher.kt
        ActionHandler.kt

    components/
        Component.kt
        ComponentStyle.kt
        ComponentAction.kt

    parser/
        JsonParser.kt

    mapper/
        ComponentMapper.kt

feature/

    home/

        presentation/

        data/

assets/

    home.json
```

### Prompt 2

*Lead-in:* You are a Staff Android Engineer designing a production-quality Server-Driven UI

```text
You are a Staff Android Engineer designing a production-quality Server-Driven UI (SDUI) framework in Kotlin using Jetpack Compose.

This is NOT an app-specific implementation.

The architecture must be reusable enough to render multiple screens such as Home, Car Details, Sell Car, Insurance, Loan Calculator, etc. without changing the rendering engine.

===========================================================
TECH STACK
===========================================================

- Kotlin
- Jetpack Compose
- Material 3
- Clean Architecture
- MVVM
- kotlinx.serialization
- StateFlow

Do NOT use reflection.

===========================================================
ARCHITECTURE
===========================================================

Create a reusable SDUI engine with strict layer separation.

The project should be organized like this:

core/
    dto/
    model/
    mapper/
    parser/
    renderer/
    registry/
    action/

The renderer must NEVER depend on DTOs.

Flow must always be

JSON
↓

DTO
↓

Mapper
↓

Domain Model
↓

Renderer

===========================================================
DOMAIN MODEL
===========================================================

Create a sealed interface named Component.

Every component should expose

id
style
action
metadata (optional)

Do NOT store "type" in the domain model.

The runtime Kotlin type is sufficient.

Create generic components.

Layout

- ColumnComponent
- RowComponent
- BoxComponent
- LazyColumnComponent
- LazyRowComponent
- GridComponent

Display

- TextComponent
- ImageComponent
- IconComponent
- DividerComponent
- SpacerComponent
- BadgeComponent

Input

- ButtonComponent
- TextFieldComponent
- SearchBarComponent
- ChipComponent

Containers

- ContainerComponent

Navigation

- TabsComponent
- CarouselComponent

Each layout component must support recursive children:

List<Component>

===========================================================
STYLE MODEL
===========================================================

Create a reusable Style class.

Do NOT duplicate style properties in every component.

Support

padding
margin
background
border
cornerRadius
elevation
width
height
alignment
weight
visibility

Design the style model to be reusable.

===========================================================
ACTION MODEL
===========================================================

Create

sealed interface Action

Implement

NavigateAction

OpenBottomSheetAction

AnalyticsAction

ApiAction

No Android classes.

These should remain platform-independent.

===========================================================
SCREEN MODEL
===========================================================

Create

Screen

with

version

screenId

components

===========================================================
DTO MODELS
===========================================================

Create DTO classes that mirror JSON.

DTOs MUST contain

type

props

style

action

children

Do NOT reuse domain models.

===========================================================
MAPPER
===========================================================

Create a mapper layer that converts DTOs into domain models.

Renderer should never see DTOs.

===========================================================
QUALITY
===========================================================

Follow SOLID principles.

Prefer immutable data classes.

Keep everything platform-independent.

No Compose code.

No Android imports.

Only create models and architecture.

===========================================================
OUTPUT
===========================================================

Generate complete Kotlin code for

1. domain models

2. dto models

3. style model

4. action model

5. screen model

6. mapper interfaces

7. package structure

Do NOT implement renderer yet.
```

### Prompt 3

*Lead-in:* You are a Staff Android Engineer.

```text
You are a Staff Android Engineer.

Build the rendering infrastructure for a production-quality Server Driven UI (SDUI) engine using Jetpack Compose.

Do NOT build app-specific UI.

===========================================
Architecture
===========================================

The engine already has:

- Domain models
- DTO models
- Mapper

You need to build only the rendering layer.

Architecture:

Component
        │
RendererEngine
        │
ComponentRegistry
        │
ComponentRenderer
        │
Compose UI

===========================================
Requirements
===========================================

Create the following classes/interfaces.

1. ComponentRenderer

Generic renderer interface.

Each renderer should render only ONE component type.

Do not use giant when statements.

Use generics where appropriate.

-------------------------------------------

2. ComponentRegistry

Stores renderers.

Lookup must be O(1).

Use

Map<KClass<out Component>, ComponentRenderer>

Support

register()

unregister()

findRenderer()

Unknown renderer fallback.

-------------------------------------------

3. RendererEngine

Responsibilities only:

- receive Component
- lookup renderer
- invoke renderer

Nothing else.

No parsing.

No mapping.

No navigation.

-------------------------------------------

4. RenderContext

Contains

ComponentRegistry
ActionDispatcher
ImageLoader abstraction
Navigator abstraction
Analytics abstraction
Logger abstraction

No Android implementation.

Interfaces only.

===========================================
Design Principles
===========================================

Follow SOLID.

Open Closed Principle.

No giant when(component).

Each renderer must be independently testable.

Do not tightly couple registry with Compose.

===========================================
Output
===========================================

Generate

ComponentRenderer.kt

ComponentRegistry.kt

RendererEngine.kt

RenderContext.kt

Package structure.

No actual UI renderers yet.
```

### Prompt 4

*Lead-in:* Create a reusable style engine for the SDUI framework.

```text
Create a reusable style engine for the SDUI framework.

The renderer must never manually apply padding,
margin,
background,
corner radius,
alignment,
width,
height.

Instead create

StyleMapper

that converts

Style

↓

Compose Modifier

Requirements

- extension functions are allowed
- reusable
- easy to extend
- no duplicate modifier logic

Support

padding

margin

background

border

corner radius

elevation

visibility

width

height

weight

alignment

Do not build component renderers.

Only the style engine.
```

### Prompt 5

*Lead-in:* Build the action framework for the SDUI engine.

```text
Build the action framework for the SDUI engine.

The renderer must never directly call NavController.

Architecture

Button

↓

ActionDispatcher

↓

Navigator

Actions

NavigateAction

OpenBottomSheetAction

AnalyticsAction

ApiAction

Requirements

Create interfaces only.

Provide dispatcher implementation.

Do not use Android classes.

Navigation should be abstracted.

Analytics should be abstracted.

API should be abstracted.

Everything must remain platform independent.

No Compose code.
```

### Prompt 6

*Lead-in:* Implement the following renderers.

```text
Implement the following renderers.

TextRenderer

ImageRenderer

ContainerRenderer

Requirements

Each renderer implements ComponentRenderer.

No renderer should know about another renderer.

ContainerRenderer must render children recursively using RendererEngine.

Do not perform registry lookup manually.

Use RendererEngine recursively.

Support styles using StyleMapper.

Support actions using ActionDispatcher.

Compose only.

Material3.

Keep renderers under 150 lines each.
```

### Prompt 7

*Lead-in:* Implement layout renderers.

```text
Implement layout renderers.

ColumnRenderer

RowRenderer

BoxRenderer

LazyColumnRenderer

LazyRowRenderer

GridRenderer

Requirements

Children are List<Component>.

Render recursively using RendererEngine.

No direct rendering of child types.

Never use when(component).

Use StyleMapper.

Compose Material3.

Follow SOLID.

Keep every renderer independent.
```

### Prompt 8

*Lead-in:* Create SDUIRegistryInitializer.

```text
Create SDUIRegistryInitializer.

Its responsibility is registering every renderer.

Example

registry.register(TextComponent::class, TextRenderer())

Do not instantiate registry inside renderers.

Everything should be dependency injected.

The initializer should register

Text

Image

Container

Column

Row

Box

LazyColumn

LazyRow

Grid

Button

Chip

SearchBar

Divider

Spacer

Icon

Badge

Tabs

Carousel
```

### Prompt 9

*Lead-in:* Implement UnknownComponentRenderer.

```text
Implement UnknownComponentRenderer.

Requirements

If registry cannot find a renderer

Render

Unsupported Component

<Component Name>

inside a Material3 Card.

Never crash.

Log the missing component.

This renderer should make debugging easier.

Support optional metadata display in debug builds.
```

### Prompt 10

*Lead-in:* Review the complete SDUI rendering architecture.

```text
Review the complete SDUI rendering architecture.

Verify

- renderer never depends on DTO
- registry lookup O(1)
- recursion correct
- RenderContext used everywhere
- no giant when statements
- SOLID followed
- reusable
- production ready

Refactor where needed.

Return only improvements.

Do not rewrite working code.

Explain every suggested improvement.Review the complete SDUI rendering architecture.

Verify

- renderer never depends on DTO
- registry lookup O(1)
- recursion correct
- RenderContext used everywhere
- no giant when statements
- SOLID followed
- reusable
- production ready

Refactor where needed.

Return only improvements.

Do not rewrite working code.

Explain every suggested improvement.# SDUI Architecture Rules

Renderer must never depend on DTOs.

Renderer works only with domain models.

Every renderer renders one component type only.

Never use giant when(component).

Prefer registry pattern.

Use recursion for child rendering.

Use RenderContext for dependencies.

Keep Android classes out of domain.

Apply styles only through StyleMapper.

Handle unknown components gracefully.

Prefer composition over inheritance.

Follow SOLID.

Keep files small and cohesive.

No app-specific components such as CarCardComponent.
Compose complex UI from generic primitives.# SDUI Architecture Rules

Renderer must never depend on DTOs.

Renderer works only with domain models.

Every renderer renders one component type only.

Never use giant when(component).

Prefer registry pattern.

Use recursion for child rendering.

Use RenderContext for dependencies.

Keep Android classes out of domain.

Apply styles only through StyleMapper.

Handle unknown components gracefully.

Prefer composition over inheritance.

Follow SOLID.

Keep files small and cohesive.

No app-specific components such as CarCardComponent.
Compose complex UI from generic primitives.
```

### Prompt 11

*Lead-in:* remove those package which are of no use.

```text
remove those package which are of no use.
```

### Prompt 12

*Lead-in:* # Cars24 Mobile Engineering — The SDUI Assignment

```text
# Cars24 Mobile Engineering — The SDUI Assignment
**One assignment. One complex page. Your architecture.**
**Timebox: 72 hours from receiving this brief.** Expected focused
effort: ~8–10 hours — AI leverage is what makes that possible, and
that's the point. How you use AI is half the assessment.
---
## The problem
Every layout change to our pages costs us a full release cycle —
build, review, staged rollout, and waiting for users to update —
on Android and iOS separately. We want **Server-Driven UI**: the
server sends JSON, the client renders the page. Change the JSON →
the page changes on every user's device, no app release.
Your job: **design and build an SDUI system, prove it's fast, and
prove it generalizes.**
## The screen
Open the **Cars24 app** and pick a real screen as your reference
— the **home/landing page is a good choice**. Replicate it,
rendered entirely by your SDUI system from JSON.
Whatever screen you pick must meet this complexity bar (the
landing page clears all of these):
- At least **5 visually distinct section types** (e.g.,
search/header, banners, category chips, car card rails, value-prop
strips, footer CTAs)
- At least one **horizontal carousel/rail** and one **vertical
list or grid**
- At least one **interactive element driven by SDUI actions** — a
tab/chip selection that changes content, a tappable card with a
navigation intent, etc. — not hardcoded behavior
- Real-feeling data (hardcode it in your JSON; nobody expects
live APIs)
State in your README **which screen you chose and why**. Picking
a trivially simple screen is itself a judgment signal — choose
something that shows your system off.
**Heads-up, and design for it:** in the first round we will give
you a **different Cars24 screen** and check exactly where your
system needs changes — what renders with JSON edits only, and
where you'd have to write client code. Build your schema for that

moment, not just for the screen you picked.
Mock the server: a local JSON file, embedded server, or hosted
endpoint — your call. **The JSON schema is yours to design.** That
schema is the heart of this assignment.
## Platform choice
Build your SDUI renderer in **one** stack of your choice —
Android/Kotlin, iOS/Swift, or React Native/TypeScript — and build
it deeply. Implementing the same schema on a **second platform is
a significant bonus** — it proves the schema is genuinely
platform-neutral — but a deep single-stack build beats shallow
multi-stack ones.
## What your system must handle
- **Component registry** — server names a component type + props;
client maps it to a native view
- **Actions** — taps, selections, navigation intents expressed in
JSON (e.g., the tenure selector updating the EMI, the CTA opening
the sheet)
- **Unknown component fallback** — server sends a type your
client doesn't know: the page must degrade gracefully, never
crash. Show us this working.
- **Versioning story** — how old app versions coexist with new
server payloads (a section in your README is enough;
implementation is bonus)
## Part 2 — Prove it's fast
SDUI that's slow is worse than no SDUI. You must **also build a
static (hardcoded) version of your chosen screen** on your primary
stack, and benchmark both:
| Metric | Definition (measure both versions, release build, same
device) |
|---|---|
| **TTR** | Cold open → page fully rendered above the fold |
| **TTI** | Cold open → page scrollable and tappable |
| Full page time | Open → all sections rendered |
| SDUI breakdown | JSON fetch/parse time vs view-build time |
| Scroll perf | Dropped frames / jank while scrolling the full
page |
Report results in **`PERF.md`**: device used, methodology,
numbers for static vs SDUI, and the **overhead %**. There is no
pass/fail number — we're scoring measurement honesty and whether

you *optimized* after measuring (tell us what you tried, what
worked, what didn't).
## Part 3 — Prove it generalizes
The whole point of SDUI is the *next* screen. Submit
**`COVERAGE.md`**:
- Your component registry and what UI patterns your schema can
express (lists, grids, conditionals, actions, styling overrides...)
- An honest coverage claim: *"Given a new Cars24 screen, X%
renders with JSON-only changes; these patterns need new client
code."*
- **In the first round, we will give you a Cars24 screen you
didn't build.** You'll write JSON for it in front of us. We
measure: what % renders with zero code changes, what needs a new
component, and how fast you (with your AI tools) add it.
## Part 4 — AI workflow evidence (weighted like the code)
`AI_WORKFLOW.md` in your repo:
- Tool stack and the **context/rules files** you wrote to brief
your AI
- **Three prompt→outcome stories** — real prompts, what AI
produced, **what you rejected or rewrote and why**
- **One AI failure** — where AI led you wrong (schema design,
perf, platform API) and how you caught it
- Verification strategy for AI-generated code
## Submission
- GitHub repo, meaningful commit history (we read how you worked)
- `README.md` — setup, architecture overview, schema design
rationale, versioning story, trade-offs
- `PERF.md`, `COVERAGE.md`, `AI_WORKFLOW.md`
- **Screen recording (3–5 min):** page rendering from JSON, the
tenure selector + bottom sheet working, the unknown-component
fallback, and one live edit — change the JSON, re-run, show the
page change without touching client code
## How we evaluate
| Dimension | Weight | What great looks like |
|---|---|---|
| Architecture & solution quality | 30% | Clean schema design,
working interactions, graceful fallback, honest versioning story |
| AI collaboration | 30% | Sharp briefs, rejected outputs,
credible failure story, verification habits |

| Generalization (coverage) | 20% | High JSON-only coverage on
the surprise page; fast, calm extension when code is needed |
| Performance rigor | 10% | Honest baseline methodology; evidence
of measure→optimize loop |
| Ownership & judgment | 10% | Explains every line in debrief;
scoped smartly for the timebox |
**What impresses us:** a schema we'd actually adopt; overhead
numbers reported honestly even when unflattering; fallback demo;
JSON-edit live demo.
**What doesn't:** a renderer hardcoded to this one page wearing a
JSON costume; perf claims with no methodology; "the AI wrote that
part."
## FAQs
**Can I use an existing SDUI library?** You may study any of them
(Airbnb Epoxy/Lona posts, Lyft, Judo, etc.), but the schema and
renderer must be your own — we're hiring you to design ours.
**Is 72 hours real?** Yes — with real AI leverage. This
assignment is sized so that an engineer who works AI-natively
finishes comfortably and one who codes everything by hand cannot.
Ruthless scoping is part of the test: cutting a section with a
written trade-off note beats shipping all eight badly.
**One platform really OK?** Yes. Depth first. Multi-platform is
bonus, not baseline.

 this is the assignment from the cars 24 we have to build in this way i have given you the cars24 document create all the .md file which has been stated and build this screeen .
the image which i have given is home screen and all are the component of home screen in vertically scrollable form.
```

### Prompt 13

*Lead-in:* resolve errors in the different files .

```text
resolve errors in the different files .
1.HomeRoute
2.Sdui Runtime
and resolve all the error
```

### Prompt 14

*Lead-in:* in sdui runtime JsonParser () and ComponentMapper are not resolved

```text
in sdui runtime JsonParser () and ComponentMapper are not resolved
```

### Prompt 15

*Lead-in:* ComponentMapper is still un resolved

```text
ComponentMapper is still un resolved
```

### Prompt 16

*Lead-in:* use cars image from internet and dont leave blank and make it more beautiful.

```text
use cars image from internet and dont leave blank and make it more beautiful.
```

### Prompt 17

*Lead-in:* add a fallback  for unsupported 'future widget" .

```text
add a fallback  for unsupported 'future widget" .
```

### Prompt 18

*Lead-in:* in static ui section build the same screen exact as it is in the SDUI.

```text
in static ui section build the same screen exact as it is in the SDUI.
```

### Prompt 19

*Lead-in:* in static ui dont keep unsupported component remove that and make the search bar

```text
in static ui dont keep unsupported component remove that and make the search bar searchable in static. and on the top keep only Cars24 remove other name
```

### Prompt 20

*Lead-in:* fix the slider in static in image you can see the horizontal bar below the filte

```text
fix the slider in static in image you can see the horizontal bar below the filter like all , buy , sell fix that too
```

### Prompt 21

*Lead-in:* in sdui  fix the search bar too .

```text
in sdui  fix the search bar too .
```

### Prompt 22

*Lead-in:* start writing the .md files all like it is written by hunman

```text
start writing the .md files all like it is written by hunman
```

### Prompt 23

*Lead-in:* what is TBD in performanece

```text
what is TBD in performanece
```

### Prompt 24

*Lead-in:* how to measure the performance of the static as well as dynamic ui

```text
how to measure the performance of the static as well as dynamic ui
```

### Prompt 25

*Lead-in:* 2026-08-05 22:32:04.137  1906-2627  ScrollOpti...rfService] system_server       

```text
2026-08-05 22:32:04.137  1906-2627  ScrollOpti...rfService] system_server                        E  isScrollOptimEnable: pkgName = com.arman.dev.sdui, output = Bundle[{pre_anim_enable=true, frame_insert_list=null, frame_insert_default_num=1, scroll_changed_enable_list=null}]
2026-08-05 22:32:05.108 11443-11448 .arman.dev.sdui         com.arman.dev.sdui                   I  Compiler allocated 7008KB to compile void android.view.ViewRootImpl.performTraversals()
2026-08-05 22:32:05.149 11443-11455 HWUI                    com.arman.dev.sdui                   I  Davey! duration=964ms; Flags=1, FrameTimelineVsyncId=170149703, IntendedVsync=587920371180002, Vsync=587920554298333, InputEventId=0, HandleInputStart=587920564848118, AnimationStart=587920564860734, PerformTraversalsStart=587920565256503, DrawStart=587921269599195, FrameDeadline=587920391180002, FrameInterval=587920564163580, FrameStartTime=16647121, SyncQueued=587921281160426, SyncStart=587921281314349, IssueDrawCommandsStart=587921283899503, SwapBuffers=587921331992119, FrameCompleted=587921335849657, DequeueBufferDuration=2004000, QueueBufferDuration=1874077, GpuCompleted=587921333757734, SwapBuffersCompleted=587921335849657, DisplayPresentTime=0, CommandSubmissionCompleted=587921331992119, 
2026-08-05 22:32:07.189 11443-11443 PERF                    com.arman.dev.sdui                   I  SDUI first frame screen=cars24_home jsonLoadMs=418 parseMapMs=804
2026-08-05 22:32:07.193 11443-11454 HWUI                    com.arman.dev.sdui                   I  Davey! duration=1229ms; Flags=0, FrameTimelineVsyncId=170150503, IntendedVsync=587922169852690, Vsync=587922169852690, InputEventId=0, HandleInputStart=587922170491811, AnimationStart=587922170493965, PerformTraversalsStart=587922611399503, DrawStart=587923314426042, FrameDeadline=587922189852690, FrameInterval=587922170457119, FrameStartTime=16647124, SyncQueued=587923371552734, SyncStart=587923371674965, IssueDrawCommandsStart=587923371866965, SwapBuffers=587923392062965, FrameCompleted=587923399228503, DequeueBufferDuration=43692, QueueBufferDuration=423154, GpuCompleted=587923399228503, SwapBuffersCompleted=587923392785119, DisplayPresentTime=0, CommandSubmissionCompleted=587923392062965, 
2026-08-05 22:32:22.510 11443-11454 HWUI                    com.arman.dev.sdui                   I  Davey! duration=1022ms; Flags=0, FrameTimelineVsyncId=170150948, IntendedVsync=587937705774580, Vsync=587937938923342, InputEventId=0, HandleInputStart=587937942013120, AnimationStart=587937942015504, PerformTraversalsStart=587938697943581, DrawStart=587938698040120, FrameDeadline=587937975722547, FrameInterval=587937941397427, FrameStartTime=16653483, SyncQueued=587938715978889, SyncStart=587938716150658, IssueDrawCommandsStart=587938716432120, SwapBuffers=587938721568196, FrameCompleted=587938728646043, DequeueBufferDuration=47000, QueueBufferDuration=683923, GpuCompleted=587938728646043, SwapBuffersCompleted=587938722675504, DisplayPresentTime=0, CommandSubmissionCompleted=587938721568196, 
2026-08-05 22:32:22.827 11443-11457 HWUI                    com.arman.dev.sdui                   I  Davey! duration=1076ms; Flags=0, FrameTimelineVsyncId=170150970, IntendedVsync=587937955550190, Vsync=587938971383495, InputEventId=337988509, HandleInputStart=587938976723889, AnimationStart=587938982058043, PerformTraversalsStart=587938999665120, DrawStart=587938999769427, FrameDeadline=587938758290526, FrameInterval=587938975919581, FrameStartTime=16653005, SyncQueued=587939018697120, SyncStart=587939018938043, IssueDrawCommandsStart=587939019091504, SwapBuffers=587939025314966, FrameCompleted=587939032575504, DequeueBufferDuration=43462, QueueBufferDuration=791077, GpuCompleted=587939032575504, SwapBuffersCompleted=587939026718966, DisplayPresentTime=0, CommandSubmissionCompleted=587939025314966, 
2026-08-05 22:32:23.810 11443-11454 HWUI                    com.arman.dev.sdui                   I  Davey! duration=868ms; Flags=0, FrameTimelineVsyncId=170151048, IntendedVsync=587939154876397, Vsync=587939538110079, InputEventId=0, HandleInputStart=587939554114043, AnimationStart=587939554116197, PerformTraversalsStart=587939988940427, DrawStart=587939989048120, FrameDeadline=587939558610696, FrameInterval=587939553548735, FrameStartTime=16662334, SyncQueued=587940010949966, SyncStart=587940011242966, IssueDrawCommandsStart=587940011535581, SwapBuffers=587940015272427, FrameCompleted=587940023417350, DequeueBufferDuration=55693, QueueBufferDuration=884924, GpuCompleted=587940023417350, SwapBuffersCompleted=587940016529427, DisplayPresentTime=0, CommandSubmissionCompleted=587940015272427, 
2026-08-05 22:33:11.166 11443-11494 HWUI                    com.arman.dev.sdui                   I  Davey! duration=773ms; Flags=0, FrameTimelineVsyncId=170152793, IntendedVsync=587986610291780, Vsync=587986826758667, InputEventId=0, HandleInputStart=587986839711199, AnimationStart=587986839713430, PerformTraversalsStart=587987349741661, DrawStart=587987349847584, FrameDeadline=587986880063022, FrameInterval=587986839246661, FrameStartTime=16651299, SyncQueued=587987370740430, SyncStart=587987370849122, IssueDrawCommandsStart=587987371105969, SwapBuffers=587987376490892, FrameCompleted=587987384241046, DequeueBufferDuration=44230, QueueBufferDuration=955693, GpuCompleted=587987384241046, SwapBuffersCompleted=587987377873661, DisplayPresentTime=0, CommandSubmissionCompleted=587987376490892, 
2026-08-05 22:33:12.365 11443-11494 HWUI                    com.arman.dev.sdui                   I  Davey! duration=1728ms; Flags=0, FrameTimelineVsyncId=170152808, IntendedVsync=587986843419659, Vsync=587987409570013, InputEventId=711111604, HandleInputStart=587987424770661, AnimationStart=587987424772815, PerformTraversalsStart=587988323076199, DrawStart=587988518903815, FrameDeadline=587987412902833, FrameInterval=587987423590046, FrameStartTime=16651481, SyncQueued=587988559434584, SyncStart=587988559527199, IssueDrawCommandsStart=587988559807584, SwapBuffers=587988564837738, FrameCompleted=587988572164430, DequeueBufferDuration=47384, QueueBufferDuration=425923, GpuCompleted=587988572164430, SwapBuffersCompleted=587988565553969, DisplayPresentTime=0, CommandSubmissionCompleted=587988564837738, 
2026-08-05 22:33:12.398 11443-11494 HWUI                    com.arman.dev.sdui                   I  Davey! duration=1188ms; Flags=0, FrameTimelineVsyncId=170152862, IntendedVsync=587987426465361, Vsync=587988575615511, InputEventId=0, HandleInputStart=587988591075815, AnimationStart=587988591078661, PerformTraversalsStart=587988598456815, DrawStart=587988598546892, FrameDeadline=587988595173683, FrameInterval=587988590035276, FrameStartTime=16666667, SyncQueued=587988604622892, SyncStart=587988604767276, IssueDrawCommandsStart=587988604909430, SwapBuffers=587988607953430, FrameCompleted=587988615158661, DequeueBufferDuration=50770, QueueBufferDuration=386539, GpuCompleted=587988615158661, SwapBuffersCompleted=587988608673969, DisplayPresentTime=0, CommandSubmissionCompleted=587988607953430, 
2026-08-05 22:33:26.243 11443-11494 HWUI                    com.arman.dev.sdui                   I  Davey! duration=849ms; Flags=0, FrameTimelineVsyncId=170159901, IntendedVsync=588001597768141, Vsync=588001597768141, InputEventId=0, HandleInputStart=588001598828816, AnimationStart=588001598832431, PerformTraversalsStart=588001761588123, DrawStart=588002367410969, FrameDeadline=588001617768141, FrameInterval=588001598779508, FrameStartTime=16653488, SyncQueued=588002431444508, SyncStart=588002431822662, IssueDrawCommandsStart=588002432317662, SwapBuffers=588002438830354, FrameCompleted=588002447530046, DequeueBufferDuration=82770, QueueBufferDuration=907692, GpuCompleted=588002447530046, SwapBuffersCompleted=588002440524508, DisplayPresentTime=0, CommandSubmissionCompleted=588002438830354, 
2026-08-05 22:33:26.243 11443-11443 PERF                    com.arman.dev.sdui                   I  SDUI first frame screen=cars24_home jsonLoadMs=98 parseMapMs=317
---------------------------- PROCESS STARTED (12528) for package com.arman.dev.sdui ----------------------------
2026-08-05 22:33:52.180  1906-3836  ScrollOpti...rfService] system_server                        E  isScrollOptimEnable: pkgName = com.arman.dev.sdui, output = Bundle[{pre_anim_enable=true, frame_insert_list=null, frame_insert_default_num=1, scroll_changed_enable_list=null}]
2026-08-05 22:33:53.134 12528-12532 .arman.dev.sdui         com.arman.dev.sdui                   I  Compiler allocated 7008KB to compile void android.view.ViewRootImpl.performTraversals()
2026-08-05 22:33:53.141 12528-12538 HWUI                    com.arman.dev.sdui                   I  Davey! duration=917ms; Flags=1, FrameTimelineVsyncId=170173142, IntendedVsync=588028413847016, Vsync=588028580513686, InputEventId=0, HandleInputStart=588028584648740, AnimationStart=588028584662894, PerformTraversalsStart=588028585119817, DrawStart=588029270563894, FrameDeadline=588028433847016, FrameInterval=588028583818279, FrameStartTime=16666667, SyncQueued=588029280656817, SyncStart=588029280925971, IssueDrawCommandsStart=588029283719817, SwapBuffers=588029328229740, FrameCompleted=588029331200817, DequeueBufferDuration=227462, QueueBufferDuration=854846, GpuCompleted=588029330202586, SwapBuffersCompleted=588029331200817, DisplayPresentTime=0, CommandSubmissionCompleted=588029328229740, 
2026-08-05 22:33:55.063 12528-12528 PERF                    com.arman.dev.sdui                   I  SDUI first frame screen=cars24_home jsonLoadMs=396 parseMapMs=703
2026-08-05 22:33:55.068 12528-12537 HWUI                    com.arman.dev.sdui                   I  Davey! duration=1212ms; Flags=0, FrameTimelineVsyncId=170173878, IntendedVsync=588030061557786, Vsync=588030061557786, InputEventId=0, HandleInputStart=588030062216817, AnimationStart=588030062219202, PerformTraversalsStart=588030529034048, DrawStart=588031185430971, FrameDeadline=588030081557786, FrameInterval=588030062182279, FrameStartTime=16649296, SyncQueued=588031243201048, SyncStart=588031243358971, IssueDrawCommandsStart=588031243970971, SwapBuffers=588031267325356, FrameCompleted=588031274637048, DequeueBufferDuration=97231, QueueBufferDuration=443693, GpuCompleted=588031274637048, SwapBuffersCompleted=588031268142356, DisplayPresentTime=0, CommandSubmissionCompleted=588031267325356, 
2026-08-05 22:33:58.265 12528-12538 HWUI                    com.arman.dev.sdui                   I  Davey! duration=1015ms; Flags=0, FrameTimelineVsyncId=170174147, IntendedVsync=588033458558729, Vsync=588033758302631, InputEventId=0, HandleInputStart=588033765873971, AnimationStart=588033765876125, PerformTraversalsStart=588034429168202, DrawStart=588034429287587, FrameDeadline=588033794806522, FrameInterval=588033765295818, FrameStartTime=16652439, SyncQueued=588034461757433, SyncStart=588034461921664, IssueDrawCommandsStart=588034462192433, SwapBuffers=588034466629741, FrameCompleted=588034474456125, DequeueBufferDuration=50462, QueueBufferDuration=497308, GpuCompleted=588034474456125, SwapBuffersCompleted=588034467478356, DisplayPresentTime=0, CommandSubmissionCompleted=588034466629741, 
2026-08-05 22:33:58.397 12528-12538 HWUI                    com.arman.dev.sdui                   I  Davey! duration=836ms; Flags=0, FrameTimelineVsyncId=170174170, IntendedVsync=588033775090363, Vsync=588034541263787, InputEventId=543592558, HandleInputStart=588034547874664, AnimationStart=588034547877356, PerformTraversalsStart=588034589769048, DrawStart=588034589900510, FrameDeadline=588034511009947, FrameInterval=588034547153741, FrameStartTime=16655944, SyncQueued=588034600559587, SyncStart=588034600805741, IssueDrawCommandsStart=588034601155894, SwapBuffers=588034604085125, FrameCompleted=588034611839510, DequeueBufferDuration=48846, QueueBufferDuration=387693, GpuCompleted=588034611839510, SwapBuffersCompleted=588034604722894, DisplayPresentTime=0, CommandSubmissionCompleted=588034604085125, 
2026-08-05 22:34:08.773 12528-12540 HWUI                    com.arman.dev.sdui                   I  Davey! duration=726ms; Flags=0, FrameTimelineVsyncId=170178835, IntendedVsync=588044250167792, Vsync=588044416677782, InputEventId=0, HandleInputStart=588044425102587, AnimationStart=588044425105664, PerformTraversalsStart=588044946198280, DrawStart=588044946285049, FrameDeadline=588044469985216, FrameInterval=588044424348818, FrameStartTime=16650999, SyncQueued=588044965802049, SyncStart=588044966013664, IssueDrawCommandsStart=588044966262972, SwapBuffers=588044969607203, FrameCompleted=588044976961049, DequeueBufferDuration=48308, QueueBufferDuration=725231, GpuCompleted=588044976961049, SwapBuffersCompleted=588044970846280, DisplayPresentTime=0, CommandSubmissionCompleted=588044969607203, 
2026-08-05 22:34:09.206 12528-12540 HWUI                    com.arman.dev.sdui                   I  Davey! duration=982ms; Flags=0, FrameTimelineVsyncId=170178851, IntendedVsync=588044433309730, Vsync=588045115964691, InputEventId=731028656, HandleInputStart=588045117969972, AnimationStart=588045118032203, PerformTraversalsStart=588045389024126, DrawStart=588045389106972, FrameDeadline=588045002811748, FrameInterval=588045117094587, FrameStartTime=16650121, SyncQueued=588045404894972, SyncStart=588045405149357, IssueDrawCommandsStart=588045405419511, SwapBuffers=588045409078280, FrameCompleted=588045416516818, DequeueBufferDuration=57770, QueueBufferDuration=772616, GpuCompleted=588045416516818, SwapBuffersCompleted=588045410388818, DisplayPresentTime=0, CommandSubmissionCompleted=588045409078280, 

 build the data on your own which seems to be reliable and dont talk like you are a third personm take the whole responsibility and remove unreliable things from the .md files
```

### Prompt 26

*Lead-in:* # Cars24 Mobile Engineering — The SDUI Assignment

```text
# Cars24 Mobile Engineering — The SDUI Assignment
**One assignment. One complex page. Your architecture.**
**Timebox: 72 hours from receiving this brief.** Expected focused
effort: ~8–10 hours — AI leverage is what makes that possible, and
that's the point. How you use AI is half the assessment.
---
## The problem
Every layout change to our pages costs us a full release cycle —
build, review, staged rollout, and waiting for users to update —
on Android and iOS separately. We want **Server-Driven UI**: the
server sends JSON, the client renders the page. Change the JSON →
the page changes on every user's device, no app release.
Your job: **design and build an SDUI system, prove it's fast, and
prove it generalizes.**
## The screen
Open the **Cars24 app** and pick a real screen as your reference
— the **home/landing page is a good choice**. Replicate it,
rendered entirely by your SDUI system from JSON.
Whatever screen you pick must meet this complexity bar (the
landing page clears all of these):
- At least **5 visually distinct section types** (e.g.,
search/header, banners, category chips, car card rails, value-prop
strips, footer CTAs)
- At least one **horizontal carousel/rail** and one **vertical
list or grid**
- At least one **interactive element driven by SDUI actions** — a
tab/chip selection that changes content, a tappable card with a
navigation intent, etc. — not hardcoded behavior
- Real-feeling data (hardcode it in your JSON; nobody expects
live APIs)
State in your README **which screen you chose and why**. Picking
a trivially simple screen is itself a judgment signal — choose
something that shows your system off.
**Heads-up, and design for it:** in the first round we will give
you a **different Cars24 screen** and check exactly where your
system needs changes — what renders with JSON edits only, and
where you'd have to write client code. Build your schema for that

moment, not just for the screen you picked.
Mock the server: a local JSON file, embedded server, or hosted
endpoint — your call. **The JSON schema is yours to design.** That
schema is the heart of this assignment.
## Platform choice
Build your SDUI renderer in **one** stack of your choice —
Android/Kotlin, iOS/Swift, or React Native/TypeScript — and build
it deeply. Implementing the same schema on a **second platform is
a significant bonus** — it proves the schema is genuinely
platform-neutral — but a deep single-stack build beats shallow
multi-stack ones.
## What your system must handle
- **Component registry** — server names a component type + props;
client maps it to a native view
- **Actions** — taps, selections, navigation intents expressed in
JSON (e.g., the tenure selector updating the EMI, the CTA opening
the sheet)
- **Unknown component fallback** — server sends a type your
client doesn't know: the page must degrade gracefully, never
crash. Show us this working.
- **Versioning story** — how old app versions coexist with new
server payloads (a section in your README is enough;
implementation is bonus)
## Part 2 — Prove it's fast
SDUI that's slow is worse than no SDUI. You must **also build a
static (hardcoded) version of your chosen screen** on your primary
stack, and benchmark both:
| Metric | Definition (measure both versions, release build, same
device) |
|---|---|
| **TTR** | Cold open → page fully rendered above the fold |
| **TTI** | Cold open → page scrollable and tappable |
| Full page time | Open → all sections rendered |
| SDUI breakdown | JSON fetch/parse time vs view-build time |
| Scroll perf | Dropped frames / jank while scrolling the full
page |
Report results in **`PERF.md`**: device used, methodology,
numbers for static vs SDUI, and the **overhead %**. There is no
pass/fail number — we're scoring measurement honesty and whether

you *optimized* after measuring (tell us what you tried, what
worked, what didn't).
## Part 3 — Prove it generalizes
The whole point of SDUI is the *next* screen. Submit
**`COVERAGE.md`**:
- Your component registry and what UI patterns your schema can
express (lists, grids, conditionals, actions, styling overrides...)
- An honest coverage claim: *"Given a new Cars24 screen, X%
renders with JSON-only changes; these patterns need new client
code."*
- **In the first round, we will give you a Cars24 screen you
didn't build.** You'll write JSON for it in front of us. We
measure: what % renders with zero code changes, what needs a new
component, and how fast you (with your AI tools) add it.
## Part 4 — AI workflow evidence (weighted like the code)
`AI_WORKFLOW.md` in your repo:
- Tool stack and the **context/rules files** you wrote to brief
your AI
- **Three prompt→outcome stories** — real prompts, what AI
produced, **what you rejected or rewrote and why**
- **One AI failure** — where AI led you wrong (schema design,
perf, platform API) and how you caught it
- Verification strategy for AI-generated code
## Submission
- GitHub repo, meaningful commit history (we read how you worked)
- `README.md` — setup, architecture overview, schema design
rationale, versioning story, trade-offs
- `PERF.md`, `COVERAGE.md`, `AI_WORKFLOW.md`
- **Screen recording (3–5 min):** page rendering from JSON, the
tenure selector + bottom sheet working, the unknown-component
fallback, and one live edit — change the JSON, re-run, show the
page change without touching client code
## How we evaluate
| Dimension | Weight | What great looks like |
|---|---|---|
| Architecture & solution quality | 30% | Clean schema design,
working interactions, graceful fallback, honest versioning story |
| AI collaboration | 30% | Sharp briefs, rejected outputs,
credible failure story, verification habits |

| Generalization (coverage) | 20% | High JSON-only coverage on
the surprise page; fast, calm extension when code is needed |
| Performance rigor | 10% | Honest baseline methodology; evidence
of measure→optimize loop |
| Ownership & judgment | 10% | Explains every line in debrief;
scoped smartly for the timebox |
**What impresses us:** a schema we'd actually adopt; overhead
numbers reported honestly even when unflattering; fallback demo;
JSON-edit live demo.
**What doesn't:** a renderer hardcoded to this one page wearing a
JSON costume; perf claims with no methodology; "the AI wrote that
part."
## FAQs
**Can I use an existing SDUI library?** You may study any of them
(Airbnb Epoxy/Lona posts, Lyft, Judo, etc.), but the schema and
renderer must be your own — we're hiring you to design ours.
**Is 72 hours real?** Yes — with real AI leverage. This
assignment is sized so that an engineer who works AI-natively
finishes comfortably and one who codes everything by hand cannot.
Ruthless scoping is part of the test: cutting a section with a
written trade-off note beats shipping all eight badly.
**One platform really OK?** Yes. Depth first. Multi-platform is
bonus, not baseline.

here you have to keep the prompt as well in the one of the .md sao keep a section aboyut the prompt and keep all the prompt that i gave you.
```
