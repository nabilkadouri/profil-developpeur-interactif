package com.example.exercicescompose.ui.screens

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.exercicescompose.ui.theme.ExercicesComposeTheme
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import com.example.exercicescompose.data.Profile
import com.example.exercicescompose.data.Project
import com.example.exercicescompose.data.fakeProfiles
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue

// Écran principal : stateless, il reçoit les valeurs et les actions en paramètres
@Composable
fun ProfileScreen(
    profile: Profile,
    projects: List<Project>,
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    showOnlyFavorites: Boolean,
    onToggleFavoriteFilter: () -> Unit,
    favoriteProjectIds: List<Int>,
    onFavoriteClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item { ProfileHeader(profile = profile) }
        item { SectionTitle(title = "Compétences") }
        item { SkillsRow(skills = profile.skills) }
        item { SectionTitle(title = "Projets") }
        item {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = onSearchQueryChange,
                label = { Text(text = "Rechercher un projet ou une technologie") },
                modifier = Modifier.fillMaxWidth()
            )
        }
        item {
            Button(onClick = onToggleFavoriteFilter) {
                Text(
                    text = if (showOnlyFavorites) {
                        "Afficher tous les projets"
                    } else {
                        "Afficher uniquement les favoris"
                    }
                )
            }
        }
        item {
            Text(
                text = if (projects.size <= 1) {
                    "${projects.size} projet affiché"
                } else {
                    "${projects.size} projets affichés"
                },
                style = MaterialTheme.typography.bodyMedium
            )
        }
        items(
            items = projects,
            key = { project -> project.id }
        ) { project ->
            ProjectCard(
                project = project,
                isFavorite = favoriteProjectIds.contains(project.id),
                onFavoriteClick = {
                    onFavoriteClick(project.id)
                }
            )
        }
        item {
            ContactSection(
                email = profile.email,
                location = profile.location,
                isAvailable = profile.isAvailable
            )
        }
        item {
            ProfileActionButton(
                onClick = { /* Plus tard : envoyer un message */ }
            )
        }
    }
}

// Représente l'en-tête (fond coloré + avatar + textes)
@Composable
fun ProfileHeader(profile: Profile, modifier: Modifier = Modifier) {
    Surface(
        color = MaterialTheme.colorScheme.primaryContainer,
        contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
        shape = MaterialTheme.shapes.large,
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AvatarWithBadge(
                avatarRes = profile.avatarRes,
                isAvailable = profile.isAvailable
            )
            Spacer(modifier = Modifier.height(12.dp))
            ProfileFullName(fullName = profile.fullName)
            ProfileJob(job = profile.job)
            Spacer(modifier = Modifier.height(8.dp))
            ProfileDescription(description = profile.description)
        }
    }
}

// Représente un titre de section ("Compétences", "Projets" etc...)
@Composable
fun SectionTitle(title: String, modifier: Modifier = Modifier) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleLarge,
        modifier = modifier
    )
}

// Représente la ligne de compétences qui défile
@Composable
fun SkillsRow(skills: List<String>, modifier: Modifier = Modifier) {
    LazyRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(skills) { skill ->
            SkillCard(skill = skill)
        }
    }
}

// Représente UN projet, avec son bouton favori
@Composable
fun ProjectCard(
    project: Project,
    isFavorite: Boolean,
    onFavoriteClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        shape = MaterialTheme.shapes.medium,
        modifier = modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                // Étoile colorée si favori, grise sinon
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = if (isFavorite) "Favori" else null,
                    tint = if (isFavorite) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = project.title, style = MaterialTheme.typography.titleMedium)
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = project.description, style = MaterialTheme.typography.bodyMedium)
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Technologies : ${project.technologies.joinToString(", ")}",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = onFavoriteClick) {
                Text(
                    text = if (isFavorite) {
                        "Retirer des favoris"
                    } else {
                        "Ajouter aux favoris"
                    }
                )
            }
        }
    }
}

