package app.requiem.mobile.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Token values are transcribed from Requiem's `.theme-dark` block in
 * `crates/requiem-core/src/ui/themes.css`. CSS 8-digit hex is RRGGBBAA; Compose
 * uses AARRGGBB, so each color below preserves the original alpha byte.
 */
object RequiemTheme {
    val GuildRailWidth = 72.dp
    val ChannelListWidth = 240.dp
    val HeaderHeight = 48.dp
    val UserPanelHeight = 56.dp
    val ComposerHeight = 56.dp
    val AvatarSize = 40.dp
    val CompactAvatarSize = 20.dp
    val GuildIconSize = 48.dp
    val MessageGap = 2.dp
    val GroupGap = 16.dp
    val TabBarHeight = 56.dp

    object Radius {
        val Xs = 4.dp
        val Sm = 8.dp
        val Md = 12.dp
        val Lg = 16.dp
        val Xl = 24.dp
        val Xxl = 32.dp
        val Round = 1_000_000.dp
    }

    object Type {
        val GuildInitial = TextStyle(fontSize = 17.sp, fontWeight = FontWeight.Bold)
        val ChannelName = TextStyle(fontSize = 16.sp, fontWeight = FontWeight.Medium)
        val ChannelCategory = TextStyle(fontSize = 12.sp, fontWeight = FontWeight.Bold)
        val Header = TextStyle(fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
        val MessageAuthor = TextStyle(fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
        val MessageBody = TextStyle(fontSize = 15.sp)
        val Meta = TextStyle(fontSize = 12.sp)
        val Composer = TextStyle(fontSize = 15.sp)
        val TabLabel = TextStyle(fontSize = 10.sp, fontWeight = FontWeight.Medium)
    }

    object Colors {
        val BackgroundBaseLow = Color(0xFF202024)
        val BackgroundBaseLower = Color(0xFF1A1A1E)
        val BackgroundBaseLowest = Color(0xFF121214)
        val BackgroundBrand = Color(0xFF5865F2)
        val BackgroundFeedbackCritical = Color(0x14CC3333)
        val BackgroundFeedbackNotification = Color(0xFFD22D39)
        val BackgroundFeedbackPositive = Color(0x14008040)
        val BackgroundFeedbackWarning = Color(0x14F2A600)
        val BackgroundModMuted = Color(0x14999999)
        val BackgroundModNormal = Color(0x299595A2)
        val BackgroundModStrong = Color(0x339696A0)
        val BackgroundModSubtle = Color(0x1F94949C)
        val BackgroundScrim = Color(0xB8000000)
        val BackgroundScrimLightbox = Color(0xEB000000)
        val BackgroundSurfaceHigh = Color(0xFF242429)
        val BackgroundSurfaceHigher = Color(0xFF28282D)
        val BackgroundSurfaceHighest = Color(0xFF2C2D32)
        val BadgeNotificationBackground = Color(0xFFD22D39)
        val Black = Color(0xFF000000)
        val BorderMuted = Color(0x0A999999)
        val BorderNormal = Color(0x339696A0)
        val BorderStrong = Color(0x7096969F)
        val BorderSubtle = Color(0x1F94949C)
        val Brand500 = Color(0xFF5865F2)
        val ChannelsDefault = Color(0xFF81828A)
        val ChatBackgroundDefault = Color(0xFF222327)
        val CheckboxBackgroundDefault = Color(0x14000000)
        val CheckboxBorderDefault = Color(0xA39898A0)
        val ControlBrandForeground = Color(0xFF8CA0FD)
        val ControlConnectedBackgroundActive = Color(0xFF005F30)
        val ControlConnectedBackgroundDefault = Color(0xFF008545)
        val ControlConnectedBackgroundHover = Color(0xFF006C37)
        val ControlConnectedBorderDefault = Color(0x14FFFFFF)
        val ControlCriticalPrimaryBackgroundDefault = Color(0xFFD22D39)
        val ControlCriticalPrimaryBackgroundHover = Color(0xFFA9232E)
        val ControlCriticalSecondaryTextDefault = Color(0xFFF87E7A)
        val ControlIconOnlyBackgroundActive = Color(0x339696A0)
        val ControlIconOnlyBackgroundHover = Color(0x299595A2)
        val ControlIconOnlyBorderActive = Color(0x0A999999)
        val ControlIconOnlyBorderHover = Color(0x0A999999)
        val ControlIconOnlyIconActive = Color(0xFFFBFBFB)
        val ControlIconOnlyIconDefault = Color(0xFFABACB2)
        val ControlIconOnlyIconHover = Color(0xFFFBFBFB)
        val ControlOverlaySecondaryBackgroundActive = Color(0x8F000000)
        val ControlOverlaySecondaryBackgroundDefault = Color(0x8F000000)
        val ControlOverlaySecondaryBackgroundHover = Color(0xA3000000)
        val ControlPrimaryBackgroundActive = Color(0xFF3A48A3)
        val ControlPrimaryBackgroundDefault = Color(0xFF5865F2)
        val ControlPrimaryBackgroundHover = Color(0xFF4452BB)
        val ControlPrimaryBorderDefault = Color(0x14FFFFFF)
        val ControlSecondaryBackgroundActive = Color(0x339696A0)
        val ControlSecondaryBackgroundDefault = Color(0x1F94949C)
        val ControlSecondaryBackgroundHover = Color(0x299595A2)
        val GradientProgressPillBackground = Color(0xFF46474F)
        val Green230 = Color(0xFF92DBA6)
        val Green360 = Color(0xFF3D9E60)
        val IconDefault = Color(0xFFEFEFF1)
        val IconFeedbackWarning = Color(0xFFEA9800)
        val IconMuted = Color(0xFF96979E)
        val IconOverlayDark = Color(0xFF000000)
        val IconStrong = Color(0xFFFBFBFB)
        val IconSubtle = Color(0xFFABACB2)
        val InputBackgroundDefault = Color(0x1F000000)
        val InputBorderDefault = Color(0x339696A0)
        val InteractiveBackgroundActive = Color(0x299595A2)
        val InteractiveBackgroundHover = Color(0x1F94949C)
        val InteractiveBackgroundSelected = Color(0x339696A0)
        val InteractiveIconDefault = Color(0xFFABACB2)
        val InteractiveTextActive = Color(0xFFFBFBFB)
        val InteractiveTextDefault = Color(0xFFABACB2)
        val InteractiveTextHover = Color(0xFFFBFBFB)
        val MentionBackground = Color(0x3D5864F2)
        val OpacityBlack24 = Color(0x3D000000)
        val OpacityBlack40 = Color(0x66000000)
        val OpacityBlack60 = Color(0x99000000)
        val OpacityBlack80 = Color(0xCC000000)
        val OpacityBlack88 = Color(0xE0000000)
        val OpacityWhite12 = Color(0x1FFFFFFF)
        val OpacityWhite8 = Color(0x14FFFFFF)
        val Primary400 = Color(0xFF84858D)
        val Primary500 = Color(0xFF4F505A)
        val Primary700 = Color(0xFF1E1F22)
        val Red400 = Color(0xFFDA3E44)
        val SliderTrackBackground = Color(0xFF474851)
        val SpineDefault = Color(0xFF474851)
        val StatusPositive = Color(0xFF3D9E60)
        val StatusSpeaking = Color(0xFF3D9E60)
        val TextBrand = Color(0xFF798DF9)
        val TextDefault = Color(0xFFEFEFF1)
        val TextFeedbackCritical = Color(0xFFF87E7A)
        val TextFeedbackPositive = Color(0xFF5EB479)
        val TextFeedbackWarning = Color(0xFFEA9800)
        val TextLink = Color(0xFF4D96EE)
        val TextMuted = Color(0xFF96979E)
        val TextStrong = Color(0xFFFBFBFB)
        val TextSubtle = Color(0xFFABACB2)
        val UserProfileBorder = Color(0x1F94949C)
        val UserProfileNoteBackgroundFocus = Color(0xFF121214)
        val UserProfileOverlayBackground = Color(0xFF2C2D32)
        val UserProfileOverlayBackgroundHover = Color(0x1F94949C)
        val UserProfileToolbarBackground = Color(0xFF2C2D32)
        val UserProfileToolbarBorder = Color(0x0A999999)
        val White = Color(0xFFFFFFFF)
        val Yellow260 = Color(0xFFFFBF4A)
        val Yellow300 = Color(0xFFFDB833)
        val StatusDotOnline = Color(0xFF23A55A)
        val StatusDotIdle = Color(0xFFF0B232)
        val StatusDotDnd = Color(0xFFF23F43)
        val StatusDotOffline = Color(0xFF80848E)

        val BackgroundPrimary = ChatBackgroundDefault
        val BackgroundSecondary = BackgroundBaseLower
        val BackgroundTertiary = BackgroundBaseLowest
        val BackgroundMessageHover = InteractiveBackgroundHover
        val ModalSurface = BackgroundSurfaceHigh
    }
}
