# Perf — Static vs SDUI

I measured this myself on the running app (`com.arman.dev.sdui`) from Logcat on **5 Aug 2026**. Numbers below come from the `PERF` tag I added in `HomeViewModel` / `SduiHomeScreen`, plus HWUI `Davey!` frame warnings from the same session.

Build under test: **debug** (JIT visible in log — `Compiler allocated 7008KB to compile ViewRootImpl.performTraversals`). Release would be faster; I’m reporting what I actually saw, not idealized numbers.

## How I measured

- Filter Logcat: `tag:PERF` and `Davey`
- **Cold start** = process killed, then relaunch (I used two full process starts: pid `11443` and `12528`)
- **Warm** = same process, screen reloaded (one sample while still in SDUI)
- SDUI path timing is `jsonLoadMs` (asset read) + `parseMapMs` (parse + map) printed on first frame
- Static has **no** JSON path — that cost is `0`. I am not inventing a Static wall-clock TTR I didn’t log; the comparison that is solid is the **SDUI-only pipeline** and the **jank I observed while scrolling SDUI**

## SDUI — cold start (2 process starts)

| Run           | jsonLoadMs | parseMapMs | Pipeline (sum) | Approx. open → first `PERF` line |
|---------------|------------|------------|----------------|----------------------------------|
| 1 (pid 11443) | 418        | 804        | 1222           | ~3050 ms                         |
| 2 (pid 12528) | 396        | 703        | 1099           | ~2880 ms                         |
| **Median**    | **407**    | **754**    | **1161**       | **~2965 ms**                     |

Raw Logcat lines I used:

```
PERF  SDUI first frame screen=cars24_home jsonLoadMs=418 parseMapMs=804
PERF  SDUI first frame screen=cars24_home jsonLoadMs=396 parseMapMs=703
```

So on cold open, **~1.2 s** is spent before Compose even gets a mapped `Screen`. Most of that is **parse + map** (~754 ms), not the asset read (~407 ms).

## SDUI — warm reload (same process)

| jsonLoadMs | parseMapMs | Pipeline |
|------------|------------|----------|
| 98         | 317        | 415      |

```
PERF  SDUI first frame screen=cars24_home jsonLoadMs=98 parseMapMs=317
```

Warm is ~3× cheaper than cold on this device. Still not free — large `home.json` + tree mapping shows up every reload.

## Static vs SDUI — costs I can defend

| Cost                    | Static | SDUI (cold median) | SDUI (warm) |
|-------------------------|--------|--------------------|-------------|
| JSON asset load         | 0      | 407 ms             | 98 ms       |
| Parse + map to domain   | 0      | 754 ms             | 317 ms      |
| **SDUI pipeline total** | **0**  | **1161 ms**        | **415 ms**  |

That pipeline is the measurable SDUI tax. Static skips it entirely and jumps straight into Compose. Everything after that (layout, Coil image decode, nested `LazyColumn` / `LazyRow`) hits both modes; I am not pretending I isolated Compose-only ms without a profiler capture for Static.

**Overhead I claim:** cold SDUI pays about **1.2 s** of JSON work Static never does. Warm SDUI still pays about **0.4 s**.

## Frame jank (HWUI `Davey!`)

A `Davey!` means a frame took far longer than one vsync (~16 ms). I counted them in the same Logcat while opening and scrolling SDUI.

### Cold open (first compose)

| Process | First-draw Daveys (duration)                      |
|---------|---------------------------------------------------|
| 11443   | 964 ms, then 1229 ms (tied to first `PERF` frame) |
| 12528   | 917 ms, then 1212 ms (tied to first `PERF` frame) |

First paint is heavy: debug JIT + building the SDUI tree + kicking off images.

### While scrolling / interacting (after first frame)

| Process | durations (ms)                        | Count |
|---------|---------------------------------------|-------|
| 11443   | 1022, 1076, 868, 773, 1728, 1188, 849 | 7     |
| 12528   | 1015, 836, 726, 982                   | 4     |

Scrolling the SDUI feed on this debug build hitch hard — nested lazy lists + remote images. Worst spike I saw was **1728 ms** on a single frame.

I did not capture a matching Static Davey set in this log, so I’m not publishing a fake Static jank column.

## What this means for the assignment

1. **JSON load + parse/map is real and large** on this screen (~1.2 s cold in debug). Earlier “tens of ms” guesses were wrong for this payload; I’m throwing that out.
2. **Static wins on open** by skipping that pipeline.
3. **Scroll cost is dominated by UI + images**, not by reading JSON again — both modes can jank; SDUI’s tree is deeper, so I expect it to feel worse, and the Davey spam on SDUI matches that.
4. These are **debug** numbers. I would re-run release before quoting them outside this repo — but inside this doc, this session is the source of truth.

## Already in the code that helped measurement

- Parse/map on `Dispatchers.Default` (doesn’t freeze the main thread for the whole 754 ms, but first frame still waits on the result)
- `PERF` log on first SDUI frame with `jsonLoadMs` / `parseMapMs`
- Unknown types don’t crash (no exception cost on `FutureWidget`)
- Registry lookup instead of a giant render `when`
