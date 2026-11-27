# Profil développeur interactif

## Description
Ce projet fait évoluer ma fiche « Profil développeur » (devoirs 03 et 08) en un petit portfolio interactif.

L'utilisateur peut maintenant :
- **rechercher un projet** par son titre ou par une technologie (ex. « Compose », « Kotlin ») ;
- **ajouter ou retirer un projet des favoris** (l'étoile se colore et le bouton change de texte) ;
- **afficher uniquement les projets favoris**, ou tous les projets ;
- voir **le nombre de projets affichés**, qui change avec la recherche et le filtre ;
- **afficher ou masquer les informations de contact** (email, localisation, disponibilité).

Les données restent locales (`fakeProfiles`).

## États gérés par l'application
| État | Où il est géré | Type |
|---|---|---|
| Texte de recherche | `ProfileViewModel` → `ProfileUiState.searchQuery` | `String` |
| Filtre « favoris uniquement » | `ProfileViewModel` → `ProfileUiState.showOnlyFavorites` | `Boolean` |
| Projets favoris | `ProfileViewModel` → `ProfileUiState.favoriteProjectIds` | `List<Int>` |
| Liste des projets affichés | `ProfileViewModel` → `ProfileUiState.projects` | `List<Project>` |
| Zone contact ouverte ou fermée | `ContactSection` (état local) | `Boolean` |

## État local
**Quel état avez-vous conservé directement dans un composable et pourquoi ?**

J'ai gardé `showContact` dans le composable `ContactSection` :

```kotlin
var showContact by rememberSaveable { mutableStateOf(false) }
```

Cet état sert seulement à afficher ou masquer les informations de contact. Il ne concerne que cette petite zone : ni le reste de l'écran ni le ViewModel n'ont besoin de le connaître. Ce n'est donc pas la peine de le mettre dans le ViewModel.
J'utilise `rememberSaveable` pour que la zone reste ouverte si on tourne le téléphone.

## State Hoisting
**Pourquoi votre composable d'écran principal peut-il être considéré comme stateless ?**

`ProfileScreen` ne stocke aucun état principal. Il reçoit tout en paramètres :
- les **valeurs** : `profile`, `projects`, `searchQuery`, `showOnlyFavorites`, `favoriteProjectIds` ;
- les **actions**, sous forme de callbacks : `onSearchQueryChange`, `onToggleFavoriteFilter`, `onFavoriteClick`.

Quand l'utilisateur tape une recherche ou clique sur un favori, l'écran ne modifie rien lui-même : il appelle le callback, et c'est le ViewModel qui décide.
La preuve : mes deux previews utilisent `ProfileScreen` directement, sans ViewModel, en lui donnant des valeurs écrites à la main.

## ViewModel
**Quel est le rôle de votre ViewModel dans cette application ?**

`ProfileViewModel` garde l'état principal de l'écran et contient les actions de l'utilisateur :
- `onSearchQueryChange(newValue)` : met à jour la recherche ;
- `onToggleFavoriteFilter()` : active ou désactive le filtre favoris ;
- `onFavoriteClick(projectId)` : ajoute ou retire un projet des favoris.

Après chaque action, il recalcule la liste des projets à afficher avec `filterProjects(...)`. L'écran reçoit donc une liste déjà prête.
Le ViewModel ne dépend d'aucun composant Compose : il ne contient que des données et des fonctions.

## StateFlow
**Comment l'interface est-elle informée lorsqu'un état change ?**

Dans le ViewModel, l'état est rangé dans un `MutableStateFlow` **privé** (`_uiState`) : seul le ViewModel peut le modifier.
Il expose une version **publique en lecture seule** (`uiState`, un `StateFlow`) grâce à `asStateFlow()`.

Dans `ProfileContainer`, j'écris :

```kotlin
val uiState by viewModel.uiState.collectAsState()
```

`collectAsState()` observe le StateFlow. Quand le ViewModel publie un nouvel état avec `_uiState.update { ... }`, Compose est prévenu et redessine l'écran avec les nouvelles valeurs.

Le trajet complet :
```
Écran ──(callback)──▶ ViewModel ──(met à jour _uiState)──▶ StateFlow publie
  ▲                                                              │
  └──────────── ProfileContainer (collectAsState) ◀──────────────┘
```

## Organisation du code
| Élément | Rôle |
|---|---|
| `data/Profile.kt` | Les data class `Profile` et `Project` (avec `id` et `technologies`) |
| `data/ProfileData.kt` | Les faux profils locaux (`fakeProfiles`) |
| `ui/viewmodel/ProfileUiState.kt` | Regroupe l'état principal de l'écran |
| `ui/viewmodel/ProfileViewModel.kt` | Gère l'état et les actions, publie l'état avec StateFlow |
| `ui/screens/ProfileContainer.kt` | Récupère le ViewModel, collecte l'état, le transmet à l'écran avec les callbacks |
| `ui/screens/ProfileScreen.kt` | `ProfileScreen` (stateless) et les composables réutilisables : `ProfileHeader`, `AvatarWithBadge`, `SkillsRow`, `SkillCard`, `ProjectCard`, `ContactSection`, `ProfileActionButton` |
| `ui/theme/` | Thème Material 3 (couleurs claires et sombres, typographie, formes) |
| `MainActivity.kt` | Affiche `ProfileContainer` dans le thème |

### Previews
- **Preview 1** (clair) : recherche vide, tous les projets affichés, aucun favori.
- **Preview 2** (sombre) : recherche « Kotlin », filtre favoris activé, 2 projets favoris.

## Capture d'écran
![Capture de l'application](capture_app.png)

![Application dans l'émulateur](capture_emulateur.png)
