package com.example.cmasys.members.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.cmasys.journey.domain.JourneyEntry
import com.example.cmasys.journey.domain.currentStage
import com.example.cmasys.members.domain.Person

@Composable
fun PeopleScreen( people: List<Person>,
                  entries: List<JourneyEntry>){
    var  query by remember { mutableStateOf("") }
    //val visiblePeople = people
    val visiblePeople = people.filter { person ->
                person.firstName.contains(query, ignoreCase = true) ||
                person.lastName.contains(query, ignoreCase = true)

    }
    Card {
        Column(horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
            ) {
            OutlinedTextField(value = query,
                                onValueChange = {query = it},
                                label = { Text("Rechercher") },
                                singleLine = true,

                )
            LazyColumn(contentPadding = PaddingValues(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally) {
                item {
                        Text("Liste des personnes", style = MaterialTheme.typography.bodyLarge)
                }
                items(visiblePeople, key = {it.id}){ person ->
                                    val stage = currentStage(person ,entries)?:"Aucune etape"
                                    Row {
                                        Text("${person.firstName} ${person.lastName}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.secondary,
                                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp))
                                        Text("$stage",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.padding( horizontal = 16.dp, vertical = 8.dp))
                                    }}
            }
        }
    }

}