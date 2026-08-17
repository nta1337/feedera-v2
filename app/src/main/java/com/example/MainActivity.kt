package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.FormatQuote
import androidx.compose.material.icons.filled.RocketLaunch
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.FormatQuote
import androidx.compose.material.icons.outlined.RocketLaunch
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.QuotesScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.ShortcutsScreen
import com.example.ui.screens.StatsScreen
import com.example.ui.theme.EradicatorAmber
import com.example.ui.theme.FeedEradicatorTheme
import com.example.ui.theme.ObsidianBorder
import com.example.ui.theme.ObsidianDark
import com.example.ui.theme.ObsidianSurface
import com.example.ui.theme.PolishLavender
import com.example.ui.theme.TextPrimaryDark
import com.example.ui.theme.TextSecondaryDark
import com.example.ui.viewmodel.EradicatorViewModel
import com.example.ui.viewmodel.MainTab

class MainActivity : ComponentActivity() {

    private val viewModel: EradicatorViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FeedEradicatorTheme {
                MainApp(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun MainApp(viewModel: EradicatorViewModel) {
    val activeTab by viewModel.activeTab.collectAsState()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar(
                containerColor = ObsidianDark,
                tonalElevation = 0.dp,
                modifier = Modifier.testTag("main_bottom_nav")
            ) {
                val navItemColors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color(0xFF381E72),
                    selectedTextColor = PolishLavender,
                    indicatorColor = PolishLavender,
                    unselectedIconColor = TextSecondaryDark,
                    unselectedTextColor = TextSecondaryDark
                )

                NavigationBarItem(
                    selected = activeTab == MainTab.BROWSER,
                    onClick = { viewModel.setActiveTab(MainTab.BROWSER) },
                    icon = {
                        Icon(
                            imageVector = if (activeTab == MainTab.BROWSER) Icons.Filled.Shield else Icons.Outlined.Shield,
                            contentDescription = "Eradicator"
                        )
                    },
                    label = {
                        Text(
                            text = "Eradicator",
                            fontSize = 11.sp,
                            fontWeight = if (activeTab == MainTab.BROWSER) FontWeight.Bold else FontWeight.Normal
                        )
                    },
                    colors = navItemColors,
                    modifier = Modifier.testTag("nav_browser")
                )

                NavigationBarItem(
                    selected = activeTab == MainTab.QUOTES,
                    onClick = { viewModel.setActiveTab(MainTab.QUOTES) },
                    icon = {
                        Icon(
                            imageVector = if (activeTab == MainTab.QUOTES) Icons.Filled.FormatQuote else Icons.Outlined.FormatQuote,
                            contentDescription = "Danh ngôn"
                        )
                    },
                    label = {
                        Text(
                            text = "Danh ngôn",
                            fontSize = 11.sp,
                            fontWeight = if (activeTab == MainTab.QUOTES) FontWeight.Bold else FontWeight.Normal
                        )
                    },
                    colors = navItemColors,
                    modifier = Modifier.testTag("nav_quotes")
                )

                NavigationBarItem(
                    selected = activeTab == MainTab.SHORTCUTS,
                    onClick = { viewModel.setActiveTab(MainTab.SHORTCUTS) },
                    icon = {
                        Icon(
                            imageVector = if (activeTab == MainTab.SHORTCUTS) Icons.Filled.RocketLaunch else Icons.Outlined.RocketLaunch,
                            contentDescription = "Phím tắt"
                        )
                    },
                    label = {
                        Text(
                            text = "Phím tắt",
                            fontSize = 11.sp,
                            fontWeight = if (activeTab == MainTab.SHORTCUTS) FontWeight.Bold else FontWeight.Normal
                        )
                    },
                    colors = navItemColors,
                    modifier = Modifier.testTag("nav_shortcuts")
                )

                NavigationBarItem(
                    selected = activeTab == MainTab.STATS,
                    onClick = { viewModel.setActiveTab(MainTab.STATS) },
                    icon = {
                        Icon(
                            imageVector = if (activeTab == MainTab.STATS) Icons.Filled.BarChart else Icons.Outlined.BarChart,
                            contentDescription = "Thống kê"
                        )
                    },
                    label = {
                        Text(
                            text = "Thống kê",
                            fontSize = 11.sp,
                            fontWeight = if (activeTab == MainTab.STATS) FontWeight.Bold else FontWeight.Normal
                        )
                    },
                    colors = navItemColors,
                    modifier = Modifier.testTag("nav_stats")
                )

                NavigationBarItem(
                    selected = activeTab == MainTab.SETTINGS,
                    onClick = { viewModel.setActiveTab(MainTab.SETTINGS) },
                    icon = {
                        Icon(
                            imageVector = if (activeTab == MainTab.SETTINGS) Icons.Filled.Settings else Icons.Outlined.Settings,
                            contentDescription = "Cài đặt"
                        )
                    },
                    label = {
                        Text(
                            text = "Cài đặt",
                            fontSize = 11.sp,
                            fontWeight = if (activeTab == MainTab.SETTINGS) FontWeight.Bold else FontWeight.Normal
                        )
                    },
                    colors = navItemColors,
                    modifier = Modifier.testTag("nav_settings")
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(ObsidianDark)
        ) {
            Crossfade(targetState = activeTab, label = "tab_crossfade") { tab ->
                when (tab) {
                    MainTab.BROWSER -> HomeScreen(viewModel = viewModel)
                    MainTab.QUOTES -> QuotesScreen(viewModel = viewModel)
                    MainTab.SHORTCUTS -> ShortcutsScreen(viewModel = viewModel)
                    MainTab.STATS -> StatsScreen(viewModel = viewModel)
                    MainTab.SETTINGS -> SettingsScreen(viewModel = viewModel)
                }
            }
        }
    }
}
