#!/usr/bin/env bash
# Run without Android/Gradle; requires Kotlin CLI (kotlinc) and Java.
set -euo pipefail
cd "$(dirname "$0")/.."
work=$(mktemp -d)
trap 'rm -rf "$work"' EXIT
cat > "$work/Check.kt" <<'KOTLIN'
package com.music.bitchord.ui.screens
fun main() {
    var checks = 0
    fun verify(value: Boolean) { check(value) { "Check ${checks + 1} failed" }; checks++ }
    verify(novaDiscovery.size == 18)
    verify(novaDiscovery.map { it.query }.distinct().size == 18)
    verify(novaDiscovery.map { it.label }.distinct().size == 18)
    verify(novaDiscovery.all { it.label.isNotBlank() && it.query.isNotBlank() && it.detail.isNotBlank() })
    verify(NovaDiscoveryGroup.entries.map { novaDiscoveryFor(it).size } == listOf(4, 6, 4, 4))
    verify(NovaDiscoveryGroup.entries.flatMap { novaDiscoveryFor(it) } == novaDiscovery)
    verify(showNovaDiscovery("", false, false))
    verify(showNovaDiscovery("  ", false, false))
    verify(!showNovaDiscovery("music", false, false))
    verify(!showNovaDiscovery("", true, false))
    verify(!showNovaDiscovery("", false, true))
    println("$checks Nova discovery logic checks passed")
}
KOTLIN
kotlinc sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/screens/NovaDiscovery.kt "$work/Check.kt" -include-runtime -d "$work/check.jar"
java -jar "$work/check.jar"
