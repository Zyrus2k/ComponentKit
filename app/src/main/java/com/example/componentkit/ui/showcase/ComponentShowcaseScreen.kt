package com.example.componentkit.ui.showcase

import android.os.Build
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.componentkit.ui.components.ChipStatus
import com.example.componentkit.ui.components.KitButton
import com.example.componentkit.ui.components.KitButtonStyle
import com.example.componentkit.ui.components.KitCard
import com.example.componentkit.ui.components.KitSearchBar
import com.example.componentkit.ui.components.KitTextField
import com.example.componentkit.ui.components.StatusChip

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComponentShowcaseScreen(
    dynamicColor: Boolean,
    onDynamicColorChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    initialName: String = "",
    initialStatus: ChipStatus = ChipStatus.Pending,
    initialCardExpanded: Boolean = true,
    initialSearchQuery: String = ""
) {
    var name by rememberSaveable { mutableStateOf(initialName) }
    var currentStatus by rememberSaveable { mutableStateOf(initialStatus) }
    var isCardExpanded by rememberSaveable { mutableStateOf(initialCardExpanded) }
    var searchQuery by rememberSaveable { mutableStateOf(initialSearchQuery) }

    val isDynamicColorSupported = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S
    val displayName = if (name.isNotBlank()) name else "student"

    val errorMessage = if (name.length > 20) {
        "Name cannot exceed 20 characters"
    } else null

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Component Kit",
                        style = MaterialTheme.typography.headlineMedium
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainer,
                    titleContentColor = MaterialTheme.colorScheme.onSurface
                )
            )
        },
        modifier = modifier
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Part B: Dynamic Color Switch Section
            ElevatedCard(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.elevatedCardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Dynamic Color",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = if (isDynamicColorSupported) {
                                    if (dynamicColor) "Using Android 12+ Wallpaper Theme" else "Using Custom Brand Theme"
                                } else {
                                    "Unavailable (Requires Android 12+ / API 31)"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f)
                            )
                        }
                        Switch(
                            checked = dynamicColor && isDynamicColorSupported,
                            onCheckedChange = onDynamicColorChange,
                            enabled = isDynamicColorSupported
                        )
                    }
                }
            }

            HorizontalDivider()

            // Part C Component 2: KitTextField
            Text(
                text = "User Input",
                style = MaterialTheme.typography.titleMedium
            )
            KitTextField(
                value = name,
                onValueChange = { name = it },
                label = "Your name",
                errorMessage = errorMessage,
                leadingIcon = Icons.Default.Person,
                modifier = Modifier.fillMaxWidth()
            )

            HorizontalDivider()

            // Part C Component 3 & Action Buttons: Status Chip & Controls
            Text(
                text = "Status Management",
                style = MaterialTheme.typography.titleMedium
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Current Status:",
                    style = MaterialTheme.typography.bodyMedium
                )
                StatusChip(
                    status = currentStatus,
                    onClick = {
                        currentStatus = when (currentStatus) {
                            ChipStatus.Pending -> ChipStatus.Active
                            ChipStatus.Active -> ChipStatus.Done
                            ChipStatus.Done -> ChipStatus.Pending
                        }
                    }
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                KitButton(
                    text = "Next status",
                    onClick = {
                        currentStatus = when (currentStatus) {
                            ChipStatus.Pending -> ChipStatus.Active
                            ChipStatus.Active -> ChipStatus.Done
                            ChipStatus.Done -> ChipStatus.Pending
                        }
                    },
                    style = KitButtonStyle.Filled,
                    leadingIcon = Icons.Default.SkipNext,
                    modifier = Modifier.weight(1f)
                )

                KitButton(
                    text = "Reset",
                    onClick = {
                        currentStatus = ChipStatus.Pending
                    },
                    style = KitButtonStyle.Outlined,
                    leadingIcon = Icons.Default.Refresh,
                    modifier = Modifier.weight(1f)
                )
            }

            HorizontalDivider()

            // Extension Component: KitSearchBar
            Text(
                text = "Extension Component",
                style = MaterialTheme.typography.titleMedium
            )
            KitSearchBar(
                query = searchQuery,
                onQueryChange = { searchQuery = it },
                onClearQuery = { searchQuery = "" },
                placeholder = "Search components...",
                modifier = Modifier.fillMaxWidth()
            )

            HorizontalDivider()

            // Part C Component 4 & Part D: Expandable KitCard
            Text(
                text = "Expandable Card Showcase",
                style = MaterialTheme.typography.titleMedium
            )
            KitCard(
                title = "Greeting Card",
                subtitle = "Tap to expand/collapse details",
                expanded = isCardExpanded,
                onExpandedChange = { isCardExpanded = it },
                trailingContent = {
                    StatusChip(status = currentStatus)
                },
                detailsContent = {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "Hello, $displayName! This card reads only from MaterialTheme.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Card features smooth expand/collapse animations with rotated arrow icon and custom state preservation across device configuration changes.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                        )
                    }
                }
            )

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
