package com.example.cmasys

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.cmasys.journey.domain.Person
import com.example.cmasys.members.domain.JourneyEntry
import com.example.cmasys.members.domain.currentStage

@Composable
@Preview
fun App() {
    MaterialTheme {
        val marie = Person(id = "2", firstName = "Marie", lastName = "Exemple")
        val entries = listOf(
            JourneyEntry("2", "Visiteur", "2026-01-10"),
            JourneyEntry("1", "Études bibliques", "2026-05-02"),
            JourneyEntry("2", "Membre", "2026-08-15"),
            JourneyEntry("1", "Baptême", "2026-09-20"),
        )
        Text("Etape : ${currentStage(marie, entries)}",
            Modifier.padding(24.dp),
            style = MaterialTheme.typography.labelLarge)
    }
}