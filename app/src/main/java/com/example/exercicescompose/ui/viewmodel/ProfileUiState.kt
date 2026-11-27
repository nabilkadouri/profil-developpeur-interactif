package com.example.exercicescompose.ui.viewmodel

import com.example.exercicescompose.data.Project

data class ProfileUiState(
    val projects: List<Project> = emptyList(),
    val searchQuery: String = "",
    val showOnlyFavorites: Boolean = false,
    val favoriteProjectIds: List<Int> = emptyList()
)