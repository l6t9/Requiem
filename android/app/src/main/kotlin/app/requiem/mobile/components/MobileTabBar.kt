package app.requiem.mobile.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import app.requiem.mobile.theme.RequiemTheme

enum class MobileTab { Home, Dms, Notifications, You }

@Composable
fun MobileTabBar(
    selected: MobileTab,
    onSelect: (MobileTab) -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = RequiemTheme.Colors
    Column(modifier = modifier.fillMaxWidth().background(colors.BackgroundBaseLowest)) {
        HorizontalRule(colors.BorderSubtle, Modifier.fillMaxWidth())
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(RequiemTheme.TabBarHeight),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            MobileTab.entries.forEach { tab ->
                val tint = if (tab == selected) colors.TextStrong else colors.InteractiveTextDefault
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onSelect(tab) }
                        .padding(vertical = 6.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    when (tab) {
                        MobileTab.Home -> RequiemIcon(RequiemIconKind.Home, tint, Modifier.size(22.dp))
                        MobileTab.Dms -> RequiemIcon(RequiemIconKind.Threads, tint, Modifier.size(22.dp))
                        MobileTab.Notifications -> RequiemIcon(RequiemIconKind.Bell, tint, Modifier.size(22.dp))
                        MobileTab.You -> Avatar("R", colors.BackgroundBrand, size = 22.dp)
                    }
                    Spacer(Modifier.height(4.dp))
                    BasicText(tab.name, style = RequiemTheme.Type.TabLabel.copy(color = tint))
                }
            }
        }
    }
}
