package app.requiem.mobile.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import app.requiem.mobile.model.Channel
import app.requiem.mobile.theme.RequiemTheme

@Composable
fun ChatHeader(
    channel: Channel,
    showBack: Boolean,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = RequiemTheme.Colors

    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(RequiemTheme.HeaderHeight)
            .background(colors.BackgroundBaseLow)
            .padding(horizontal = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (showBack) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clickable(onClick = onBack),
                contentAlignment = Alignment.Center
            ) {
                RequiemIcon(RequiemIconKind.Back, colors.InteractiveTextDefault, Modifier.size(22.dp))
            }
            Spacer(Modifier.width(4.dp))
        }

        RequiemIcon(RequiemIconKind.Hash, colors.ChannelsDefault, Modifier.size(22.dp))
        Spacer(Modifier.width(8.dp))
        BasicText(channel.name, style = RequiemTheme.Type.Header.copy(color = colors.TextStrong))

        Spacer(Modifier.weight(1f))
        RequiemIcon(RequiemIconKind.Search, colors.InteractiveTextDefault, Modifier.size(20.dp))
        Spacer(Modifier.width(16.dp))
        RequiemIcon(RequiemIconKind.Bell, colors.InteractiveTextDefault, Modifier.size(20.dp))
        Spacer(Modifier.width(16.dp))
        RequiemIcon(RequiemIconKind.Help, colors.InteractiveTextDefault, Modifier.size(20.dp))
    }
}
