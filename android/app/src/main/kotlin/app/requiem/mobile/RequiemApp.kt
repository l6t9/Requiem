package app.requiem.mobile

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import app.requiem.mobile.components.ChannelList
import app.requiem.mobile.components.ChatHeader
import app.requiem.mobile.components.Composer
import app.requiem.mobile.components.GuildRail
import app.requiem.mobile.components.MessageList
import app.requiem.mobile.components.MobileTab
import app.requiem.mobile.components.MobileTabBar
import app.requiem.mobile.data.SampleData
import app.requiem.mobile.model.Channel
import app.requiem.mobile.model.ChannelType
import app.requiem.mobile.model.Message
import app.requiem.mobile.theme.RequiemTheme

@Composable
fun RequiemApp() {
    val colors = RequiemTheme.Colors
    var selectedGuildId by remember { mutableStateOf("requiem") }
    var selectedChannelId by remember { mutableStateOf("general") }
    var messages by remember { mutableStateOf(SampleData.messages) }
    var showChat by remember { mutableStateOf(false) }
    var selectedTab by remember { mutableStateOf(MobileTab.Home) }

    val selectedChannel = SampleData.channels
        .firstOrNull { it.id == selectedChannelId && it.type != ChannelType.Category }
        ?: SampleData.channels.first { it.type == ChannelType.Text }

    fun selectChannel(channel: Channel) {
        if (channel.type == ChannelType.Category) return
        selectedChannelId = channel.id
        showChat = true
    }

    fun sendMessage(text: String) {
        val entry = Message(
            id = "local-${messages.size + 1}",
            author = SampleData.currentUser.displayName,
            authorColor = colors.TextBrand,
            timestamp = "Now",
            content = text
        )
        messages = listOf(entry) + messages
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.BackgroundBaseLowest)
            .systemBarsPadding()
    ) {
        val wideLayout = maxWidth >= 900.dp

        if (wideLayout) {
            Row(modifier = Modifier.fillMaxSize()) {
                GuildRail(
                    guilds = SampleData.guilds,
                    selectedGuildId = selectedGuildId,
                    onSelectGuild = { selectedGuildId = it }
                )
                ChannelList(
                    channels = SampleData.channels,
                    selectedChannelId = selectedChannelId,
                    currentUser = SampleData.currentUser,
                    onSelectChannel = { selectedChannelId = it.id }
                )
                ChatScreen(
                    channel = selectedChannel,
                    messages = messages,
                    showBack = false,
                    onBack = { },
                    onSend = ::sendMessage
                )
            }
        } else if (showChat) {
            BackHandler { showChat = false }
            ChatScreen(
                channel = selectedChannel,
                messages = messages,
                showBack = true,
                onBack = { showChat = false },
                onSend = ::sendMessage
            )
        } else {
            Column(modifier = Modifier.fillMaxSize()) {
                Row(modifier = Modifier.weight(1f)) {
                    GuildRail(
                        guilds = SampleData.guilds,
                        selectedGuildId = selectedGuildId,
                        onSelectGuild = { selectedGuildId = it }
                    )
                    ChannelList(
                        channels = SampleData.channels,
                        selectedChannelId = selectedChannelId,
                        currentUser = SampleData.currentUser,
                        onSelectChannel = ::selectChannel
                    )
                }
                MobileTabBar(
                    selected = selectedTab,
                    onSelect = { selectedTab = it }
                )
            }
        }
    }
}

@Composable
private fun ChatScreen(
    channel: Channel,
    messages: List<Message>,
    showBack: Boolean,
    onBack: () -> Unit,
    onSend: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(RequiemTheme.Colors.ChatBackgroundDefault)
    ) {
        ChatHeader(channel = channel, showBack = showBack, onBack = onBack)
        MessageList(messages = messages, modifier = Modifier.weight(1f))
        Composer(channelName = channel.name, onSend = onSend)
    }
}
