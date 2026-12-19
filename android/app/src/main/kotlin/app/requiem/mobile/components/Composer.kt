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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.text.input.setTextAndPlaceCursorAtEnd
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import app.requiem.mobile.theme.RequiemTheme

@Composable
fun Composer(
    channelName: String,
    onSend: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = RequiemTheme.Colors
    val draft = rememberTextFieldState()

    fun send() {
        val text = draft.text.toString().trim()
        if (text.isNotEmpty()) {
            onSend(text)
            draft.setTextAndPlaceCursorAtEnd("")
        }
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(RequiemTheme.ComposerHeight)
            .background(colors.ChatBackgroundDefault)
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(24.dp)
                .clip(CircleShape)
                .background(colors.InteractiveTextDefault)
                .clickable { },
            contentAlignment = Alignment.Center
        ) {
            RequiemIcon(RequiemIconKind.Plus, colors.ChatBackgroundDefault, Modifier.size(16.dp))
        }

        Spacer(Modifier.width(12.dp))

        Row(
            modifier = Modifier
                .weight(1f)
                .height(40.dp)
                .clip(RoundedCornerShape(RequiemTheme.Radius.Sm))
                .background(colors.InputBackgroundDefault)
                .padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            BasicTextField(
                state = draft,
                modifier = Modifier.weight(1f),
                textStyle = RequiemTheme.Type.Composer.copy(color = colors.TextDefault),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                onKeyboardAction = { send() },
                lineLimits = TextFieldLineLimits.SingleLine,
                decorator = { innerTextField ->
                    if (draft.text.isEmpty()) {
                        BasicText(
                            "Message #$channelName",
                            style = RequiemTheme.Type.Composer.copy(color = colors.TextMuted)
                        )
                    }
                    innerTextField()
                }
            )

            Spacer(Modifier.width(8.dp))
            RequiemIcon(RequiemIconKind.Gift, colors.IconMuted, Modifier.size(20.dp))
            Spacer(Modifier.width(12.dp))
            RequiemIcon(RequiemIconKind.Gif, colors.IconMuted, Modifier.size(20.dp))
            Spacer(Modifier.width(12.dp))
            RequiemIcon(RequiemIconKind.Sticker, colors.IconMuted, Modifier.size(20.dp))
            Spacer(Modifier.width(12.dp))
            RequiemIcon(RequiemIconKind.Emoji, colors.IconMuted, Modifier.size(20.dp))
        }

        if (draft.text.isNotBlank()) {
            Spacer(Modifier.width(12.dp))
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(colors.BackgroundBrand)
                    .clickable { send() },
                contentAlignment = Alignment.Center
            ) {
                RequiemIcon(RequiemIconKind.Send, colors.White, Modifier.size(18.dp))
            }
        }
    }
}
