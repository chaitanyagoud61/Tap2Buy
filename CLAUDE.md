# CLAUDE.md

Guidance for Claude Code when working in this repository.

## Git rules — read first

- **Never push.** Do not run `git push` (or `gh pr create`) under any circumstance unless I
  explicitly ask in that message. "The change is done" is not permission to push.
- **Do not commit unless asked.** Leave changes in the working tree so I can review the diff.
  If I ask for a commit, commit only the files related to that task — never `git add -A`.
- **Never rewrite history or discard work.** No `git reset --hard`, `git checkout --`,
  `git rebase`, `git commit --amend`, or force-push.
- **Never create or switch branches** on your own. Current working branch is `master`;
  the main branch for PRs is `main`.
- **Never touch `local.properties`** — it is machine-local (SDK path) and git-ignored.

## Secrets and data handling

- No API keys, tokens, passwords, or endpoints with embedded credentials in source or in
  `gradle.properties`. Put them in `local.properties` (git-ignored) or the environment and
  read them through `buildConfigField`.
- No real customer data in code, tests, fixtures, or commit messages. Use obviously fake
  placeholders (`user@example.com`, `+91 00000 00000`).
- This is a work repo and chats are monitored — keep PII/PHI, IDs, and financial account
  details out of the conversation too.

## Project

Tap2Buy — single-module Android app, Kotlin + Jetpack Compose.

- Package / namespace: `in.chaitanya.tap2buy` (note the backticked `` `in` `` in Kotlin
  sources — `in` is a Kotlin keyword).
- `minSdk 24`, `targetSdk 36`, `compileSdk 36`, Java/JVM target 11.
- Single module `:app`. Dependencies live in `gradle/libs.versions.toml` (version catalog) —
  add them there, never as hardcoded coordinates in `app/build.gradle.kts`.

### Stack

| Concern | Library |
|---|---|
| UI | Compose (BOM `2025.06.01`), Material 3 |
| DI | Hilt + KSP (`@HiltAndroidApp` on `Tap2BuyApplication`, `@AndroidEntryPoint` on activities) |
| Networking | Retrofit + Gson converter, OkHttp + logging interceptor |
| Async | kotlinx-coroutines |
| State | `ViewModel` + `StateFlow`, collected with `collectAsStateWithLifecycle()` |

Hilt uses **KSP**, not kapt. Annotation-processed deps go in the `ksp(...)` configuration.

### Layout

```
app/src/main/java/in/chaitanya/tap2buy/
  Tap2BuyApplication.kt   @HiltAndroidApp entry point
  MainActivity.kt         @AndroidEntryPoint, hosts Compose content
  di/                     Hilt modules (NetworkModule provides OkHttp + Retrofit)
  ui/theme/               Compose theme
```

Suggested convention as features land: `data/` (DTOs, Retrofit services, repositories),
`domain/` (models), `ui/<feature>/` (screen + its `@HiltViewModel`).

## Build

**The default `java` on this machine is a 32-bit JRE 8 and cannot run Gradle.** Command-line
builds must use Android Studio's bundled JBR:

```bash
JAVA_HOME="/c/Program Files/Android/Android Studio/jbr" ./gradlew :app:assembleDebug
```

Other useful targets (same `JAVA_HOME` prefix):

- `./gradlew :app:testDebugUnitTest` — unit tests
- `./gradlew :app:lintDebug` — Android lint
- `./gradlew :app:connectedDebugAndroidTest` — instrumented tests (needs a device/emulator)

Verify a change compiles with `assembleDebug` before reporting it done.

## Dependency version ceiling — important

AndroidX releases newer than the versions pinned in `libs.versions.toml` require
**AGP 9.1+ / compileSdk 37** and will fail the build with "AAR metadata" errors. Specifically,
do **not** bump these without also migrating AGP:

- `androidx.core:core-ktx` — max `1.17.0`
- `androidx.lifecycle:*` — max `2.9.x`
- `androidx.activity:activity-compose` — max `1.11.0`
- Compose BOM — max `2025.09.00` (`2025.10.x`+ needs compileSdk 37)

If a version bump is genuinely needed, raise it with me first — moving to AGP 9 also means
Gradle 9, JDK 17 baseline, and AGP 9 DSL changes (`kotlinOptions` is removed, etc.).

## Working style

- Match the surrounding code: existing style is idiomatic Kotlin, no wildcard imports,
  trailing commas avoided, comments only where intent isn't obvious.
- Prefer editing existing files over adding new ones; don't add a file per class if it fits
  an existing one naturally.
- Don't add README/summary markdown files unless I ask.
- Say plainly when something is unverified — if the build wasn't run or a device test was
  skipped, state that instead of implying it passed.
