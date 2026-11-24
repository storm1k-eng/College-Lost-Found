package ru.college.lostandfound

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class AddItemActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_item)

        val btnSave = findViewById<Button>(R.id.btnSave)

        btnSave.setOnClickListener {
            finish()
        }
    }
}