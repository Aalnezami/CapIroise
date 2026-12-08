package composantsUI

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.toComposeImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.skia.Image as SkiaImage
import java.io.File
import androidx.compose.foundation.interaction.collectIsDraggedAsState
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import kotlinx.coroutines.delay

private fun chargerImageLocale(nom: String): ImageBitmap? {
    // Cherche le fichier (.jpg, .png, .webp) dans les dossiers possibles du projet
    val extensions = listOf("jpg", "jpeg", "png", "webp")
    val dossiers = listOf(
        "shared/src/images",
        "shared/composeResources/drawable",
        "shared/composeResources",
        "images"
    )

    for (dossier in dossiers) {
        for (ext in extensions) {
            val f = File("$dossier/$nom.$ext")
            if (f.exists() && f.isFile) {
                return runCatching {
                    SkiaImage.makeFromEncoded(f.readBytes()).toComposeImageBitmap()
                }.getOrNull()
            }
        }
    }
    return null
}

@Composable
fun GalerieParcours(
    photos: List<String>,
    modifier: Modifier = Modifier
) {
    if (photos.isEmpty()) return
    val pagerState = rememberPagerState(pageCount = { photos.size })
    val isDragged by pagerState.interactionSource.collectIsDraggedAsState()

    LaunchedEffect(photos.size, isDragged) {
        if (photos.size > 1 && !isDragged) {
            while (true) {
                delay(4000L)
                val nextPage = (pagerState.currentPage + 1) % photos.size
                pagerState.animateScrollToPage(nextPage)
            }
        }
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(120.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(Color(0xFFE2E8F0))
    ) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize()
        ) { index ->
            val nomPhoto = photos[index]
            val bitmap = remember(nomPhoto) { chargerImageLocale(nomPhoto) }

            if (bitmap != null) {
                Image(
                    bitmap = bitmap,
                    contentDescription = nomPhoto,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            } else {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "$nomPhoto (fichier non trouvé)",
                        fontSize = 11.sp,
                        color = Color.Black
                    )
                }
            }
        }

        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            repeat(photos.size) { i ->
                Box(
                    modifier = Modifier
                        .size(7.dp)
                        .clip(RoundedCornerShape(50))
                        .background(
                            if (pagerState.currentPage == i) Color.White
                            else Color.White.copy(alpha = 0.45f)
                        )
                )
            }
        }
    }
}