package com.example.componentkit

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.componentkit.ui.components.ChipStatus
import com.example.componentkit.ui.components.KitButton
import com.example.componentkit.ui.components.KitButtonStyle
import com.example.componentkit.ui.components.KitCard
import com.example.componentkit.ui.components.KitSearchBar
import com.example.componentkit.ui.components.KitTextField
import com.example.componentkit.ui.components.StatusChip
import com.example.componentkit.ui.theme.AppTheme

@Preview(name = "Light", showBackground = true)
@Preview(name = "Dark", uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
annotation class ThemePreviews

@ThemePreviews
@Composable
fun KitButtonPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                KitButton(
                    text = "Filled Button",
                    onClick = {},
                    style = KitButtonStyle.Filled,
                    leadingIcon = Icons.Default.Add
                )
                KitButton(
                    text = "Tonal Button",
                    onClick = {},
                    style = KitButtonStyle.Tonal,
                    leadingIcon = Icons.Default.Add
                )
                KitButton(
                    text = "Outlined Button",
                    onClick = {},
                    style = KitButtonStyle.Outlined,
                    leadingIcon = Icons.Default.Add
                )
            }
        }
    }
}

@ThemePreviews
@Composable
fun KitTextFieldPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                KitTextField(
                    value = "Juan Dela Cruz",
                    onValueChange = {},
                    label = "Normal State",
                    leadingIcon = Icons.Default.Person,
                    modifier = Modifier.fillMaxWidth()
                )
                KitTextField(
                    value = "This is a very long name that exceeds twenty characters",
                    onValueChange = {},
                    label = "Error State",
                    errorMessage = "Name cannot exceed 20 characters",
                    leadingIcon = Icons.Default.Person,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@ThemePreviews
@Composable
fun StatusChipPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatusChip(status = ChipStatus.Pending)
                StatusChip(status = ChipStatus.Active)
                StatusChip(status = ChipStatus.Done)
            }
        }
    }
}

@ThemePreviews
@Composable
fun KitCardPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                KitCard(
                    title = "Collapsed Card",
                    subtitle = "Click arrow or card to expand",
                    expanded = false,
                    onExpandedChange = {},
                    detailsContent = {
                        Text(
                            text = "Card details here.",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                )

                KitCard(
                    title = "Expanded Card",
                    subtitle = "Card details are currently visible",
                    expanded = true,
                    onExpandedChange = {},
                    trailingContent = {
                        StatusChip(status = ChipStatus.Active)
                    },
                    detailsContent = {
                        Text(
                            text = "Hello, Juan! This card reads only from MaterialTheme.",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                )
            }
        }
    }
}

@ThemePreviews
@Composable
fun KitSearchBarPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                KitSearchBar(
                    query = "",
                    onQueryChange = {},
                    onClearQuery = {},
                    placeholder = "Empty Search Bar",
                    modifier = Modifier.fillMaxWidth()
                )
                KitSearchBar(
                    query = "Material 3 Component",
                    onQueryChange = {},
                    onClearQuery = {},
                    placeholder = "Search...",
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Preview(name = "Showcase Light Mode", showBackground = true, heightDp = 800)
@Composable
fun ShowcaseLightModePreview() {
    AppTheme(darkTheme = false, dynamicColor = false) {
        com.example.componentkit.ui.showcase.ComponentShowcaseScreen(
            dynamicColor = false,
            onDynamicColorChange = {},
            initialName = "Juan",
            initialStatus = ChipStatus.Active,
            initialCardExpanded = false
        )
    }
}

@Preview(name = "Showcase Dark Mode", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES, heightDp = 800)
@Composable
fun ShowcaseDarkModePreview() {
    AppTheme(darkTheme = true, dynamicColor = false) {
        com.example.componentkit.ui.showcase.ComponentShowcaseScreen(
            dynamicColor = true,
            onDynamicColorChange = {},
            initialName = "Juan",
            initialStatus = ChipStatus.Active,
            initialCardExpanded = false
        )
    }
}

@Preview(name = "Showcase Dynamic Color", showBackground = true, heightDp = 800)
@Composable
fun ShowcaseDynamicColorPreview() {
    AppTheme(darkTheme = false, dynamicColor = true) {
        com.example.componentkit.ui.showcase.ComponentShowcaseScreen(
            dynamicColor = true,
            onDynamicColorChange = {},
            initialName = "Juan",
            initialStatus = ChipStatus.Active,
            initialCardExpanded = false
        )
    }
}

@Preview(name = "Showcase Card Expanded", showBackground = true, heightDp = 800)
@Composable
fun ShowcaseCardExpandedPreview() {
    AppTheme(darkTheme = false, dynamicColor = false) {
        com.example.componentkit.ui.showcase.ComponentShowcaseScreen(
            dynamicColor = false,
            onDynamicColorChange = {},
            initialName = "Juan",
            initialStatus = ChipStatus.Active,
            initialCardExpanded = true
        )
    }
}
