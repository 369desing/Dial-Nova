# Dial Nova 3.0.0 — Beyond Music

A global-first Android music player fork of [Dial](https://github.com/shteeeb/Dial), based on [BitChord](https://github.com/kushagrasinghx/BitChord). Based on the supplied upstream source snapshot `4cfca3e8c63cbb2a8c7d318dfdd8f5fd3f0bac9e` and Nova 2.0.3-nova.1, not the earlier offline-only sample.

## What's new

- Global Nova Explore: 18 one-tap music searches across Discover, Genres, Moods and Activities. Gradient cards, selected tab accessibility, compact layout and a retry button on online search failure. These are search shortcuts, not live chart feeds or AI recommendations.
- English-first Nova Explore without regional branding. All languages remain searchable through the original provider; existing translations are retained.
- Separate optimized test APK and signed production release workflows, checksums, unit-test configuration and issue templates.
- Original streaming, source selection, background playback, AutoMix, audio effects, lyrics, themes, library, playlists, downloads, podcasts, widgets and Android Auto remain in the source. No new catalogue, streaming API or DSP algorithm has been added.

See [NOVA_CHANGELOG.md](NOVA_CHANGELOG.md) and [NOVA_TESTING.md](NOVA_TESTING.md). Android build and live streaming have **not yet been verified**. Availability, access rights, region, login and server dependencies remain those of the original providers. Only stream or download content you are authorized to access.

## Build a test APK using GitHub (recommended first)

1. Extract the ZIP and create a new GitHub repository (e.g. `Dial-Nova`). Upload the **contents** of the extracted `Dial-Nova` directory, including hidden `.github` files and the Gradle wrapper. For distributed binaries, make the corresponding GPL source available.
2. Open **Actions → Dial Nova APK → Run workflow** on `main`; a push to `main` also starts a build. Choose `arm64-v8a` for most recent phones, or `all` for all supported ABIs. Tests are enabled by default; the APK artifact is uploaded before unit tests run.
3. If the build succeeds, open the run and download `Dial-Nova-APK-<run>` under Artifacts. Extract it and install the appropriate APK on Android 8.0 or later. If tests fail, inspect the logs before distributing.
4. The test package is `com.dialnova.music.dev`. It is an optimized benchmark build with debug signing, not a production release. For repeat installs, configure your own persistent `NOVA_DEBUG_KEYSTORE_BASE64` secret (standard debug alias/password) before the first build. Never commit keys or passwords. A different signing key prevents in-place updates; back up any data before uninstalling.

Git example, from the extracted directory:

```bash
git init -b main
git add .
git commit -m "Dial Nova 3.0.0 global edition"
git remote add origin https://github.com/YOUR-USERNAME/Dial-Nova.git
git push -u origin main
```

## Production releases and in-app update checks

Only after the test APK and provider integrations have been tested, configure a production release. The production package is `com.dialnova.music` (separate from the dev APK); it cannot update the dev APK in place. The original Dial also has a different package ID. The release workflow will fail closed without all signing secrets.

Create a signing key once, in a secure location outside the repository:

```bash
keytool -genkeypair -v -keystore nova-release.jks -keyalg RSA -keysize 3072 -validity 10000 -alias nova
```

Back up the key and passwords securely. Losing the key prevents future updates to installed production apps. In GitHub **Settings → Secrets and variables → Actions**, set:

| Secret | Value |
|---|---|
| `NOVA_RELEASE_KEYSTORE_BASE64` | Base64 of your private keystore (e.g. `base64 -w0 nova-release.jks` on Linux) |
| `NOVA_RELEASE_STORE_PASSWORD` | Keystore password |
| `NOVA_RELEASE_KEY_ALIAS` | Key alias (e.g. `nova`) |
| `NOVA_RELEASE_KEY_PASSWORD` | Key password |

Do not post these values anywhere public. Review dependencies and workflow permissions before allowing a build to access secrets. When tested, create the matching version tag:

```bash
git tag v3.0.0
git push origin v3.0.0
```

**Dial Nova Signed Release** builds `prodRelease`, verifies each APK signature, generates SHA-256 checksums, then publishes a GitHub Release with the ABI-specific and universal APKs. Existing releases are not overwritten. The release build enables the existing in-app updater for **this repository**. This requires a publicly accessible release; the updater does not silently install updates. Android requires user confirmation and a compatible package/signature. For every later release, increase `versionCode` and `versionName`, update `NOVA_CHANGELOG.md`, and use the same production key. The test workflow intentionally leaves the updater disabled to avoid suggesting production APKs to dev users.

## Local build and tests

JDK 17, Android SDK platforms 36 and 37, NDK 27.0.12077973, CMake 3.22.1, and internet access for Gradle/native dependencies are required. These tool versions follow the original project and must be available to the runner.

```bash
./gradlew :app:assembleDevBenchmark -x :app:lintVitalDevBenchmark -PnoBenchmarkSuffix -Parm64Only
./gradlew :app:testDevDebugUnitTest
./gradlew :sharedUi:jvmTest --tests com.music.bitchord.NovaDiscoveryTest
# Standalone logic checks, requiring only Kotlin CLI and Java:
bash scripts/nova-smoke-test.sh
```

The original optional Last.fm and Listen Together services still need any applicable credentials or server configuration. No credentials or server deployment are included. Separate package IDs may affect integrations tied to the original signing certificate or package. Existing player and theme implementations are retained, not redesigned; some upstream text and translations may still mention Dial.

## License and credits

GNU GPL v3.0. Original copyright, [LICENSE](LICENSE), [NOTICE.md](NOTICE.md), [Dial](https://github.com/shteeeb/Dial), [BitChord](https://github.com/kushagrasinghx/BitChord), and [upstream documentation](UPSTREAM_README.md) are retained. Upstream screenshots are not Nova screenshots. Not affiliated with YouTube, Google, Spotify or any music provider. This app does not host music. Comply with provider terms and applicable law.
