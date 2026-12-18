# `TextBox` Recomposition Internals

This note shows an illustrative, decompiled-style view of what the Jetpack Compose compiler generates for `TextBox` in [`TextBox.kt`](TextBox.kt) to support **skipping**, **recomposition**, and **slot table groups**.

## Original Composable

```kotlin
@Composable
fun TextBox(
    header: String,
    text: String,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(
            text = header,
            style = MaterialTheme.typography.headlineLarge
        )
        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}
```

## Compiler-Transformed View (`TextBoxInternals`)

```kotlin
fun TextBoxInternals(
    header: String,
    text: String,
    modifier: Modifier = Modifier,
    $composer: Composer?,
    $changed: Int,
    $default: Int
) {
    var modifier = modifier

    // Group 1 (RestartGroup): wraps the entire TextBox composable
    // so it can be skipped or restarted independently on state invalidation.
    val $composer = $composer.startRestartGroup(100000001)

    // Compute $dirty bitmask: 3 bits per parameter (changed / unchanged / uncertain).
    var $dirty = $changed
    if ($changed and 0b0000_0110 == 0) {
        $dirty = $dirty or if ($composer.changed(header)) 0b0100 else 0b0010
    }
    if ($changed and 0b0011_0000 == 0) {
        $dirty = $dirty or if ($composer.changed(text)) 0b0010_0000 else 0b0001_0000
    }
    if ($default and 0b0100 != 0) {
        $dirty = $dirty or 0b0001_1000_0000
    } else if ($changed and 0b0001_1000_0000 == 0) {
        $dirty = $dirty or if ($composer.changed(modifier)) 0b0001_0000_0000 else 0b0000_1000_0000
    }

    // Skip check: only execute the body if at least one parameter changed
    // or if this scope was explicitly invalidated.
    if ($composer.shouldExecute(($dirty and 0b1001_0011) != 0b1001_0010, $dirty and 0b0001)) {
        if ($default and 0b0100 != 0) {
            modifier = Modifier
        }

        if (isTraceInProgress()) {
            traceEventStart(100000001, $dirty, -1, "ru.otus.composestate.ui.TextBox (TextBox.kt:12)")
        }

        // Group 2 (Inline / ReplaceableGroup inside Column):
        // Column is an inline @Composable; its Layout + MeasurePolicy + content slot
        // are emitted directly into TextBox's slot table group.
        Column(
            modifier = modifier,
            // Group 3 (ComposableLambda): Column's content lambda is memoized
            // so Compose can reuse the lambda instance across recompositions.
            content = rememberComposableLambda(
                key = 200000002,
                tracked = true,
                block = { $composer: Composer, $changed: Int ->
                    // ColumnScope.() -> Unit

                    // Group 4 (RestartGroup): first Text(header)
                    Text(
                        text = header,
                        style = MaterialTheme.typography.headlineLarge,
                        $composer = $composer,
                        $changed = $dirty and 0b1110
                    )

                    // Group 5 (RestartGroup): second Text(text)
                    Text(
                        text = text,
                        style = MaterialTheme.typography.bodyLarge,
                        $composer = $composer,
                        $changed = ($dirty shr 3) and 0b1110
                    )
                },
                $composer = $composer,
                $changed = 0b0011_0110
            ),
            $composer = $composer,
            $changed = ($dirty shr 6) and 0b1110
        )

        if (isTraceInProgress()) {
            traceEventEnd()
        }
    } else {
        // Inputs are unchanged: fast-forward the slot table to the end of Group 1.
        $composer.skipToGroupEnd()
    }

    // Closes Group 1 (RestartGroup) and registers the restart lambda
    // so Compose can re-invoke TextBox if any State read inside it changes.
    $composer.endRestartGroup()?.updateScope { $composer: Composer?, $force: Int ->
        TextBoxInternals(
            header = header,
            text = text,
            modifier = modifier,
            $composer = $composer,
            $changed = updateChangedFlags($changed or 0b0001),
            $default = $default
        )
    }
}
```

## How Recomposition Works Here

1. **Synthetic parameters (`$composer`, `$changed`, `$default`)**: Added by the Compose compiler plugin to pass the slot table cursor, parameter change bitmasks, and default-argument flags.
2. **Change tracking (`$dirty`)**: `header`, `text`, and `modifier` are checked with `$composer.changed(...)`. Unchanged parameters allow Compose to skip child composables too (notice `($dirty and 0b1110)` for `header` and `(($dirty shr 3) and 0b1110)` for `text`).
3. **Skipping (`skipToGroupEnd`)**: If `header`, `text`, and `modifier` are all unchanged and `TextBox` wasn't invalidated, the body is skipped completely.
4. **Restart scope (`endRestartGroup()?.updateScope`)**: Registers a lambda that Compose calls if any `State<T>` read inside `TextBox` changes, triggering a targeted recomposition of just this group.
