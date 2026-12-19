package app.requiem.mobile.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import app.requiem.mobile.model.Channel
import app.requiem.mobile.model.ChannelType
import app.requiem.mobile.model.CurrentUser
import app.requiem.mobile.theme.RequiemTheme

@Composable
fun ChannelList(
    channels: List<Channel>,
    selectedChannelId: String,
    currentUser: CurrentUser,
    onSelectChannel: (Channel) -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = RequiemTheme.Colors

    Column(modifier = modifier
        .width(RequiemTheme.ChannelListWidth)
        .fillMaxHeight()
        .background(colors.BackgroundBaseLower)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(RequiemTheme.HeaderHeight)
                .background(colors.BackgroundBaseLow)
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            BasicText("REQUIEM", style = RequiemTheme.Type.Header.copy(color = colors.TextStrong))
            Spacer(Modifier.weight(1f))
            BasicText("⌄", style = RequiemTheme.Type.Header.copy(color = colors.InteractiveTextDefault))
        }

        LazyColumn(
            modifier = Modifier.weight(1f).fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            items(channels, key = { it.id }) { channel ->
                when (channel.type) {
                    ChannelType.Category -> CategoryHeader(channel.name)
                    ChannelType.Text, ChannelType.Voice -> ChannelRow(
                        channel = channel,
                        selected = channel.id == selectedChannelId,
                        onClick = { onSelectChannel(channel) }
                    )
                }
            }
        }

        UserPanel(currentUser = currentUser)
    }
}

@Composable
private fun CategoryHeader(name: String) {
    BasicText(
        text = name,
        style = RequiemTheme.Type.ChannelCategory.copy(color = RequiemTheme.Colors.ChannelsDefault),
        modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 4.dp)
    )
}

@Composable
private fun ChannelRow(
    channel: Channel,
    selected: Boolean,
    onClick: () -> Unit
) {
    val colors = RequiemTheme.Colors
    val background = when {
        selected -> colors.InteractiveBackgroundSelected
        channel.unread -> colors.BackgroundModSubtle
        else -> colors.BackgroundBaseLower
    }
    val textColor = when {
        selected -> colors.TextStrong
        channel.unread -> colors.InteractiveTextHover
        else -> colors.ChannelsDefault
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(34.dp)
            .padding(horizontal = 8.dp)
            .clip(RoundedCornerShape(RequiemTheme.Radius.Xs))
            .background(background)
            .clickable(onClick = onClick)
            .padding(horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (channel.unread) {
            Box(
                modifier = Modifier
                    .padding(end = 8.dp)
                    .size(width = 4.dp, height = 4.dp)
                    .clip(CircleShape)
                    .background(colors.White)
            )
        }

        RequiemIcon(
            kind = if (channel.type == ChannelType.Voice) RequiemIconKind.Voice else RequiemIconKind.Hash,
            tint = if (selected) colors.InteractiveTextHover else colors.ChannelsDefault,
            modifier = Modifier.size(20.dp)
        )
        Spacer(Modifier.width(8.dp))
        BasicText(
            text = channel.name,
            style = RequiemTheme.Type.ChannelName.copy(color = textColor),
            modifier = Modifier.weight(1f)
        )
        if (channel.mentionCount > 0) {
            Box(
                modifier = Modifier
                    .size(18.dp)
                    .clip(CircleShape)
                    .background(colors.BadgeNotificationBackground),
                contentAlignment = Alignment.Center
            ) {
                BasicText(
                    text = channel.mentionCount.toString(),
                    style = TextStyle(color = colors.White, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                )
            }
        }
    }
}

@Composable
private fun UserPanel(currentUser: CurrentUser) {
    val colors = RequiemTheme.Colors
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(RequiemTheme.UserPanelHeight)
            .background(colors.BackgroundBaseLowest)
            .padding(horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Avatar(
            label = currentUser.displayName,
            background = colors.BackgroundBrand,
            size = 32.dp,
            status = currentUser.presence,
            borderColor = colors.BackgroundBaseLowest
        )
        Spacer(Modifier.width(8.dp))
        Column(modifier = Modifier.weight(1f)) {
            BasicText(currentUser.displayName, style = RequiemTheme.Type.ChannelName.copy(color = colors.TextStrong))
            BasicText(
                currentUser.handle,
                style = TextStyle(color = colors.TextMuted, fontSize = 12.sp)
            )
        }
        RequiemIcon(RequiemIconKind.Mic, colors.InteractiveTextDefault, Modifier.size(20.dp))
        Spacer(Modifier.width(12.dp))
        RequiemIcon(RequiemIconKind.Headphones, colors.InteractiveTextDefault, Modifier.size(20.dp))
        Spacer(Modifier.width(12.dp))
        RequiemIcon(RequiemIconKind.Settings, colors.InteractiveTextDefault, Modifier.size(20.dp))
    }
}
