package com.pixprompt.free.ui

import android.Manifest
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.net.Uri
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.pixprompt.free.ui.theme.NeonCyan
import com.pixprompt.free.ui.theme.NeonPink
import com.pixprompt.free.ui.theme.PurpleCard
import com.pixprompt.free.ui.theme.TextMuted
import com.pixprompt.free.util.ImageEnhancer
import com.pixprompt.free.util.ImageLoader
import com.pixprompt.free.util.MediaSaver
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun EnhanceScreen() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var bitmap by remember { mutableStateOf<Bitmap?>(null) }
    var brightness by remember { mutableFloatStateOf(0f) }
    var contrast by remember { mutableFloatStateOf(1f) }
    var saturation by remember { mutableFloatStateOf(1f) }
    var warmth by remember { mutableFloatStateOf(0f) }
    var sharpen by remember { mutableStateOf(false) }
    var busy by remember { mutableStateOf(false) }
    var status by remember { mutableStateOf("") }

    val picker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        if (uri != null) {
            busy = true
            status = ""
            scope.launch {
                val loaded = withContext(Dispatchers.IO) { ImageLoader.load(context, uri) }
                bitmap = loaded
                busy = false
                if (loaded == null) {
                    status = "Yeh image khul nahi payi. Dusri photo try karein."
                } else {
                    brightness = 0f
                    contrast = 1f
                    saturation = 1f
                    warmth = 0f
                }
            }
        }
    }

    val doSave: () -> Unit = {
        val source = bitmap
        if (source == null) {
            status = "Pehle ek photo chunein."
        } else {
            busy = true
            status = "Saving..."
            scope.launch {
                val saved = withContext(Dispatchers.IO) {
                    val enhanced = ImageEnhancer.enhance(
                        source = source,
                        brightness = brightness,
                        contrast = contrast,
                        saturation = saturation,
                        warmth = warmth,
                        sharpen = sharpen
                    )
                    MediaSaver.saveToGallery(context, enhanced)
                }
                busy = false
                status = if (saved != null) {
                    "Saved in gallery: Pictures/PixPrompt"
                } else {
                    "Save nahi hua. Storage permission check karein."
                }
            }
        }
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) doSave() else status = "Android 9 aur neeche save karne ke liye storage permission chahiye."
    }

    fun requestSave() {
        val needsPermission = Build.VERSION.SDK_INT < Build.VERSION_CODES.Q &&
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.WRITE_EXTERNAL_STORAGE
            ) != PackageManager.PERMISSION_GRANTED
        if (needsPermission) {
            permissionLauncher.launch(Manifest.permission.WRITE_EXTERNAL_STORAGE)
        } else {
            doSave()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        ScreenHeader(
            title = "Image Enhance",
            subtitle = "Free, on-device editing. No watermark, no ads."
        )
        Spacer(Modifier.height(12.dp))

        val current = bitmap
        if (current == null) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .background(PurpleCard),
                contentAlignment = Alignment.Center
            ) {
                if (busy) {
                    CircularProgressIndicator(color = NeonPink)
                } else {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = "No photo selected", color = Color.White, fontSize = 15.sp)
                        Spacer(Modifier.height(4.dp))
                        Text(text = "JPEG or PNG from your gallery", color = TextMuted, fontSize = 12.sp)
                    }
                }
            }
        } else {
            Image(
                bitmap = current.asImageBitmap(),
                contentDescription = "Photo preview",
                contentScale = ContentScale.Fit,
                colorFilter = ColorFilter.colorMatrix(
                    previewMatrix(brightness, contrast, saturation, warmth)
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 340.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .background(PurpleCard)
            )
        }

        Spacer(Modifier.height(14.dp))

        Button(
            onClick = { picker.launch("image/*") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(50),
            colors = ButtonDefaults.buttonColors(containerColor = NeonCyan, contentColor = Color(0xFF04121A))
        ) {
            Text(text = if (current == null) "Choose photo" else "Choose another photo", fontSize = 14.sp)
        }

        Spacer(Modifier.height(18.dp))

        SliderRow("Brightness", brightness, -1f, 1f) { brightness = it }
        SliderRow("Contrast", contrast, 0.5f, 2f) { contrast = it }
        SliderRow("Saturation", saturation, 0f, 2f) { saturation = it }
        SliderRow("Warmth", warmth, -1f, 1f) { warmth = it }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(text = "Sharpen details", color = Color.White, fontSize = 14.sp)
                Text(text = "Extra processing, thoda slow ho sakta hai", color = TextMuted, fontSize = 11.sp)
            }
            Switch(checked = sharpen, onCheckedChange = { sharpen = it })
        }

        Spacer(Modifier.height(10.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            OutlinedButton(
                onClick = {
                    brightness = 0f
                    contrast = 1f
                    saturation = 1f
                    warmth = 0f
                    sharpen = false
                },
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(50)
            ) {
                Text(text = "Reset", fontSize = 13.sp)
            }
            OutlinedButton(
                onClick = {
                    brightness = 0.08f
                    contrast = 1.15f
                    saturation = 1.2f
                    warmth = 0.06f
                },
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(50)
            ) {
                Text(text = "Auto enhance", fontSize = 13.sp)
            }
        }

        Spacer(Modifier.height(12.dp))

        Button(
            onClick = { requestSave() },
            enabled = current != null && !busy,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(50),
            colors = ButtonDefaults.buttonColors(containerColor = NeonPink, contentColor = Color.White)
        ) {
            Text(text = if (busy) "Please wait..." else "Save to gallery", fontSize = 14.sp)
        }

        if (status.isNotEmpty()) {
            Spacer(Modifier.height(10.dp))
            Text(text = status, color = NeonCyan, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
        }

        Spacer(Modifier.height(24.dp))
    }
}

@Composable
private fun SliderRow(
    label: String,
    value: Float,
    min: Float,
    max: Float,
    onChange: (Float) -> Unit
) {
    Column(modifier = Modifier.padding(vertical = 2.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = label, color = Color.White, fontSize = 14.sp)
            Text(text = String.format("%.2f", value), color = TextMuted, fontSize = 12.sp)
        }
        Slider(value = value, onValueChange = onChange, valueRange = min..max)
    }
}

/** GPU cheap live preview that matches what ImageEnhancer will render on save. */
private fun previewMatrix(
    brightness: Float,
    contrast: Float,
    saturation: Float,
    warmth: Float
): ColorMatrix {
    val offset = 128f * (1f - contrast) + brightness * 255f
    val warm = warmth * 40f

    val base = ColorMatrix(
        floatArrayOf(
            contrast, 0f, 0f, 0f, offset + warm,
            0f, contrast, 0f, 0f, offset,
            0f, 0f, contrast, 0f, offset - warm,
            0f, 0f, 0f, 1f, 0f
        )
    )
    val saturationMatrix = ColorMatrix().apply { setToSaturation(saturation) }
    base.timesAssign(saturationMatrix)
    return base
}
