package app.requiem.mobile.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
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
import app.requiem.mobile.model.Guild
import app.requiem.mobile.theme.RequiemTheme

@Composable
fun GuildRail(
    guilds: List<Guild>,
    selectedGuildId: String,
    onSelectGuild: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .width(RequiemTheme.GuildRailWidth)
            .fillMaxHeight()
            .background(RequiemTheme.Colors.BackgroundBaseLowest),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(8.dp))
        guilds.firstOrNull()?.let { home ->
            GuildButton(
                guild = home,
                selected = home.id == selectedGuildId,
                onClick = { onSelectGuild(home.id) }
            )
        }
        HorizontalRule(
            color = RequiemTheme.Colors.BackgroundBaseLow,
            modifier = Modifier
                .fillMaxWidth(0.45f)
                .padding(vertical = 8.dp)
        )

        LazyColumn(
            modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(guilds.drop(1), key = { it.id }) { guild ->
                GuildButton(
                    guild = guild,
                    selected = guild.id == selectedGuildId,
                    onClick = { onSelectGuild(guild.id) }
                )
            }
        }

        AddGuildButton()
        Spacer(Modifier.height(12.dp))
    }
}

@Composable
private fun GuildButton(
    guild: Guild,
    selected: Boolean,
    onClick: () -> Unit
) {
    val colors = RequiemTheme.Colors
    val initials = guild.name
        .split(' ')
        .take(2)
        .joinToString("") { it.take(1) }
        .uppercase()

    Box(
        modifier = Modifier.size(RequiemTheme.GuildIconSize),
        contentAlignment = Alignment.Center
    ) {
        if (selected || guild.unread) {
            Box(
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .width(4.dp)
                    .height(if (selected) 40.dp else 8.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(colors.White)
            )
        }

        Box(
            modifier = Modifier
                .size(RequiemTheme.GuildIconSize)
                .clip(RoundedCornerShape(if (selected) RequiemTheme.Radius.Md else RequiemTheme.Radius.Lg))
                .background(guild.background)
                .clickable(onClick = onClick),
            contentAlignment = Alignment.Center
        ) {
            BasicText(
                text = if (guild.isHome) "R" else initials,
                style = TextStyle(
                    color = colors.White,
                    fontSize = RequiemTheme.Type.GuildInitial.fontSize,
                    fontWeight = FontWeight.Bold
                )
            )
        }

        if (guild.mentionCount > 0) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = 4.dp, y = (-4).dp)
                    .size(20.dp)
                    .clip(CircleShape)
                    .background(colors.BadgeNotificationBackground)
                    .border(3.dp, colors.BackgroundBaseLowest, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                BasicText(
                    text = guild.mentionCount.toString(),
                    style = TextStyle(color = colors.White, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                )
            }
        }
    }
}

@Composable
private fun AddGuildButton() {
    val colors = RequiemTheme.Colors
    Box(
        modifier = Modifier
            .size(RequiemTheme.GuildIconSize)
            .clip(CircleShape)
            .background(colors.BackgroundSurfaceHigh),
        contentAlignment = Alignment.Center
    ) {
        RequiemIcon(
            kind = RequiemIconKind.Plus,
            tint = colors.Green360,
            modifier = Modifier.size(24.dp)
        )
    }
}
