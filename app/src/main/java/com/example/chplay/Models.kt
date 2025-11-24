package com.example.chplay

// Model cho từng Ứng dụng/Game
data class AppModel(
    val title: String,
    val category: String,
    val rating: String,
    val imageRes: Int
)

// Model cho từng Section (Mục lớn)
data class SectionModel(
    val title: String,
    val apps: List<AppModel>,
    val type: Int // 0: Dọc (Suggested), 1: Ngang (Recommended)
) {
    companion object {
        const val TYPE_VERTICAL = 0
        const val TYPE_HORIZONTAL = 1
    }
}