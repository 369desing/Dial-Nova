# Nova 3.0.0 validation and release checklist

## Completed locally

- `bash scripts/nova-smoke-test.sh`: 11 standalone Kotlin/JVM checks passed, including 18 unique searchable categories, group partitioning and visibility rules.
- GitHub workflows parsed and their literal shell scripts checked with `bash -n`.
- Previous Nova source ZIP comparison: only intended files changed; original online provider, playback, native, AI-model, audio and other existing code retained. Original GPL and NOTICE retained.
- ZIP integrity checked after packaging.

## Not run

No Android SDK, Gradle dependency cache or attached device is available in the preparation environment. No Android Gradle compilation, Compose rendering, Android or Gradle JVM unit test suite, APK signing, GitHub workflow execution, actual online streaming, login, or AutoMix playback has been verified. SDK 37, original dependencies and services must be available. A standalone Kotlin check is not an APK test. The proposed full player UI, DSP/AI improvements, true chart/recommendation feeds, data-saver and performance tuning are not implemented in this release.

## Device checklist

1. Run the test workflow; download and install the right ABI APK. Check app startup, permissions and package identity. Test on at least Android 8 and a current Android release if possible.
2. Open Search using the default online source. Switch between Discover, Genres, Moods and Activities. Confirm the 18 tiles submit the intended terms, tabs are accessible, manual song searches in any language work, search history remains, and alternate sources do not show the tiles. Test light/dark themes, large text, landscape, tablet and desktop.
3. Disable internet and search. Check the error and Retry search button; restore connectivity and retry. Check play/pause, seeking, next/previous, queue, background playback and notification. Check local playback in airplane mode and different providers on Wi-Fi and mobile data.
4. Test AutoMix on eligible authorized tracks, gapless/crossfade, EQ, lyrics, Spotify import, downloads where allowed, and other upstream integrations. Measure buffering, battery and RAM before changing streaming parameters or AI models.
5. Test backup and restore, login and permissions. Verify dev build does not offer production updates. Check persistent dev-key updates without uninstalling.
6. Review provider terms, permissions, GPL distribution and dependencies. Configure production signing, push a matching tag, verify SHA256SUMS.txt and APK signatures, install the production APK. Test a higher-version build with the same key and the fork's public release endpoint before promoting to users.
