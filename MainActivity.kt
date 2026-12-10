package com.pixprompt.free

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.pixprompt.free.ui.PixPromptApp
import com.pixprompt.free.ui.theme.PixPromptTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PixPromptTheme {
                PixPromptApp()
            }
        }
    }
}
