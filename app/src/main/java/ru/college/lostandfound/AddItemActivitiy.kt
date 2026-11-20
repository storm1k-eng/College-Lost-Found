package ru.college.lostandfound

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import androidx.appcompat.app.AppCompatActivity

class AddItemActivitiy : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_item_activitiy)

        val rbLost = findViewById<RadioButton>(R.id.rbLost)
        val etTitle = findViewById<EditText>(R.id.etTitle)
        val etPlace = findViewById<EditText>(R.id.etPlace)
        val btnSave = findViewById<Button>(R.id.btnSave)

        btnSave.setOnClickListener {
            val type = if (rbLost.isChecked) "Потеряно" else "Найдено"
            val title = etTitle.text.toString().trim()
            val place = etPlace.text.toString().trim()

            if (title.isNotEmpty() && place.isNotEmpty()) {
                AnnouncementStorage.add(this, Announcement(type, title, place))
                finish()
            }
        }
    }
}