// Zone contact : garde son propre petit état (ouvert / fermé)
@Composable
fun ContactSection(
    email: String,
    location: String,
    isAvailable: Boolean,
    modifier: Modifier = Modifier
) {
    var showContact by rememberSaveable { mutableStateOf(false) }

    Card(
        shape = MaterialTheme.shapes.medium,
        modifier = modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Email,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "Contact", style = MaterialTheme.typography.titleMedium)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = { showContact = !showContact }) {
                Text(
                    text = if (showContact) {
                        "Masquer les informations de contact"
                    } else {
                        "Afficher les informations de contact"
                    }
                )
            }
            if (showContact) {
                Spacer(modifier = Modifier.height(12.dp))
                OutlinedTextField(
                    value = email,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Email") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = "Localisation : $location", style = MaterialTheme.typography.bodyMedium)
                Text(
                    text = if (isAvailable) "Disponible pour un stage" else "Pas disponible pour le moment",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}

// Représente le bouton d'action (le parent décide quoi faire au clic)
@Composable
fun ProfileActionButton(onClick: () -> Unit, modifier: Modifier = Modifier) {
    Button(
        onClick = onClick,
        shape = MaterialTheme.shapes.small,
        modifier = modifier.fillMaxWidth()
    ) {
        Icon(imageVector = Icons.Default.Email, contentDescription = null)
        Spacer(modifier = Modifier.width(8.dp))
        Text(text = "Me contacter", style = MaterialTheme.typography.labelLarge)
    }
}

// Représente UNE compétence (élément réutilisable de la liste)
@Composable
fun SkillCard(skill: String, modifier: Modifier = Modifier) {
    Card(
        shape = MaterialTheme.shapes.small,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer,
            contentColor = MaterialTheme.colorScheme.onSecondaryContainer
        ),
        modifier = modifier
    ) {
        Text(
            text = skill,
            style = MaterialTheme.typography.labelLarge,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp) // padding interne
        )
    }
}

// Représente l'avatar rond avec le badge par-dessus
@Composable
fun AvatarWithBadge(
    avatarRes: Int,
    isAvailable: Boolean,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier) {
        // Dessous : la photo
        Image(
            painter = painterResource(id = avatarRes),
            contentDescription = "Photo de profil",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(96.dp)
                .clip(CircleShape)
        )
        // Dessus : le badge, en bas à droite
        Surface(
            color = if (isAvailable) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error,
            contentColor = if (isAvailable) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onError,
            shape = CircleShape,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .size(28.dp)
        ) {
            Icon(
                imageVector = if (isAvailable) Icons.Default.Check else Icons.Default.Close,
                contentDescription = if (isAvailable) "Disponible" else "Indisponible",
                modifier = Modifier.padding(4.dp)
            )
        }
    }
}

@Composable
fun ProfileFullName(fullName: String, modifier: Modifier = Modifier) {
    Text(
        text = fullName,
        style = MaterialTheme.typography.headlineSmall,
        modifier = modifier
    )
}

@Composable
fun ProfileJob(job: String, modifier: Modifier = Modifier) {
    Text(
        text = job,
        style = MaterialTheme.typography.titleMedium,
        modifier = modifier
    )
}

@Composable
fun ProfileDescription(description: String, modifier: Modifier = Modifier) {
    Text(
        text = description,
        style = MaterialTheme.typography.bodyMedium,
        textAlign = TextAlign.Center,
        modifier = modifier
    )
}

// Preview 1 : recherche vide, tous les projets, aucun favori
@Preview(showBackground = true, name = "1 - Tous les projets (clair)", heightDp = 1400)
@Composable
fun ProfileAllProjectsPreview() {
    ExercicesComposeTheme(darkTheme = false) {
        Surface {
            ProfileScreen(
                profile = fakeProfiles[0],
                projects = fakeProfiles[0].projects,
                searchQuery = "",
                onSearchQueryChange = {},
                showOnlyFavorites = false,
                onToggleFavoriteFilter = {},
                favoriteProjectIds = emptyList(),
                onFavoriteClick = {}
            )
        }
    }
}

// Preview 2 : recherche active, filtre favoris activé, 2 favoris
@Preview(
    showBackground = true,
    name = "2 - Recherche + favoris (sombre)",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    heightDp = 1400
)
@Composable
fun ProfileFavoritesPreview() {
    ExercicesComposeTheme(darkTheme = true) {
        Surface {
            ProfileScreen(
                profile = fakeProfiles[0],
                projects = fakeProfiles[0].projects.take(2),
                searchQuery = "Kotlin",
                onSearchQueryChange = {},
                showOnlyFavorites = true,
                onToggleFavoriteFilter = {},
                favoriteProjectIds = listOf(1, 2),
                onFavoriteClick = {}
            )
        }
    }
}