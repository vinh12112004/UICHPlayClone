package com.example.chplay

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val rvMain = findViewById<RecyclerView>(R.id.rvMain)

        val defaultImg = R.drawable.ic_launcher_background

        val suggestedApps = listOf(
            AppModel("Mech Assemble: Zombie", "Action • Role Playing", "4.8", R.drawable.img_zombie),
            AppModel("MU: Hong Hoa Dao", "Role Playing", "4.8", R.drawable.img_mu),
            AppModel("War Inc: Rising", "Strategy • Tower Defense", "4.9", R.drawable.img_war),
            AppModel("Genshin Impact", "Adventure", "4.6", R.drawable.img_genshin),
            AppModel("Pubg Mobile", "Action", "4.5", R.drawable.img_pubg)
        )

        val recommendedApps = listOf(
            AppModel("Suno - AI Music", "Music & Audio", "4.5", R.drawable.img_suno),
            AppModel("Claude AI", "Productivity", "4.7", R.drawable.img_claude),
            AppModel("DramaBox", "Entertainment", "4.2", R.drawable.img_dramabox),
            AppModel("ChatGPT", "Productivity", "4.8", R.drawable.img_genshin),
            AppModel("Duolingo", "Education", "4.9", R.drawable.img_genshin)
        )

        // 2. Tạo danh sách các Section
        val sections = listOf(
            // Section 1: Suggested (Dọc)
            SectionModel("Suggested for you", suggestedApps, SectionModel.TYPE_VERTICAL),

            // Section 2: Recommended (Ngang)
            SectionModel("Recommended for you", recommendedApps, SectionModel.TYPE_HORIZONTAL),

            // Section 3:
            SectionModel("New & Updated Games", recommendedApps.shuffled(), SectionModel.TYPE_HORIZONTAL)
        )

        // 3. Setup RecyclerView chính
        val parentAdapter = ParentAdapter(this, sections)
        rvMain.layoutManager = LinearLayoutManager(this)
        rvMain.adapter = parentAdapter
    }
}