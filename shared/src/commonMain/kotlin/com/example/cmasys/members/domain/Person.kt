package com.example.cmasys.members.domain

data class Person(
    val id: String,
    val firstName: String,
    val lastName: String,
    val phone: String? = null,
    )
