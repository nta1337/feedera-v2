package com.example.ui.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.VolumeOff
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.EradicatorAmber
import com.example.ui.theme.EradicatorCyan
import com.example.ui.theme.EradicatorEmerald
import com.example.ui.theme.ObsidianBorder
import com.example.ui.theme.ObsidianDark
import com.example.ui.theme.ObsidianSurface
import com.example.ui.theme.ObsidianSurfaceVariant
import com.example.ui.theme.TextPrimaryDark
import com.example.ui.theme.TextSecondaryDark
import com.example.ui.viewmodel.EradicatorViewModel

@Composable
fun SettingsScreen(
    viewModel: EradicatorViewModel,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val isEradicatorActive by viewModel.isEradicatorActive.collectAsState()

    var silenceAudioByDefault by remember { mutableStateOf(true) }
    var highContrastQuote by remember { mutableStateOf(true) }
    var autoQuoteRefresh by remember { mutableStateOf(true) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(ObsidianDark)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            // Header
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(EradicatorCyan.copy(alpha = 0.2f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Settings,
                        contentDescription = null,
                        tint = EradicatorCyan,
                        modifier = Modifier.size(24.dp)
                    )
                }
                Column {
                    Text(
                        text = "Cài đặt & Tùy chỉnh",
                        color = TextPrimaryDark,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Tối ưu hóa trải nghiệm chống xao nhãng",
                        color = TextSecondaryDark,
                        fontSize = 12.sp
                    )
                }
            }
        }

        item {
            // Core Settings Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = ObsidianSurface),
                shape = RoundedCornerShape(14.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, ObsidianBorder)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "CHẾ ĐỘ TRIỆT TIÊU BẢNG TIN",
                        color = EradicatorAmber,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    SettingToggleItem(
                        title = "Bật Feed Eradicator",
                        subtitle = "Chặn video Dành cho bạn (FYP) & đề xuất trên TikTok/YouTube",
                        isChecked = isEradicatorActive,
                        onCheckedChange = { viewModel.toggleEradicator(it) }
                    )

                    HorizontalDivider(color = ObsidianBorder, modifier = Modifier.padding(vertical = 10.dp))

                    SettingToggleItem(
                        title = "Tắt tiếng video đề xuất (Không nghe)",
                        subtitle = "Tự động tắt âm thanh nền khi vừa vào trang chủ TikTok",
                        isChecked = silenceAudioByDefault,
                        onCheckedChange = { silenceAudioByDefault = it }
                    )

                    HorizontalDivider(color = ObsidianBorder, modifier = Modifier.padding(vertical = 10.dp))

                    SettingToggleItem(
                        title = "Tự động đổi câu nói mỗi lần mở",
                        subtitle = "Luôn hiển thị một danh ngôn mới khi mở lại ứng dụng",
                        isChecked = autoQuoteRefresh,
                        onCheckedChange = { autoQuoteRefresh = it }
                    )
                }
            }
        }

        item {
            // Developer & Build info Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = ObsidianSurface),
                shape = RoundedCornerShape(14.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, ObsidianBorder)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Code,
                            contentDescription = null,
                            tint = EradicatorCyan,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = "Thông tin Đóng gói & Git / VS Code",
                            color = TextPrimaryDark,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "• Môi trường: Hoàn toàn tương thích với VS Code + GitHub Actions APK Build.\n" +
                               "• Không cần cài đặt Android Studio nặng nề — chỉ cần git push lên GitHub để tự động xuất file APK và cài vào giả lập Android.\n" +
                               "• Tích hợp WebView Client tối ưu hóa độc lập, không phụ thuộc Google Services độc quyền.",
                        color = TextSecondaryDark,
                        fontSize = 12.sp,
                        lineHeight = 18.sp
                    )
                }
            }
        }

        item {
            // About Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = ObsidianSurfaceVariant),
                shape = RoundedCornerShape(14.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, ObsidianBorder)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Feed Eradicator for Mobile",
                        color = TextPrimaryDark,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Phiên bản 1.0.0 • Lấy cảm hứng từ News Feed Eradicator cho trình duyệt, tái thiết kế hoàn hảo cho nền tảng di động Android và TikTok.",
                        color = TextSecondaryDark,
                        fontSize = 12.sp,
                        lineHeight = 17.sp
                    )
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(30.dp))
        }
    }
}

@Composable
fun SettingToggleItem(
    title: String,
    subtitle: String,
    isChecked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.weight(1f).padding(end = 12.dp)) {
            Text(
                text = title,
                color = TextPrimaryDark,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )
            Text(
                text = subtitle,
                color = TextSecondaryDark,
                fontSize = 11.sp,
                lineHeight = 15.sp
            )
        }

        Switch(
            checked = isChecked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color(0xFF1E1000),
                checkedTrackColor = EradicatorAmber,
                uncheckedThumbColor = TextSecondaryDark,
                uncheckedTrackColor = ObsidianSurfaceVariant
            )
        )
    }
}
