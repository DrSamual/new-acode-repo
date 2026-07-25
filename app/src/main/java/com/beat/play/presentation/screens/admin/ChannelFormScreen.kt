package com.beat.play.presentation.screens.admin

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.beat.play.data.model.Channel
import com.beat.play.presentation.components.BeatPlayTopBar
import com.beat.play.presentation.theme.*
import com.beat.play.utils.Constants
import coil.compose.AsyncImage

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChannelFormScreen(
    channelId: String? = null,
    onSaveComplete: () -> Unit,
    onBackClick: () -> Unit,
    viewModel: ChannelFormViewModel = hiltViewModel()
) {
    val isEdit = channelId != null
    val channel by viewModel.channel.collectAsState()
    val categories by viewModel.categories.collectAsState()
    val isSaving by viewModel.isSaving.collectAsState()
    val saveSuccess by viewModel.saveSuccess.collectAsState()

    var name by remember { mutableStateOf("") }
    var logo by remember { mutableStateOf("") }
    var streamUrl by remember { mutableStateOf("") }
    var categoryId by remember { mutableStateOf("") }
    var language by remember { mutableStateOf("") }
    var isActive by remember { mutableStateOf(true) }
    var isPremium by remember { mutableStateOf(false) }
    var order by remember { mutableStateOf("0") }

    LaunchedEffect(channelId) {
        if (channelId != null) {
            viewModel.loadChannel(channelId)
        }
    }

    LaunchedEffect(channel) {
        channel?.let {
            name = it.name
            logo = it.logo
            streamUrl = it.streamUrl
            categoryId = it.categoryId
            language = it.language
            isActive = it.isActive
            isPremium = it.isPremium
            order = it.order.toString()
        }
    }

    LaunchedEffect(saveSuccess) {
        if (saveSuccess) {
            onSaveComplete()
        }
    }

    Scaffold(
        topBar = {
            BeatPlayTopBar(
                title = if (isEdit) "Edit Channel" else "Add Channel",
                onBackClick = onBackClick
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundDark)
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (logo.isNotEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(BackgroundElevated),
                    contentAlignment = Alignment.Center
                ) {
                    AsyncImage(
                        model = logo,
                        contentDescription = "Logo Preview",
                        modifier = Modifier.size(80.dp)
                    )
                }
            }

            FormTextField(
                value = name,
                onValueChange = { name = it },
                label = "Channel Name",
                icon = Icons.Filled.LiveTv
            )

            FormTextField(
                value = streamUrl,
                onValueChange = { streamUrl = it },
                label = "Stream URL (M3U8)",
                icon = Icons.Filled.Link,
                keyboardType = KeyboardType.Uri
            )

            FormTextField(
                value = logo,
                onValueChange = { logo = it },
                label = "Logo URL",
                icon = Icons.Filled.Image,
                keyboardType = KeyboardType.Uri
            )

            var categoryExpanded by remember { mutableStateOf(false) }
            ExposedDropdownMenuBox(
                expanded = categoryExpanded,
                onExpandedChange = { categoryExpanded = it }
            ) {
                OutlinedTextField(
                    value = categories.find { it.id == categoryId }?.name ?: "Select Category",
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Category", color = TextTertiary) },
                    leadingIcon = { Icon(Icons.Filled.Category, null) },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = categoryExpanded) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = BackgroundElevated,
                        unfocusedContainerColor = BackgroundElevated,
                        focusedBorderColor = PrimaryOrange,
                        unfocusedBorderColor = TextDisabled,
                        focusedTextColor = TextPrimary,
                        unfocusedTextColor = TextPrimary,
                        focusedLabelColor = PrimaryOrange,
                        unfocusedLabelColor = TextTertiary
                    )
                )
                ExposedDropdownMenu(
                    expanded = categoryExpanded,
                    onDismissRequest = { categoryExpanded = false }
                ) {
                    categories.forEach { category ->
                        DropdownMenuItem(
                            text = { Text(category.name, color = TextPrimary) },
                            onClick = {
                                categoryId = category.id
                                categoryExpanded = false
                            }
                        )
                    }
                }
            }

            var languageExpanded by remember { mutableStateOf(false) }
            ExposedDropdownMenuBox(
                expanded = languageExpanded,
                onExpandedChange = { languageExpanded = it }
            ) {
                OutlinedTextField(
                    value = language.ifEmpty { "Select Language" },
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Language", color = TextTertiary) },
                    leadingIcon = { Icon(Icons.Filled.Language, null) },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = languageExpanded) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = BackgroundElevated,
                        unfocusedContainerColor = BackgroundElevated,
                        focusedBorderColor = PrimaryOrange,
                        unfocusedBorderColor = TextDisabled,
                        focusedTextColor = TextPrimary,
                        unfocusedTextColor = TextPrimary,
                        focusedLabelColor = PrimaryOrange,
                        unfocusedLabelColor = TextTertiary
                    )
                )
                ExposedDropdownMenu(
                    expanded = languageExpanded,
                    onDismissRequest = { languageExpanded = false }
                ) {
                    Constants.DEFAULT_LANGUAGES.forEach { lang ->
                        DropdownMenuItem(
                            text = { Text(lang, color = TextPrimary) },
                            onClick = {
                                language = lang
                                languageExpanded = false
                            }
                        )
                    }
                }
            }

            FormTextField(
                value = order,
                onValueChange = { order = it.filter { c -> c.isDigit() } },
                label = "Display Order",
                icon = Icons.Filled.FormatListNumbered,
                keyboardType = KeyboardType.Number
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Switch(
                        checked = isActive,
                        onCheckedChange = { isActive = it },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = Success,
                            checkedTrackColor = Success.copy(alpha = 0.5f)
                        )
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Active", color = TextPrimary)
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Switch(
                        checked = isPremium,
                        onCheckedChange = { isPremium = it },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = AccentPurple,
                            checkedTrackColor = AccentPurple.copy(alpha = 0.5f)
                        )
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Premium", color = TextPrimary)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    val newChannel = Channel(
                        id = channelId ?: "",
                        name = name,
                        logo = logo,
                        streamUrl = streamUrl,
                        categoryId = categoryId,
                        categoryName = categories.find { it.id == categoryId }?.name ?: "",
                        language = language,
                        isActive = isActive,
                        isPremium = isPremium,
                        order = order.toIntOrNull() ?: 0
                    )
                    if (isEdit) {
                        viewModel.updateChannel(newChannel)
                    } else {
                        viewModel.addChannel(newChannel)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = PrimaryOrange
                ),
                enabled = name.isNotBlank() && streamUrl.isNotBlank() && !isSaving
            ) {
                if (isSaving) {
                    CircularProgressIndicator(
                        color = TextPrimary,
                        modifier = Modifier.size(24.dp)
                    )
                } else {
                    Icon(Icons.Filled.Save, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (isEdit) "Update Channel" else "Add Channel",
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    keyboardType: KeyboardType = KeyboardType.Text
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label, color = TextTertiary) },
        leadingIcon = { Icon(icon, null) },
        modifier = Modifier.fillMaxWidth(),
        keyboardOptions = KeyboardOptions(
            keyboardType = keyboardType,
            imeAction = ImeAction.Next
        ),
        singleLine = true,
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = BackgroundElevated,
            unfocusedContainerColor = BackgroundElevated,
            focusedBorderColor = PrimaryOrange,
            unfocusedBorderColor = TextDisabled,
            focusedTextColor = TextPrimary,
            unfocusedTextColor = TextPrimary,
            focusedLabelColor = PrimaryOrange,
            unfocusedLabelColor = TextTertiary
        )
    )
}
