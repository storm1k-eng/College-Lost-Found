package ru.college.lostandfound

import java.io.Serializable
import java.util.UUID

data class Announcement(
    val id: String = UUID.randomUUID().toString(),
    val type: String,
    val title: String,
    val place: String,
    var isReturned: Boolean = false
) : Serializable