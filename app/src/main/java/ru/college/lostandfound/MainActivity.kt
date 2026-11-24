package ru.college.lostandfound

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var listView: ListView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnAdd = findViewById<Button>(R.id.btnAdd)
        listView = findViewById(R.id.listView)

        btnAdd.setOnClickListener {
            val intent = Intent(this, AddItemActivitiy::class.java)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        val items = AnnouncementStorage.getAll(this).map {
            "[${it.type}] ${it.title} — ${it.place}"
        }
        listView.adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, items)
    }
}