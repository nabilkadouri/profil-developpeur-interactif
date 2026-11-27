package com.example.exercicescompose.data

data class Profile(
    val fullName: String,
    val job: String,
    val description: String,
    val skills: List<String>,
    val isAvailable: Boolean,
    val avatarRes: Int,
    val email: String,
    val location: String,
    val projects: List<Project>
)

data class Project(
    val id: Int,
    val title: String,
    val description: String,
    val technologies: List<String>
)