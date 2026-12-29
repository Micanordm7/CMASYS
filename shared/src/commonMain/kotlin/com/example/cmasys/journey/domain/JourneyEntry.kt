package com.example.cmasys.journey.domain

import com.example.cmasys.members.domain.Person


data class JourneyEntry(
    val personId: String,
    val stageName: String,
    val enteredOn: String, // format "2026-12-28"
    )

fun currentStage(person: Person, entries: List<JourneyEntry>): String? {
    // 1. garder les passages de cette personne
    // 2. prendre le plus récent
    // 3. renvoyer le nom de l'étape, ou null s'il n'y en a pas
    val currentStage  = entries.filter { it.personId == person.id }
                        .maxByOrNull{it.enteredOn}?.stageName
    return currentStage;
}
