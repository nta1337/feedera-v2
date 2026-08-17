package com.example.eradicator

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material.icons.filled.VideoLibrary
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

enum class SocialPlatform(
    val id: String,
    val displayName: String,
    val subtitle: String,
    val homeUrl: String,
    val searchUrlPattern: String,
    val inboxUrl: String,
    val profileUrl: String,
    val brandColor: Color,
    val nativePackage: String
) {
    TIKTOK(
        id = "tiktok",
        displayName = "TikTok",
        subtitle = "Triệt tiêu Bảng tin Dành Cho Bạn (FYP) & Khám phá",
        homeUrl = "https://www.tiktok.com/",
        searchUrlPattern = "https://www.tiktok.com/search?q=%s",
        inboxUrl = "https://www.tiktok.com/messages",
        profileUrl = "https://www.tiktok.com/upload?lang=vi-VN",
        brandColor = Color(0xFFFE2C55),
        nativePackage = "com.zhiliaoapp.musically"
    ),
    YOUTUBE(
        id = "youtube",
        displayName = "YouTube",
        subtitle = "Chặn Trang chủ & Shorts đề xuất (Giống Desktop)",
        homeUrl = "https://m.youtube.com/",
        searchUrlPattern = "https://m.youtube.com/results?search_query=%s",
        inboxUrl = "https://m.youtube.com/feed/subscriptions",
        profileUrl = "https://m.youtube.com/feed/library",
        brandColor = Color(0xFFFF0000),
        nativePackage = "com.google.android.youtube"
    ),
    INSTAGRAM(
        id = "instagram",
        displayName = "Instagram",
        subtitle = "Chặn Reels & Bảng tin khám phá đề xuất",
        homeUrl = "https://www.instagram.com/",
        searchUrlPattern = "https://www.instagram.com/explore/tags/%s/",
        inboxUrl = "https://www.instagram.com/direct/inbox/",
        profileUrl = "https://www.instagram.com/accounts/activity/",
        brandColor = Color(0xFFE1306C),
        nativePackage = "com.instagram.android"
    ),
    FACEBOOK(
        id = "facebook",
        displayName = "Facebook",
        subtitle = "Chặn News Feed lướt vô tận, giữ Nhóm & Tin nhắn",
        homeUrl = "https://m.facebook.com/",
        searchUrlPattern = "https://m.facebook.com/search/top/?q=%s",
        inboxUrl = "https://m.facebook.com/messages",
        profileUrl = "https://m.facebook.com/me",
        brandColor = Color(0xFF1877F2),
        nativePackage = "com.facebook.katana"
    ),
    X_TWITTER(
        id = "x",
        displayName = "X (Twitter)",
        subtitle = "Chặn mục Dành cho bạn (For You), giữ Tìm kiếm",
        homeUrl = "https://mobile.twitter.com/explore",
        searchUrlPattern = "https://mobile.twitter.com/search?q=%s",
        inboxUrl = "https://mobile.twitter.com/messages",
        profileUrl = "https://mobile.twitter.com/notifications",
        brandColor = Color(0xFF1DA1F2),
        nativePackage = "com.twitter.android"
    );

    fun getSearchUrl(query: String): String {
        return String.format(searchUrlPattern, java.net.URLEncoder.encode(query, "UTF-8"))
    }
}
