package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Mail
import androidx.compose.material.icons.filled.PauseCircle
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.VolumeOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.eradicator.SocialPlatform
import com.example.ui.components.EradicatorWebView
import com.example.ui.theme.EradicatorAmber
import com.example.ui.theme.EradicatorCoral
import com.example.ui.theme.EradicatorCyan
import com.example.ui.theme.EradicatorEmerald
import com.example.ui.theme.ObsidianBorder
import com.example.ui.theme.ObsidianDark
import com.example.ui.theme.ObsidianSurface
import com.example.ui.theme.ObsidianSurfaceVariant
import com.example.ui.theme.TextPrimaryDark
import com.example.ui.theme.TextSecondaryDark
import com.example.ui.viewmodel.EradicatorViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: EradicatorViewModel,
    modifier: Modifier = Modifier
) {
    val currentPlatform by viewModel.currentPlatform.collectAsState()
    val isEradicatorActive by viewModel.isEradicatorActive.collectAsState()
    val currentQuote by viewModel.currentQuote.collectAsState()
    val currentUrl by viewModel.currentUrl.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val isSearchDialogOpen by viewModel.isSearchDialogOpen.collectAsState()

    var searchInputText by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(ObsidianDark)
    ) {
        // Top Header & Platform Selector
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = ObsidianSurface,
            shadowElevation = 4.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                // Top row: Logo, Status & Quote trigger
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(currentPlatform.brandColor.copy(alpha = 0.15f))
                                .border(1.dp, currentPlatform.brandColor.copy(alpha = 0.6f), RoundedCornerShape(12.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Shield,
                                contentDescription = "Shield",
                                tint = currentPlatform.brandColor,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = currentPlatform.displayName,
                                    color = TextPrimaryDark,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(6.dp))
                                        .background(if (isEradicatorActive) EradicatorEmerald.copy(alpha = 0.15f) else EradicatorCoral.copy(alpha = 0.15f))
                                        .border(0.5.dp, if (isEradicatorActive) EradicatorEmerald.copy(alpha = 0.4f) else EradicatorCoral.copy(alpha = 0.4f), RoundedCornerShape(6.dp))
                                        .padding(horizontal = 6.dp, vertical = 2.dp)
                                ) {
                                    Text(
                                        text = if (isEradicatorActive) "Feed Eradicated" else "Tạm dừng",
                                        color = if (isEradicatorActive) EradicatorEmerald else EradicatorCoral,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                            }
                            Text(
                                text = "Deep Work Mode • Bảng tin đã bị triệt tiêu",
                                color = TextSecondaryDark,
                                fontSize = 11.sp,
                                maxLines = 1
                            )
                        }
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = { viewModel.refreshQuote() },
                            modifier = Modifier.size(36.dp).testTag("refresh_quote_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.AutoAwesome,
                                contentDescription = "Đổi câu nói mới",
                                tint = EradicatorAmber,
                                modifier = Modifier.size(20.dp)
                            )
                        }

                        IconButton(
                            onClick = { viewModel.toggleEradicator() },
                            modifier = Modifier.size(36.dp).testTag("toggle_eradicator_button")
                        ) {
                            Icon(
                                imageVector = if (isEradicatorActive) Icons.Default.Shield else Icons.Default.PauseCircle,
                                contentDescription = "Bật/Tắt chặn",
                                tint = if (isEradicatorActive) EradicatorEmerald else Color.Gray,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Platform Switcher Chips
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    SocialPlatform.entries.forEach { platform ->
                        val isSelected = platform == currentPlatform
                        FilterChip(
                            selected = isSelected,
                            onClick = { viewModel.setPlatform(platform) },
                            label = {
                                Text(
                                    text = platform.displayName,
                                    fontSize = 12.sp,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = platform.brandColor.copy(alpha = 0.25f),
                                selectedLabelColor = Color.White,
                                containerColor = ObsidianSurfaceVariant,
                                labelColor = TextSecondaryDark
                            ),
                            border = FilterChipDefaults.filterChipBorder(
                                enabled = true,
                                selected = isSelected,
                                borderColor = if (isSelected) platform.brandColor else ObsidianBorder,
                                selectedBorderColor = platform.brandColor
                            ),
                            modifier = Modifier.testTag("platform_chip_${platform.id}")
                        )
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))

                // Fast Search & Action Bar
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Search Bar Trigger
                    Row(
                        modifier = Modifier
                            .weight(1f)
                            .height(44.dp)
                            .clip(RoundedCornerShape(24.dp))
                            .background(ObsidianSurfaceVariant)
                            .border(1.dp, ObsidianBorder, RoundedCornerShape(24.dp))
                            .clickable {
                                searchInputText = ""
                                viewModel.setSearchDialogOpen(true)
                            }
                            .padding(horizontal = 14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Tìm kiếm",
                            tint = TextSecondaryDark,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "Tìm kiếm trên ${currentPlatform.displayName}...",
                            color = TextSecondaryDark,
                            fontSize = 13.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    // Quick Jump to Inbox
                    IconButton(
                        onClick = { viewModel.navigateToInbox() },
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(ObsidianSurfaceVariant)
                            .border(1.dp, ObsidianBorder, CircleShape)
                            .testTag("inbox_quick_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Mail,
                            contentDescription = "Hộp thư",
                            tint = TextPrimaryDark,
                            modifier = Modifier.size(18.dp)
                        )
                    }

                    // Quick Jump to Profile / Saved
                    IconButton(
                        onClick = { viewModel.navigateToProfile() },
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(ObsidianSurfaceVariant)
                            .border(1.dp, ObsidianBorder, CircleShape)
                            .testTag("profile_quick_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.AccountCircle,
                            contentDescription = "Cá nhân",
                            tint = TextPrimaryDark,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
        }

        // Loading indicator
        AnimatedVisibility(visible = isLoading) {
            LinearProgressIndicator(
                modifier = Modifier.fillMaxWidth(),
                color = EradicatorAmber,
                trackColor = ObsidianSurface
            )
        }

        // Main Web View with injected Eradicator Engine
        Box(
            modifier = Modifier
                .fillMaxSize()
                .weight(1f)
        ) {
            EradicatorWebView(
                platform = currentPlatform,
                targetUrl = currentUrl,
                quote = currentQuote,
                isEradicatorActive = isEradicatorActive,
                onUrlChanged = { viewModel.onUrlLoaded(it) },
                onLoadingStateChanged = { viewModel.setLoading(it) },
                onSearchTriggered = { viewModel.setSearchDialogOpen(true) },
                onInboxTriggered = { viewModel.navigateToInbox() },
                onRefreshQuoteTriggered = { viewModel.refreshQuote() },
                modifier = Modifier.fillMaxSize()
            )
        }
    }

    // Search Dialog Modal
    if (isSearchDialogOpen) {
        AlertDialog(
            onDismissRequest = { viewModel.setSearchDialogOpen(false) },
            containerColor = ObsidianSurface,
            title = {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = null,
                        tint = EradicatorAmber
                    )
                    Text(
                        text = "Tìm kiếm ${currentPlatform.displayName}",
                        color = TextPrimaryDark,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            },
            text = {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "Nhập nội dung cần tìm. Kết quả tìm kiếm sẽ hiển thị trực tiếp mà không bao giờ tải video đề xuất gây xao nhãng.",
                        color = TextSecondaryDark,
                        fontSize = 13.sp,
                        lineHeight = 18.sp
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    OutlinedTextField(
                        value = searchInputText,
                        onValueChange = { searchInputText = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("search_dialog_input"),
                        placeholder = {
                            Text("Ví dụ: học tiếng anh, nấu ăn, công nghệ...", color = TextSecondaryDark, fontSize = 13.sp)
                        },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                        keyboardActions = KeyboardActions(
                            onSearch = {
                                if (searchInputText.isNotBlank()) {
                                    viewModel.performSearch(searchInputText)
                                }
                            }
                        ),
                        trailingIcon = {
                            if (searchInputText.isNotEmpty()) {
                                IconButton(onClick = { searchInputText = "" }) {
                                    Icon(Icons.Default.Clear, contentDescription = "Xóa", tint = TextSecondaryDark)
                                }
                            }
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = EradicatorAmber,
                            unfocusedBorderColor = ObsidianBorder,
                            focusedTextColor = TextPrimaryDark,
                            unfocusedTextColor = TextPrimaryDark,
                            focusedContainerColor = ObsidianSurfaceVariant,
                            unfocusedContainerColor = ObsidianSurfaceVariant
                        ),
                        shape = RoundedCornerShape(12.dp)
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Suggested quick topics
                    Text(
                        text = "Gợi ý tìm kiếm nhanh:",
                        color = TextSecondaryDark,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        listOf("Lập trình Android", "Học Tiếng Anh", "Kiến thức", "Tài chính", "Sách hay").forEach { tag ->
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = ObsidianSurfaceVariant,
                                border = androidx.compose.foundation.BorderStroke(1.dp, ObsidianBorder),
                                modifier = Modifier.clickable {
                                    searchInputText = tag
                                    viewModel.performSearch(tag)
                                }
                            ) {
                                Text(
                                    text = tag,
                                    color = EradicatorCyan,
                                    fontSize = 12.sp,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                )
                            }
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (searchInputText.isNotBlank()) {
                            viewModel.performSearch(searchInputText)
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = EradicatorAmber,
                        contentColor = Color(0xFF381E72)
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.testTag("search_dialog_submit")
                ) {
                    Text("Tìm kiếm", fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { viewModel.setSearchDialogOpen(false) }) {
                    Text("Hủy", color = TextSecondaryDark)
                }
            }
        )
    }
}
