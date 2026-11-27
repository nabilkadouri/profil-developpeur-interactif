package com.example.exercicescompose.data

import com.example.exercicescompose.R

val fakeProfiles = listOf(
    Profile(
        fullName = "Léa Martin",
        job = "Développeuse Android",
        description = "Passionnée par les applis mobiles, j'aime créer des interfaces simples et agréables.",
        skills = listOf("Kotlin", "Jetpack Compose", "Git", "Material 3", "Android Studio"),
        isAvailable = true,
        avatarRes = R.drawable.avatar_lea,
        email = "lea@profile.com",
        location = "Rodez, Aveyron",
        projects = listOf(
            Project(
                id = 1,
                title = "MesProduits",
                description = "Appli de liste de produits en Compose.",
                technologies = listOf("Kotlin", "Compose")
            ),
            Project(
                id = 2,
                title = "Météo Express",
                description = "Écran météo simple avec icônes et cartes.",
                technologies = listOf("Kotlin", "Compose", "Material 3")
            ),
            Project(
                id = 3,
                title = "Ma Recette",
                description = "Fiche recette avec ingrédients et étapes.",
                technologies = listOf("Kotlin", "XML")
            ),
            Project(
                id = 4,
                title = "Portfolio Web",
                description = "Mon site personnel pour présenter mes projets.",
                technologies = listOf("HTML", "CSS", "JavaScript")
            )
        )
    ),
    Profile(
        fullName = "Tom Bernard",
        job = "Designer UX/UI",
        description = "Je dessine des écrans clairs et je teste mes idées auprès des utilisateurs.",
        skills = listOf("Figma", "Prototypage", "Accessibilité", "Design System"),
        isAvailable = false,
        avatarRes = R.drawable.avatar_tom,
        email = "tom@profile.com",
        location = "Toulouse, Haute-Garonne",
        projects = listOf(
            Project(
                id = 5,
                title = "Refonte BankApp",
                description = "Nouvelle maquette d'une appli bancaire.",
                technologies = listOf("Figma", "Prototypage")
            ),
            Project(
                id = 6,
                title = "Kit d'icônes",
                description = "50 icônes simples pour une appli mobile.",
                technologies = listOf("Figma", "Illustrator")
            )
        )
    )
)