package com.music.bitchord

import com.music.bitchord.ui.screens.NovaDiscoveryGroup
import com.music.bitchord.ui.screens.novaDiscovery
import com.music.bitchord.ui.screens.novaDiscoveryFor
import com.music.bitchord.ui.screens.showNovaDiscovery
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class NovaDiscoveryTest {
    @Test fun allShortcutsAreDistinctAndSearchable() {
        assertEquals(18, novaDiscovery.size)
        assertEquals(18, novaDiscovery.map { it.query }.toSet().size)
        assertEquals(18, novaDiscovery.map { it.label }.toSet().size)
        assertTrue(novaDiscovery.all { it.query.isNotBlank() && it.label.isNotBlank() && it.detail.isNotBlank() })
    }
    @Test fun groupsPartitionTheCatalogue() {
        assertEquals(listOf(4, 6, 4, 4), NovaDiscoveryGroup.entries.map { novaDiscoveryFor(it).size })
        assertEquals(novaDiscovery, NovaDiscoveryGroup.entries.flatMap { novaDiscoveryFor(it) })
    }
    @Test fun onlyShowOnEmptyOnlineSearch() {
        assertTrue(showNovaDiscovery("", false, false))
        assertTrue(showNovaDiscovery(" ", false, false))
        assertFalse(showNovaDiscovery("music", false, false))
        assertFalse(showNovaDiscovery("", true, false))
        assertFalse(showNovaDiscovery("", false, true))
    }
}
