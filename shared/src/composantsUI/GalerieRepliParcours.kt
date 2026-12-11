package composantsUI

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.toComposeImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
import org.jetbrains.skia.Image as SkiaImage
import java.io.File

private fun chargerImageRepli(nom: String): ImageBitmap? {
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
fun GalerieRepliParcours(
    photos: List<String>,
    modifier: Modifier = Modifier
) {
    if (photos.isEmpty()) return
    val pagerState = rememberPagerState(pageCount = { photos.size })
    val scope = rememberCoroutineScope()
    val shape = RoundedCornerShape(10.dp)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(155.dp)
            .clip(shape)
            .background(Color(0xFF0F172A))
            .border(BorderStroke(1.dp, Color(0xFFD8E2E8)), shape = shape)
    ) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize()
        ) { index ->
            val nomPhoto = photos[index]
            val bitmap = remember(nomPhoto) { chargerImageRepli(nomPhoto) }

            if (bitmap != null) {
                Image(
                    bitmap = bitmap,
                    contentDescription = nomPhoto,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 28.dp, vertical = 6.dp)
                )
            } else {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "$nomPhoto (fichier non trouvé)",
                        fontSize = 11.sp,
                        color = Color.White
                    )
                }
            }
        }

        // Badge compteur en haut à droite
        if (photos.size > 1) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(8.dp)
                    .clip(RoundedCornerShape(50))
                    .background(Color.Black.copy(alpha = 0.55f))
                    .padding(horizontal = 8.dp, vertical = 3.dp)
            ) {
                Text(
                    text = "${pagerState.currentPage + 1} / ${photos.size}",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White
                )
            }

            // Bouton Précédent
            Box(
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .padding(start = 8.dp)
                    .size(28.dp)
                    .clip(CircleShape)
                    .background(Color.Black.copy(alpha = 0.5f))
                    .clickable(enabled = pagerState.currentPage > 0) {
                        scope.launch {
                            pagerState.animateScrollToPage(pagerState.currentPage - 1)
                        }
                    },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "‹",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (pagerState.currentPage > 0) Color.White else Color.White.copy(alpha = 0.3f)
                )
            }

            // Bouton Suivant
            Box(
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .padding(end = 8.dp)
                    .size(28.dp)
                    .clip(CircleShape)
                    .background(Color.Black.copy(alpha = 0.5f))
                    .clickable(enabled = pagerState.currentPage < photos.lastIndex) {
                        scope.launch {
                            pagerState.animateScrollToPage(pagerState.currentPage + 1)
                        }
                    },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "›",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (pagerState.currentPage < photos.lastIndex) Color.White else Color.White.copy(alpha = 0.3f)
                )
            }
        }

        // Indicateurs de page en bas
        if (photos.size > 1) {
            Row(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 7.dp)
                    .clip(RoundedCornerShape(50))
                    .background(Color.Black.copy(alpha = 0.35f))
                    .padding(horizontal = 7.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(5.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                repeat(
                    photos.size
                ) { i ->
                    val actif = pagerState.currentPage == i
                    Box(
                        modifier = Modifier
                            .size(if (actif) 7.dp else 6.dp)
                            .clip(CircleShape)
                            .background(
                                if (actif) Color.BleuIroise
                                else Color.White.copy(alpha = 0.45f)
                            )
                    )
                }
            }
        }
    }
}