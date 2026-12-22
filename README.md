# Scribely Notes

<p align="center">
  <img src="branding/scribely-readme.png" width="780" alt="Scribely Notes logo beside Nib, a songbird wearing headphones and writing in a notebook">
</p>

*Let your words flow into notes.*<br>
Local speech recognition powered by Whisper.

Scribely Notes is an offline-first Android app for lectures, meetings, interviews and personal dictation. Its goal is to turn speech into editable notes on your phone, with optional AI assistance for organizing the text.

> **Development status:** The public source is an early Android prototype. The full transcription workflow is still being tested. The steps below describe the intended experience.

## What a lecture session will look like

1. **Choose the speaker.** With permission, open a note and tap **Open mic**. Let the teacher speak alone for 10–20 seconds to create a temporary voice reference.
2. **Take notes.** The app will append timestamped text as the teacher speaks. You can edit an earlier paragraph, add a heading or turn key points into a list while new text arrives.
3. **Optionally ask for formatting.** After enrolling your own voice and enabling an external provider, say **“Hey Scribely, organize the definitions into a numbered list.”** Review the proposed changes before applying them.
4. **Close the mic.** Capture and transcription will stop together. Finalized text stays in the note. An unfinished sentence may be discarded.

### Example: a biology lecture

| What happens | Expected behavior |
| --- | --- |
| Teacher: “Mitosis produces two daughter cells.” | Append the sentence to the note. |
| A nearby student asks for a pen. | Skip the student's speech. |
| You: “Hey Scribely, make mitosis a heading.” | Request a formatting preview. Keep the command out of the transcript. |
| The teacher starts explaining meiosis while the request runs. | Keep transcribing. Accepting or undoing the preview should preserve the new paragraph. |

## How speaker filtering will work

The microphone hears the whole room. A speaker verification model will compare short speech segments with the enrolled teacher's voice. [Whisper large-v3-turbo](https://huggingface.co/openai/whisper-large-v3-turbo) will transcribe accepted segments locally through [whisper.cpp](https://github.com/ggml-org/whisper.cpp).

**Overlapping voices are the main limitation.** Matching a teacher's voice cannot remove another person speaking at the same time. The first version will aim to skip uncertain segments, which can leave gaps. Accuracy, battery use and transcription delay still need testing on physical phones.

## Build the prototype

The project uses Kotlin, Jetpack Compose and Material 3. The [app build file](app/build.gradle.kts) specifies Android 8.0 (API 26) or later and compile SDK 37.

1. Install JDK 17, Android SDK Platform 37 and Android SDK Platform-Tools. Set `ANDROID_HOME` to your SDK directory.
2. Install Gradle 8.14.x on your `PATH` if your checkout lacks the Gradle wrapper.
3. Clone the project and build a debug APK:

```sh
git clone https://github.com/geronimodennis/ScribelyNotes.git
cd ScribelyNotes
gradle :app:assembleDebug
```

If the wrapper is present, use `.\gradlew.bat :app:assembleDebug` on Windows or `./gradlew :app:assembleDebug` on macOS/Linux instead.

With an emulator running or a USB debugging device connected, run:

```sh
adb devices
adb install -r app/build/outputs/apk/debug/app-debug.apk
adb shell am start -n com.notetaker.lecture/.MainActivity
```

The expected launch screen shows **Microphone: Off**. A disabled microphone button is intentional in this prototype. The build steps are provisional until verified on a clean checkout.

## Privacy and optional AI

The planned default is local transcription and editing. Recording requires permission from the people involved and must follow classroom rules. The design keeps voice references in memory and saves finalized notes locally.

Optional formatting will send the command and authorized note text to an OpenAI-compatible server. The provider can read that text. Check its data policy before enabling this feature. The design excludes microphone audio and voice references from requests.

| Setting | Example or purpose |
| --- | --- |
| Base URL | `https://llm.example.com/v1` — the API root, without `/chat/completions` |
| Model ID | The instruction model name advertised by your server |
| API key | Enter in the app's secure settings when available. Never commit a real key. |
| Timeout | 120 seconds by default |

See the [example configuration](config/ai-formatting.example.json) and [provider integration plan](config/AI_FORMATTING.md). These files describe future settings; editing the example does not enable AI in the prototype.

## Reporting issues

[Open an issue](https://github.com/geronimodennis/ScribelyNotes/issues) with your Android version, phone or emulator model, commit ID, steps to reproduce and expected versus actual behavior. For build failures, include `gradle --version` and the first relevant error. Remove personal paths, credentials and classroom content from logs and screenshots.
