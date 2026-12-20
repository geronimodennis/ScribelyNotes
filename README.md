# NoteTakerApp

An Android app in development for turning a lecturer's speech into editable notes.

This repository starts with a Kotlin and Jetpack Compose scaffold. The full lecture workflow is still under development.

## Planned workflow

1. Open a note, turn on the microphone and enroll the lecturer's voice with permission.
2. Transcribe matching speech locally using [Whisper large-v3-turbo](https://huggingface.co/openai/whisper-large-v3-turbo). Skip uncertain speech when voices overlap.
3. Edit and format notes while the lecture continues. Close the microphone to stop listening and transcription.
4. Optionally say “Hey Notes, format my notes” to request a formatting preview from an OpenAI-compatible provider.

External AI is optional. See the [configuration example](config/ai-formatting.example.json) and [design notes](config/AI_FORMATTING.md). Keep API keys, recordings and local model files out of Git.
