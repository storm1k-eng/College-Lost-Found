package ru.college.lostandfound

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import ru.college.lostandfound.Announcement
import ru.college.lostandfound.MockData

object SharedPreferencesHelper {
    private const val PREFS_NAME = "lost_and_found_prefs"
    private const val KEY_ANNOUNCEMENTS = "announcements_list"

    fun saveAnnouncements(context: Context, announcements: List<Announcement>) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val editor = prefs.edit()
        val gson = Gson()
        val json = gson.toJson(announcements)
        editor.putString(KEY_ANNOUNCEMENTS, json)
        editor.apply()
    }

    fun loadAnnouncements(context: Context): MutableList<Announcement> {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val gson = Gson()
        val json = prefs.getString(KEY_ANNOUNCEMENTS, null)

        if (json == null) {
            return MockData.announcements
        }

        val type = object : TypeToken<MutableList<Announcement>>() {}.type
        return gson.fromJson(json, type)
    }

    fun updateAnnouncementStatusById(context: Context, id: String) {
        val list = loadAnnouncements(context)
        for (item in list) {
            if (item.id == id) {
                item.isReturned = true
                break
            }
        }
        saveAnnouncements(context, list)
    }
}