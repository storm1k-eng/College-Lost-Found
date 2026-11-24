package ru.college.lostandfound

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.RadioButton
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class AddItemActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_item)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Новое объявление"

        val btnSave = findViewById<Button>(R.id.btnSave)
        val etTitle = findViewById<TextInputEditText>(R.id.etTitle)
        val etPlace = findViewById<TextInputEditText>(R.id.etPlace)
        val radioLost = findViewById<RadioButton>(R.id.radioLost)
        val radioFound = findViewById<RadioButton>(R.id.radioFound)

        btnSave.setOnClickListener {
            val title = etTitle.text.toString().trim()
            val place = etPlace.text.toString().trim()

            if (title.isEmpty()) {
                etTitle.error = "Введите название"
                return@setOnClickListener
            }

            if (place.isEmpty()) {
                etPlace.error = "Укажите место"
                return@setOnClickListener
            }

            val type = if (radioLost.isChecked) "Потеряно" else "Найдено"

            val newAnnouncement = Announcement(type = type, title = title, place = place)

            val resultIntent = Intent()
            resultIntent.putExtra("NEW_ANNOUNCEMENT", newAnnouncement)

            setResult(RESULT_OK, resultIntent)
            finish()
        }
    }
}