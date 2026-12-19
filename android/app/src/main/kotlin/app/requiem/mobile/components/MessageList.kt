package app.requiem.mobile.components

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import app.requiem.mobile.model.Message
import app.requiem.mobile.theme.RequiemTheme

@Composable
fun MessageList(
    messages: List<Message>,
    modifier: Modifier = Modifier
) {
    val listState = rememberLazyListState()
    LaunchedEffect(messages.firstOrNull()?.id) {
        if (messages.isNotEmpty()) listState.scrollToItem(0)
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(RequiemTheme.Colors.ChatBackgroundDefault),
        state = listState,
        reverseLayout = true,
        verticalArrangement = Arrangement.spacedBy(RequiemTheme.MessageGap)
    ) {
        items(messages, key = { it.id }) { message ->
            MessageRow(message)
        }
    }
}

@Composable
private fun MessageRow(message: Message) {
    val colors = RequiemTheme.Colors
    val rowBackground = if (message.mentionsYou) colors.MentionBackground.copy(alpha = 0.12f) else Color.Transparent

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(rowBackground)
            .padding(horizontal = 16.dp, vertical = if (message.grouped) 1.dp else 4.dp)
    ) {
        if (message.grouped) {
            Box(modifier = Modifier.width(RequiemTheme.AvatarSize), contentAlignment = Alignment.TopCenter) {
                BasicText(
                    text = message.timestamp.removePrefix("Today at ").trim(),
                    style = RequiemTheme.Type.Meta.copy(color = colors.TextMuted, fontSize = 10.sp)
                )
            }
        } else {
            Avatar(
                label = message.author,
                background = message.authorColor ?: colors.BackgroundBrand,
                size = RequiemTheme.AvatarSize,
                borderColor = colors.ChatBackgroundDefault
            )
        }

        Spacer(Modifier.width(8.dp))

        Column(modifier = Modifier.weight(1f)) {
            if (!message.grouped) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    BasicText(
                        message.author,
                        style = RequiemTheme.Type.MessageAuthor.copy(color = message.authorColor ?: colors.TextStrong)
                    )
                    if (message.bot) {
                        Spacer(Modifier.width(6.dp))
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(3.dp))
                                .background(colors.BackgroundBrand)
                                .padding(horizontal = 4.dp, vertical = 1.dp)
                        ) {
                            BasicText("BOT", style = TextStyle(color = colors.White, fontSize = 9.sp, fontWeight = FontWeight.Bold))
                        }
                    }
                    Spacer(Modifier.width(8.dp))
                    BasicText(message.timestamp, style = RequiemTheme.Type.Meta.copy(color = colors.TextMuted))
                }
            }

            BasicText(
                text = remember(message.content) { formatMessage(message.content) },
                style = RequiemTheme.Type.MessageBody.copy(color = colors.TextDefault)
            )

            if (message.reactions.isNotEmpty()) {
                Spacer(Modifier.height(6.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    message.reactions.forEach { reaction ->
                        val background = if (reaction.selected) colors.ControlPrimaryBackgroundDefault else colors.BackgroundModSubtle
                        val contentColor = if (reaction.selected) colors.White else colors.TextDefault
                        Row(
                            modifier = Modifier
                                .clip(RoundedCornerShape(RequiemTheme.Radius.Sm))
                                .background(background)
                                .padding(horizontal = 8.dp, vertical = 3.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            BasicText(reaction.emoji, style = TextStyle(fontSize = 13.sp))
                            Spacer(Modifier.width(6.dp))
                            BasicText(
                                reaction.count.toString(),
                                style = TextStyle(color = contentColor, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                            )
                        }
                    }
                }
            }
        }
    }
}

private fun formatMessage(content: String): AnnotatedString {
    val colors = RequiemTheme.Colors
    return buildAnnotatedString {
        content.split(' ').forEachIndexed { index, word ->
            if (index > 0) append(" ")
            when {
                word.startsWith('@') -> withStyle(
                    SpanStyle(
                        color = colors.TextBrand,
                        background = colors.MentionBackground,
                        fontWeight = FontWeight.Medium
                    )
                ) { append(word) }

                word.startsWith('`') && word.endsWith('`') && word.length > 2 -> withStyle(
                    SpanStyle(color = colors.TextFeedbackPositive, background = colors.InteractiveBackgroundHover)
                ) { append(word.trim('`')) }

                else -> append(word)
            }
        }
    }
}
