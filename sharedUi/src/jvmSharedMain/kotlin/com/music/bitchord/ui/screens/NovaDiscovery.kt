package com.music.bitchord.ui.screens

/** Search shortcuts, not a separate catalogue, live charts or AI recommendations. */
internal enum class NovaDiscoveryGroup(val title: String) {
    DISCOVER("Discover"), GENRES("Genres"), MOODS("Moods"), ACTIVITIES("Activities")
}

internal data class NovaDiscovery(
    val label: String,
    val query: String,
    val detail: String,
    val group: NovaDiscoveryGroup,
)

internal val novaDiscovery = listOf(
    NovaDiscovery("Trending", "global trending music hits", "Popular music searches", NovaDiscoveryGroup.DISCOVER),
    NovaDiscovery("Top charts", "global top music charts", "Explore chart playlists", NovaDiscoveryGroup.DISCOVER),
    NovaDiscovery("New releases", "new music releases", "Discover recent music", NovaDiscoveryGroup.DISCOVER),
    NovaDiscovery("DJ & remixes", "DJ mixes dance remixes", "Mixes & club tracks", NovaDiscoveryGroup.DISCOVER),
    NovaDiscovery("Pop", "international pop music hits", "Pop favorites", NovaDiscoveryGroup.GENRES),
    NovaDiscovery("Hip-hop", "hip hop rap music", "Rap & hip-hop", NovaDiscoveryGroup.GENRES),
    NovaDiscovery("Rock", "rock music hits", "Rock & alternative", NovaDiscoveryGroup.GENRES),
    NovaDiscovery("Electronic", "electronic dance music EDM", "Dance & electronic", NovaDiscoveryGroup.GENRES),
    NovaDiscovery("R&B & soul", "R&B soul music", "Soulful sounds", NovaDiscoveryGroup.GENRES),
    NovaDiscovery("Jazz & classics", "jazz classical instrumental music", "Timeless sounds", NovaDiscoveryGroup.GENRES),
    NovaDiscovery("Chill", "chill relaxing acoustic music", "Unwind & relax", NovaDiscoveryGroup.MOODS),
    NovaDiscovery("Romance", "romantic love songs", "Love songs", NovaDiscoveryGroup.MOODS),
    NovaDiscovery("Feel good", "uplifting feel good music", "Positive energy", NovaDiscoveryGroup.MOODS),
    NovaDiscovery("Nostalgia", "classic throwback music hits", "Rediscover favorites", NovaDiscoveryGroup.MOODS),
    NovaDiscovery("Party", "party dance music playlist", "Keep the party going", NovaDiscoveryGroup.ACTIVITIES),
    NovaDiscovery("Workout", "energetic workout music", "Energy & motivation", NovaDiscoveryGroup.ACTIVITIES),
    NovaDiscovery("Focus", "instrumental focus study music", "Find your flow", NovaDiscoveryGroup.ACTIVITIES),
    NovaDiscovery("Sleep", "calm sleep ambient music", "Slow down", NovaDiscoveryGroup.ACTIVITIES),
)

internal fun novaDiscoveryFor(group: NovaDiscoveryGroup): List<NovaDiscovery> =
    novaDiscovery.filter { it.group == group }

internal fun showNovaDiscovery(query: String, searchingOtherSource: Boolean, hasResults: Boolean): Boolean =
    query.isBlank() && !searchingOtherSource && !hasResults
