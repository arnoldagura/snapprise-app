package com.snapprise.presentation.camera

import android.net.Uri
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import com.snapprise.core.ui.components.SnappriseButton
import com.snapprise.core.ui.components.SnappriseOutlinedButton

@Composable
fun PhotoPreviewScreen(
    photos: List<Uri>,
    currentIndex: Int,
    isStrip: Boolean,
    onSelectPhoto: (Int) -> Unit,
    onRetake: (Int) -> Unit,
    onRetakeAll: () -> Unit,
    onKeep: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        // Main preview
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight(),
            contentAlignment = Alignment.Center
        ) {
            if (photos.isNotEmpty() && currentIndex < photos.size) {
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(photos[currentIndex])
                        .build(),
                    contentDescription = "Preview photo ${currentIndex + 1}",
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(16.dp)),
                    contentScale = ContentScale.Fit
                )
            }
        }

        Spacer(modifier = Modifier.width(24.dp))

        // Right panel: thumbnails + actions
        Column(
            modifier = Modifier
                .width(200.dp)
                .fillMaxHeight(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            if (isStrip && photos.size > 1) {
                Text(
                    text = "${photos.size} photos",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Thumbnail strip
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    itemsIndexed(photos) { index, uri ->
                        val isSelected = index == currentIndex
                        Surface(
                            onClick = { onSelectPhoto(index) },
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier
                                .size(60.dp)
                                .then(
                                    if (isSelected) {
                                        Modifier.border(
                                            2.dp,
                                            MaterialTheme.colorScheme.primary,
                                            RoundedCornerShape(8.dp)
                                        )
                                    } else {
                                        Modifier
                                    }
                                )
                        ) {
                            AsyncImage(
                                model = uri,
                                contentDescription = "Photo ${index + 1}",
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clip(RoundedCornerShape(8.dp)),
                                contentScale = ContentScale.Crop
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))
            }

            Text(
                text = "Happy with your photo?",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(24.dp))

            SnappriseButton(
                text = "Keep",
                onClick = onKeep,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            SnappriseOutlinedButton(
                text = "Retake This",
                onClick = { onRetake(currentIndex) },
                modifier = Modifier.fillMaxWidth()
            )

            if (isStrip) {
                Spacer(modifier = Modifier.height(12.dp))

                SnappriseOutlinedButton(
                    text = "Retake All",
                    onClick = onRetakeAll,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}
