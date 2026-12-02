package ru.college.lostandfound

object MockData {
    val announcements = mutableListOf(
        Announcement(type = "Найдено", title = "Зонт", place = "Гардероб"),
        Announcement(type = "Потеряно", title = "Пропуск", place = "Столовая"),
        Announcement(type = "Найдено", title = "Наушники", place = "Аудитория 302")
    )
}