package com.example.componentkit.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp

enum class ChipStatus {
    Pending,
    Active,
    Done
}

@Composable
fun StatusChip(
    status: ChipStatus,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null
) {
    val targetContainerColor = when (status) {
        ChipStatus.Pending -> MaterialTheme.colorScheme.secondaryContainer
        ChipStatus.Active -> MaterialTheme.colorScheme.primaryContainer
        ChipStatus.Done -> MaterialTheme.colorScheme.tertiaryContainer
    }

    val targetContentColor = when (status) {
        ChipStatus.Pending -> MaterialTheme.colorScheme.onSecondaryContainer
        ChipStatus.Active -> MaterialTheme.colorScheme.onPrimaryContainer
        ChipStatus.Done -> MaterialTheme.colorScheme.onTertiaryContainer
    }

    val animatedContainerColor by animateColorAsState(
        targetValue = targetContainerColor,
        label = "ChipContainerColor"
    )
    val animatedContentColor by animateColorAsState(
        targetValue = targetContentColor,
        label = "ChipContentColor"
    )

    Surface(
        modifier = modifier
            .clip(CircleShape)
            .then(
                if (onClick != null) Modifier.clickable { onClick() } else Modifier
            ),
        shape = CircleShape,
        color = animatedContainerColor,
        contentColor = animatedContentColor
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                modifier = Modifier.size(8.dp),
                shape = CircleShape,
                color = animatedContentColor
            ) {}
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = status.name,
                style = MaterialTheme.typography.labelLarge
            )
        }
    }
}
