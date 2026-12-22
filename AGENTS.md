# Scribely Notes agent instructions

## Start here

- Read `README.md`, `config/AI_FORMATTING.md`, and `LECTURE_APP_HANDOFF.md` if present. The handoff is a local progress log and implementation plan, excluded from Git. Check `git status --short` before editing. Preserve other work.
- Work on one task at a time. No parallel commands, nested agents or delegation unless the user explicitly requests it. The designated implementation worker is `strata-mf/qwen4_iq3_xxs`. Check that it is idle before starting a new assignment. Keep one active assignment per worker.
- Resume at the first unfinished step. Record changes, commands, results, blockers and the next action in the local handoff. Review against the requirements, correct discrepancies and repeat relevant checks. Separate verified behavior from planned features and untested claims.

## Product requirements

- Native Android, Kotlin, Jetpack Compose and Room. Keep capture, inference and networking off the UI thread. Bound audio queues and report overload.
- Start with the mic off. Require consent and permission. Close mic, backgrounding, screen lock, permission loss and leaving the note must end capture and cancel pending work. Reject stale callbacks and never auto-resume.
- Verify the enrolled teacher before transcription. Skip uncertain or mixed speech. Keep audio and temporary voice references out of persistent storage and logs. Never silently fall back to transcribing everyone.
- Append timestamped text without overwriting rich-text edits, formatting or selection. Autosave locally. Test reopening and process restart.
- External AI is opt-in. Verify the user's separate voice and wake phrase (“Hey Scribely”) for hands-free commands. Continue lecture transcription during requests. Send only authorized text to the configured provider. Preview changes and support reject, accept and undo without losing subsequent edits or speech. Protect keys with Android Keystore.

## Models and release

- Bundle multilingual Tiny and Large V3 Turbo Q5_0 (default) under `app/src/main/assets/models/`. Weights are ignored by Git; verify their presence and checksums before packaging.
- Base and Small are optional user downloads or imports under `filesDir/models/`. Never fetch them at build time. Verify before activation, exclude from backups and switch only when idle.
- Deliver one signed, non-debuggable universal APK containing all offline dependencies. Use owner-provided release credentials outside Git. Report missing signing credentials as a blocker. Never publish without approval.

## Verification

Run relevant checks sequentially from the repository root. On macOS/Linux substitute `./gradlew` for `.\gradlew.bat`.

```powershell
.\gradlew.bat --no-parallel --max-workers=1 testDebugUnitTest lintDebug assembleDebug
.\gradlew.bat --no-parallel --max-workers=1 connectedDebugAndroidTest
.\gradlew.bat --no-parallel --max-workers=1 assembleRelease
```

Instrumentation requires an authorized test device or emulator. Use mocks for provider requests. Test rapid mic toggles, late results, model switching, formatting during transcription and storage failures. Verify speaker filtering and sustained latency on physical hardware with consented recordings.

For release, inspect APK assets and native libraries, verify the signature with `apksigner`, record file size and SHA-256, and test clean offline installation and update retention without erasing user data. Report any skipped tests and why. Keep recordings, credentials, local paths, model weights and build artifacts out of commits.
