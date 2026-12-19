package app.requiem.mobile.data

import androidx.compose.ui.graphics.Color
import app.requiem.mobile.model.Channel
import app.requiem.mobile.model.ChannelType
import app.requiem.mobile.model.CurrentUser
import app.requiem.mobile.model.Guild
import app.requiem.mobile.model.Message
import app.requiem.mobile.model.PresenceStatus
import app.requiem.mobile.model.Reaction

object SampleData {
    val currentUser = CurrentUser(
        displayName = "requiem",
        handle = "requiem",
        presence = PresenceStatus.Online
    )

    val guilds = listOf(
        Guild("home", "Direct Messages", Color(0xFF5865F2), isHome = true),
        Guild("requiem", "Requiem", Color(0xFF2C2D32), unread = true),
        Guild("design", "Design System", Color(0xFF5865F2), mentionCount = 3),
        Guild("rust", "Rust", Color(0xFFB7410E), unread = true),
        Guild("music", "Music", Color(0xFF23A55A)),
        Guild("games", "Games", Color(0xFFF0B232))
    )

    val channels = listOf(
        Channel("information", "INFORMATION", ChannelType.Category),
        Channel("welcome", "welcome", ChannelType.Text),
        Channel("announcements", "announcements", ChannelType.Text, unread = true),
        Channel("general", "general", ChannelType.Text, topic = "Requiem Android prototype"),
        Channel("development", "INFORMATION", ChannelType.Category),
        Channel("android", "android", ChannelType.Text, unread = true, mentionCount = 2),
        Channel("desktop", "desktop", ChannelType.Text),
        Channel("design-tokens", "design-tokens", ChannelType.Text),
        Channel("voice-lounge", "Lounge", ChannelType.Voice)
    )

    val messages = listOf(
        Message(
            id = "m-6",
            author = "requiem",
            authorColor = Color(0xFF798DF9),
            timestamp = "Today at 13:42",
            content = "The Compose shell is using the same dark tokens as the desktop client now.",
            grouped = true,
            reactions = listOf(Reaction("🔥", 4), Reaction("✅", 2, selected = true))
        ),
        Message(
            id = "m-5",
            author = "requiem",
            authorColor = Color(0xFF798DF9),
            timestamp = "Today at 13:41",
            content = "I kept the guild rail, channel list, message rows, and composer as separate components."
        ),
        Message(
            id = "m-4",
            author = "l6t9",
            timestamp = "Today at 13:39",
            content = "Nice. Does it follow the official Android component structure?",
            grouped = true
        ),
        Message(
            id = "m-3",
            author = "l6t9",
            timestamp = "Today at 13:38",
            content = "Phoenix uses a React Native shell with native chat views, so we borrow the component boundaries, not the code."
        ),
        Message(
            id = "m-2",
            author = "mana",
            authorColor = Color(0xFFF0B232),
            timestamp = "Today at 13:31",
            content = "@requiem the token names line up with the CSS. Check `background-base-lowest` and `text-default`.",
            mentionsYou = true,
            reactions = listOf(Reaction("👀", 3))
        ),
        Message(
            id = "m-1",
            author = "mana",
            authorColor = Color(0xFFF0B232),
            timestamp = "Today at 13:30",
            content = "Morning! The new mobile prototype is up."
        )
    )
}
