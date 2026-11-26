package ru.college.lostandfound

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.widget.Button
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: AnnouncementAdapter
    private var announcements = mutableListOf<Announcement>()

    private val addItemLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val newAnnouncement = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                result.data?.getSerializableExtra("NEW_ANNOUNCEMENT", Announcement::class.java)
            } else {
                @Suppress("DEPRECATION")
                result.data?.getSerializableExtra("NEW_ANNOUNCEMENT") as? Announcement
            }

            if (newAnnouncement != null) {
                announcements.add(0, newAnnouncement)
                SharedPreferencesHelper.saveAnnouncements(this, announcements)
                adapter.notifyItemInserted(0)
                recyclerView.scrollToPosition(0)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        val btnAdd = findViewById<Button>(R.id.btnAdd)

        announcements = SharedPreferencesHelper.loadAnnouncements(this)

        adapter = AnnouncementAdapter(announcements) { returnedItemId ->
            SharedPreferencesHelper.updateAnnouncementStatusById(this, returnedItemId)
        }

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        btnAdd.setOnClickListener {
            val intent = Intent(this, AddItemActivity::class.java)
            addItemLauncher.launch(intent)
        }
    }
}
