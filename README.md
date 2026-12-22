<h1 align="center">Scribely Notes</h1>

<p align="center">
  <img src="branding/scribely-readme.png" width="780" alt="Scribely Notes logo beside Nib, a songbird wearing headphones and writing in a notebook">
</p>

<p align="center">
  <strong>Let your words flow into notes.</strong><br>
  Local speech recognition powered by Whisper.
</p>

<p align="center">
  <a href="#meet-the-crew">Meet the crew</a> ·
  <a href="#biology-101">Biology 101</a> ·
  <a href="#build-the-prototype">Build it</a> ·
  <a href="#privacy-and-optional-ai">Privacy</a>
</p>

Ever been so busy writing down the last thing your teacher said that you missed the next one? Scribely Notes is an Android app in development for turning lectures, meetings and your own spoken ideas into editable notes.

> **Under construction:** The public prototype opens with the microphone off and the mic button disabled. The scenes below show what we're building. [Follow development on GitHub](https://github.com/geronimodennis/ScribelyNotes/issues).

## Meet the crew

<img align="right" src="branding/sol-listening.svg" width="164" alt="Sol the purple owl listening with a pencil ready">

**Nib** is the little bird in headphones up top. Nib loves a fresh page, a sharp pencil and a good numbered list.

**Sol** is our new owl. Sol has an open book for a face, a sound wave on their belly and one question before every recording: **“Whooo should I listen to?”**

The plan is to let you choose under **Speech Recognition**:

- **Teacher Only** · Follow your lecturer, even when the back row gets chatty.
- **All Speakers** · Capture a brainstorm in one running note.
- **Multiple Speakers** · Label each turn so you can tell who suggested pizza.
- **Personal Dictation** · Talk through an idea on your walk home.

<br clear="right">

## Biology 101

*Nib and Sol take the front row. Someone behind them has forgotten a pen.*

1. **Choose the speaker.** With permission, open a note and tap **Open mic**. Let the teacher speak alone for 10–20 seconds to create a temporary voice reference.
2. **Watch the words arrive.** A small panel at the bottom of the editor will show the sentence taking shape. When the teacher finishes a thought, the panel will disappear and a new line will land in your notes.
3. **Optionally ask for formatting.** After enrolling your own voice and enabling an external provider, say **“Hey Scribely, organize the definitions into a numbered list.”** Review the proposed changes before applying them.
4. **Close the mic.** Capture and transcription will stop together. Finalized text stays in the note. An unfinished sentence may be discarded.

### What makes it onto the page?

| What happens | Expected behavior |
| --- | --- |
| Teacher: “Mitosis produces two daughter cells.” | Append the sentence to the note. |
| A nearby student asks for a pen. | Skip the student's speech. |
| You: “Hey Scribely, make mitosis a heading.” | Request a formatting preview. Keep the command out of the transcript. |
| The teacher starts explaining meiosis while the request runs. | Keep transcribing. Accepting or undoing the preview should preserve the new paragraph. |

## <img src="branding/sol.svg" width="36" alt=""> How does Sol know who's speaking?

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
