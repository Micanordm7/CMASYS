package com.example.cmasys.journey.domain

import com.example.cmasys.members.domain.JourneyEntry
import com.example.cmasys.members.domain.currentStage
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class CurrentStageTest {

    private val marie = Person(id = "1", firstName = "Marie", lastName = "Exemple")
    private val paul = Person(id = "2", firstName = "Paul", lastName = "Exemple")
    @Test
    fun returnsMostRecentStage() {
        val entries = listOf(
            JourneyEntry("1", "Baptême", "2026-09-20"),
            JourneyEntry("1", "Visiteur", "2026-01-10"),
        )
        assertEquals("Baptême", currentStage(marie, entries))
    }

    @Test
    fun ignoresOtherPeople() {
        val entries = listOf(
            JourneyEntry("1", "Baptême", "2026-09-20"),
            JourneyEntry("1", "Visiteur", "2026-01-10"),
            JourneyEntry("2", "Visiteur", "2026-06-10"),
            JourneyEntry("2", "membre", "2026-12-10"),
        )
        assertEquals("Visiteur", currentStage(marie, entries))
        assertEquals("membre", currentStage(paul, entries))

       // TODO() // à toi : Marie est « Visiteur », Paul (id "2") est « Membre » plus tard
    }

    @Test
    fun returnsNullWithoutEntries() {
        val entries = emptyList<JourneyEntry>()
        assertNull("Visiteur", currentStage(marie, entries))
        assertNull("membre", currentStage(paul, entries))
        //TODO() // à toi : liste vide, utilise assertNull(...)

    }
}