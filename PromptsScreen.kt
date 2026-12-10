package com.pixprompt.free.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pixprompt.free.data.Prompt
import com.pixprompt.free.data.PromptLibrary
import com.pixprompt.free.ui.theme.NeonCyan
import com.pixprompt.free.ui.theme.NeonPink

@Composable
fun PromptsScreen(
    favorites: Set<String>,
    onToggleFavorite: (String) -> Unit,
    onCopy: (Prompt) -> Unit,
    onOpenEnhance: () -> Unit
) {
    var category by remember { mutableStateOf("All") }
    val prompts = remember(category) { PromptLibrary.byCategory(category) }
    val chips = remember { listOf("All") + PromptLibrary.categories }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            ScreenHeader(
                title = "PixPrompt",
                subtitle = "Ready AI photo prompts + free image enhance"
            )
        }
        item { InfoStrip() }
        item {
            Button(
                onClick = onOpenEnhance,
                modifier = Modifier.fillMaxWidth(),
                shape = androidx.compose.foundation.shape.RoundedCornerShape(50),
                colors = ButtonDefaults.buttonColors(
                    containerColor = NeonCyan,
                    contentColor = Color(0xFF04121A)
                )
            ) {
                Text(text = "Enhance a photo", fontSize = 14.sp)
            }
        }
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(chips) { chip ->
                    CategoryChip(
                        label = chip,
                        selected = chip == category,
                        onClick = { category = chip }
                    )
                }
            }
        }
        items(prompts, key = { it.id }) { prompt ->
            PromptCard(
                prompt = prompt,
                isFavorite = favorites.contains(prompt.id),
                onToggleFavorite = { onToggleFavorite(prompt.id) },
                onCopy = { onCopy(prompt) }
            )
        }
        item {
            Spacer(Modifier.height(8.dp))
            Text(
                text = "Tap a card to copy the prompt, then paste it in any AI image app. Favourites are saved on your phone.",
                color = NeonPink,
                fontSize = 12.sp,
                modifier = Modifier.padding(horizontal = 2.dp)
            )
        }
    }
}

@Composable
fun SearchScreen(
    favorites: Set<String>,
    onToggleFavorite: (String) -> Unit,
    onCopy: (Prompt) -> Unit
) {
    var query by remember { mutableStateOf("") }
    val results = remember(query) { PromptLibrary.search(query) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item { ScreenHeader(title = "Search", subtitle = "Try 'portrait', 'india', 'night' or 'food'") }
        item {
            androidx.compose.material3.OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = androidx.compose.foundation.shape.RoundedCornerShape(14.dp),
                label = { Text("Search prompts") }
            )
        }
        if (query.isBlank()) {
            item { EmptyState("Start typing", "Search by title, tag or category.") }
        } else if (results.isEmpty()) {
            item { EmptyState("Nothing found", "No prompt matches \"$query\". Try another word.") }
        } else {
            items(results, key = { it.id }) { prompt ->
                PromptCard(
                    prompt = prompt,
                    isFavorite = favorites.contains(prompt.id),
                    onToggleFavorite = { onToggleFavorite(prompt.id) },
                    onCopy = { onCopy(prompt) }
                )
            }
        }
    }
}

@Composable
fun FavoritesScreen(
    favorites: Set<String>,
    onToggleFavorite: (String) -> Unit,
    onCopy: (Prompt) -> Unit
) {
    val saved = remember(favorites) { PromptLibrary.all.filter { favorites.contains(it.id) } }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item { ScreenHeader(title = "Saved", subtitle = "Your favourite prompts, stored on this phone") }
        if (saved.isEmpty()) {
            item { EmptyState("No favourites yet", "Tap the heart on any prompt to save it here.") }
        } else {
            items(saved, key = { it.id }) { prompt ->
                PromptCard(
                    prompt = prompt,
                    isFavorite = true,
                    onToggleFavorite = { onToggleFavorite(prompt.id) },
                    onCopy = { onCopy(prompt) }
                )
            }
        }
    }
}
