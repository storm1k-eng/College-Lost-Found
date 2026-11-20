package ru.college.lostandfound

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

data class Announcement(
    val type: String,
    val title: String,
    val place: String
)

object AnnouncementStorage {
    private const val PREFS_NAME = "lost_and_found_prefs"
    private const val KEY_LIST = "announcements_list"

    fun getAll(context: Context): MutableList<Announcement> {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val jsonString = prefs.getString(KEY_LIST, null)

        if (jsonString == null) {
            val initial = mutableListOf(
                Announcement("Потеряно", "Студенческий билет", "Аудитория 305"),
                Announcement("Найдено", "Термос синий с синим брелоком", "Столовая, 2 этаж"),
                Announcement("Потеряно", "Чёрный пенал с ручками", "Библиотека, читальный зал")
            )
            saveAll(context, initial)
            return initial
        }

        val result = mutableListOf<Announcement>()
        val jsonArray = JSONArray(jsonString)
        for (i in 0 until jsonArray.length()) {
            val obj = jsonArray.getJSONObject(i)
            result.add(
                Announcement(
                    type = obj.getString("type"),
                    title = obj.getString("title"),
                    place = obj.getString("place")
                )
            )
        }
        return result
    }

    fun add(context: Context, item: Announcement) {
        val list = getAll(context)
        list.add(0, item)
        saveAll(context, list)
    }

    private fun saveAll(context: Context, list: List<Announcement>) {
        val jsonArray = JSONArray()
        for (item in list) {
            val obj = JSONObject()
            obj.put("type", item.type)
            obj.put("title", item.title)
            obj.put("place", item.place)
            jsonArray.put(obj)
        }
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putString(KEY_LIST, jsonArray.toString()).apply()
    }
}