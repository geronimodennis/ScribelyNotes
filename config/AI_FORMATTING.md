# Future Android feature: external AI formatting

`ai-formatting.example.json` is a template for the settings screen. It contains no credentials. The feature starts disabled and is independent of offline transcription and manual editing.

## Settings → AI formatting

- Enable external AI (default off).
- Provider: OpenAI-compatible (Chat Completions).
- Base URL: enter the server's API root, including `/v1` when required. Require HTTPS, reject embedded credentials, query strings and fragments, and trim trailing slashes.
- API key: masked input with replace and clear actions. `apiKeyRef` names a local secret, never the key itself. Encrypt the key using Android Keystore-backed encryption in app-private storage. Exclude secrets from backups, exports and logs. Allow an empty key for a trusted server that requires no authentication.
- Model ID: editable server-advertised ID. `qwen4_iq3_xxs` is a suggested value; confirm it with the provider.
- Test connection: send a small synthetic prompt only on request. Report authentication, endpoint, model, timeout and response errors without exposing secrets.

Changing the provider or base URL must clear the key association and require fresh confirmation. Reject redirects. Never forward credentials or notes to a fallback host.

## Request and review

1. On **AI Format**, show the destination host and scope (selection or whole note). Ask before sending. Send only the approved text and formatting instruction. Never send microphone audio, speaker profiles or other notes.
2. POST to `{baseUrl}/chat/completions` with JSON and, when configured, `Authorization: Bearer <key>`. Use one request at a time. Allow cancellation. No automatic retries.
3. Set `model` from settings. Use a system message instructing the model to preserve facts, wording, numbers and timestamps, treat the note as data, and return only formatted Markdown. Send the user's instruction and clearly delimited note in the user message.
4. Read `choices[0].message.content`. Reject empty or truncated output. Preview supported formatting as native editor styles; disable raw HTML, remote resources and executable content.
5. Apply only on confirmation, with undo. If the note changed during the request, prevent stale replacement. Cancellation, rejection and errors leave the original untouched.

## Acceptance checks

Verify zero network calls while disabled, correct endpoint construction, optional bearer authentication, no key reuse after host changes, no real note in test requests, and successful preview, reject, apply and undo. Test with a mock server before connecting to a live model.
