package com.pixprompt.free.ui

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Create
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.sp
import com.pixprompt.free.data.FavoritesStore
import com.pixprompt.free.data.Prompt
import com.pixprompt.free.data.PromptLibrary
import com.pixprompt.free.ui.theme.NeonPink
import com.pixprompt.free.ui.theme.PurpleBg
import com.pixprompt.free.ui.theme.PurpleSurface
import com.pixprompt.free.ui.theme.TextMuted

private data class Tab(val label: String, val icon: ImageVector)

private val tabs = listOf(
    Tab("Prompts", Icons.Filled.Home),
    Tab("Search", Icons.Filled.Search),
    Tab("Enhance", Icons.Filled.Create),
    Tab("Saved", Icons.Filled.Favorite)
)

@Composable
fun PixPromptApp() {
    val context = LocalContext.current
    val store = remember { FavoritesStore(context) }
    var favorites by remember { mutableStateOf(store.load()) }
    var tab by remember { mutableStateOf(0) }

    val onToggleFavorite: (String) -> Unit = { id ->
        val next = if (favorites.contains(id)) favorites - id else favorites + id
        favorites = next
        store.save(next)
    }

    val onCopy: (Prompt) -> Unit = { prompt ->
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        clipboard.setPrimaryClip(ClipData.newPlainText("AI photo prompt", prompt.text))
        Toast.makeText(context, "Prompt copied. Paste it in any AI image app.", Toast.LENGTH_SHORT).show()
    }

    Scaffold(
        containerColor = PurpleBg,
        bottomBar = {
            NavigationBar(containerColor = PurpleSurface) {
                tabs.forEachIndexed { index, item ->
                    NavigationBarItem(
                        selected = tab == index,
                        onClick = { tab = index },
                        icon = { Icon(imageVector = item.icon, contentDescription = item.label) },
                        label = { Text(text = item.label, fontSize = 11.sp) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color.White,
                            selectedTextColor = NeonPink,
                            indicatorColor = NeonPink,
                            unselectedIconColor = TextMuted,
                            unselectedTextColor = TextMuted
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            when (tab) {
                0 -> PromptsScreen(
                    favorites = favorites,
                    onToggleFavorite = onToggleFavorite,
                    onCopy = onCopy,
                    onOpenEnhance = { tab = 2 }
                )
                1 -> SearchScreen(
                    favorites = favorites,
                    onToggleFavorite = onToggleFavorite,
                    onCopy = onCopy
                )
                2 -> EnhanceScreen()
                else -> FavoritesScreen(
                    favorites = favorites,
                    onToggleFavorite = onToggleFavorite,
                    onCopy = onCopy
                )
            }
        }
    }
}
