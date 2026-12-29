package com.example.cmasys

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.cmasys.journey.domain.JourneyEntry
import com.example.cmasys.journey.domain.currentStage
import com.example.cmasys.members.domain.Person
import com.example.cmasys.members.ui.PeopleScreen

@Composable
@Preview
fun App() {
    MaterialTheme {
        val people = listOf(
            Person(id = "1", firstName = "Marie", lastName = "Exemple"),
            Person(id = "2", firstName = "Paul", lastName = "Exemple"),
            Person(id = "3", firstName = "Jean", lastName = "Exemple"),
            Person(id = "4", firstName = "Janne", lastName = "Exemple"),
            Person(id = "5", firstName = "Marc", lastName = "Exemple"),
            Person(id = "6", firstName = "Anette", lastName = "Exemple"),
        )
        val entries = listOf(
            JourneyEntry("2", "Visiteur", "2026-01-10"),
            JourneyEntry("1", "Études bibliques", "2026-05-02"),
            JourneyEntry("2", "Membre", "2026-08-15"),
            JourneyEntry("1", "Baptême", "2026-09-20"),
        )
        PeopleScreen(people,entries)

    }
}