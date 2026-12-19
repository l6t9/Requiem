package app.requiem.mobile.model

import androidx.compose.ui.graphics.Color

enum class ChannelType { Text, Voice, Category }

enum class PresenceStatus { Online, Idle, Dnd, Offline }

data class Guild(
    val id: String,
    val name: String,
    val background: Color,
    val unread: Boolean = false,
    val mentionCount: Int = 0,
    val isHome: Boolean = false
)

data class Channel(
    val id: String,
    val name: String,
    val type: ChannelType,
    val topic: String? = null,
    val unread: Boolean = false,
    val mentionCount: Int = 0
)

data class Reaction(
    val emoji: String,
    val count: Int,
    val selected: Boolean = false
)

data class Message(
    val id: String,
    val author: String,
    val authorColor: Color? = null,
    val timestamp: String,
    val content: String,
    val grouped: Boolean = false,
    val bot: Boolean = false,
    val mentionsYou: Boolean = false,
    val reactions: List<Reaction> = emptyList()
)

data class CurrentUser(
    val displayName: String,
    val handle: String,
    val presence: PresenceStatus
)
