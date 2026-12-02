package ru.college.lostandfound

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.RadioGroup
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: AnnouncementAdapter
    private lateinit var rgFilter: RadioGroup
    private lateinit var tvEmpty: TextView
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
                adapter.setData(announcements)
                recyclerView.scrollToPosition(0)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        rgFilter = findViewById(R.id.rgFilter)
        tvEmpty = findViewById(R.id.tvEmpty)
        val btnAdd = findViewById<Button>(R.id.btnAdd)

        announcements = SharedPreferencesHelper.loadAnnouncements(this)

        adapter = AnnouncementAdapter(
            onStatusChanged = { returnedItemId ->
                SharedPreferencesHelper.updateAnnouncementStatusById(this, returnedItemId)
            },
            onListUpdated = { count ->
                tvEmpty.visibility = if (count == 0) View.VISIBLE else View.GONE
            }
        )

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter
        adapter.setData(announcements)

        rgFilter.setOnCheckedChangeListener { _, checkedId ->
            val mode = when (checkedId) {
                R.id.rbActive -> "ACTIVE"
                R.id.rbReturned -> "RETURNED"
                else -> "ALL"
            }
            adapter.filterList(mode)
        }

        btnAdd.setOnClickListener {
            val intent = Intent(this, AddItemActivity::class.java)
            addItemLauncher.launch(intent)
        }
    }
}
