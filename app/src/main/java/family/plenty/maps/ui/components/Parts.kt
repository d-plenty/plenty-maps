package family.plenty.maps.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import family.plenty.maps.ui.theme.LocalPlentyColors

/** The folded-map logo, drawn so it stays sharp at any size. */
@Composable
fun PlentyLogo(size: Dp = 30.dp) {
    Canvas(Modifier.size(size)) {
        val s = this.size.width / 108f
        drawRoundRect(Color(0xFF37653F), cornerRadius = androidx.compose.ui.geometry.CornerRadius(28 * s))
        val map = Path().apply {
            moveTo(16 * s, 30 * s); lineTo(40 * s, 22 * s); lineTo(66 * s, 30 * s); lineTo(92 * s, 22 * s)
            lineTo(92 * s, 88 * s); lineTo(66 * s, 96 * s); lineTo(40 * s, 88 * s); lineTo(16 * s, 96 * s); close()
        }
        drawPath(map, Color(0xFFF3F6F1))
        drawLine(Color(0xFFC9D6C7), Offset(40 * s, 22 * s), Offset(40 * s, 88 * s), 3 * s)
        drawLine(Color(0xFFC9D6C7), Offset(66 * s, 30 * s), Offset(66 * s, 96 * s), 3 * s)
        listOf(30f to 70f, 44f to 62f, 58f to 60f).forEach { (x, y) -> drawCircle(Color(0xFFE8835F), 4 * s, Offset(x * s, y * s)) }
        val pin = Path().apply {
            moveTo(76 * s, 74 * s); cubicTo(76 * s, 74 * s, 63 * s, 62 * s, 63 * s, 52 * s)
            cubicTo(63 * s, 44.8f * s, 68.8f * s, 39 * s, 76 * s, 39 * s); cubicTo(83.2f * s, 39 * s, 89 * s, 44.8f * s, 89 * s, 52 * s)
            cubicTo(89 * s, 62 * s, 76 * s, 74 * s, 76 * s, 74 * s); close()
        }
        drawPath(pin, Color(0xFF37653F))
        drawCircle(Color(0xFFF3F6F1), 5 * s, Offset(76 * s, 52 * s))
    }
}

/** Floating search bar on the map (tap to open search). */
@Composable
fun SearchPill(placeholder: String, onClick: () -> Unit, onVoice: (() -> Unit)?, modifier: Modifier = Modifier) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(28.dp),
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = 4.dp,
        modifier = modifier.fillMaxWidth().height(56.dp),
    ) {
        Row(Modifier.padding(start = 14.dp, end = 4.dp), verticalAlignment = Alignment.CenterVertically) {
            PlentyLogo(30.dp)
            Spacer(Modifier.width(12.dp))
            Text(placeholder, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.weight(1f))
            if (onVoice != null) IconButton(onClick = onVoice) { Icon(Icons.Rounded.Mic, contentDescription = "Search by voice") }
        }
    }
}

/** A white floating chip with an icon, for the category row. */
@Composable
fun MapChip(icon: ImageVector, label: String, onClick: () -> Unit) {
    Surface(onClick = onClick, shape = RoundedCornerShape(18.dp), color = MaterialTheme.colorScheme.surface, shadowElevation = 2.dp) {
        Row(Modifier.height(36.dp).padding(start = 10.dp, end = 14.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, null, Modifier.size(18.dp), tint = MaterialTheme.colorScheme.primary)
            Spacer(Modifier.width(6.dp))
            Text(label, style = MaterialTheme.typography.labelMedium, maxLines = 1)
        }
    }
}

@Composable
fun ChipRow(content: @Composable RowScope.() -> Unit) {
    Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(horizontal = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp), content = content)
}

/** Round floating map button (layers, compass, my location). */
@Composable
fun RoundMapButton(icon: ImageVector, label: String, size: Dp = 48.dp, tint: Color = MaterialTheme.colorScheme.onSurface, onClick: () -> Unit) {
    // Settings › Accessibility › Bigger map buttons.
    val shown = if (family.plenty.maps.data.Live.bigButtons) size * 1.25f else size
    Surface(onClick = onClick, shape = CircleShape, color = MaterialTheme.colorScheme.surface, shadowElevation = 4.dp, modifier = Modifier.size(shown)) {
        Box(contentAlignment = Alignment.Center) { Icon(icon, contentDescription = label, tint = tint) }
    }
}

/** The big green action (Directions, Start). */
@Composable
fun BigAction(icon: ImageVector, label: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Surface(onClick = onClick, shape = RoundedCornerShape(18.dp), color = MaterialTheme.colorScheme.primary, shadowElevation = 4.dp, modifier = modifier.height(56.dp)) {
        Row(Modifier.padding(start = 16.dp, end = 20.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, null, tint = MaterialTheme.colorScheme.onPrimary)
            Spacer(Modifier.width(8.dp))
            Text(label, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onPrimary)
        }
    }
}

/** Pill-shaped action used on place cards and results (Directions, Save, Share...). */
@Composable
fun ActionPill(icon: ImageVector, label: String, filled: Boolean = false, onClick: () -> Unit) {
    val c = MaterialTheme.colorScheme
    if (filled) {
        Button(onClick = onClick, contentPadding = PaddingValues(horizontal = 16.dp), modifier = Modifier.height(40.dp)) {
            Icon(icon, null, Modifier.size(18.dp)); Spacer(Modifier.width(6.dp)); Text(label, style = MaterialTheme.typography.labelLarge)
        }
    } else {
        OutlinedButton(onClick = onClick, contentPadding = PaddingValues(horizontal = 16.dp), modifier = Modifier.height(40.dp),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = c.primary)) {
            Icon(icon, null, Modifier.size(18.dp)); Spacer(Modifier.width(6.dp)); Text(label, style = MaterialTheme.typography.labelLarge)
        }
    }
}

@Composable
fun PrimaryButton(label: String, onClick: () -> Unit, modifier: Modifier = Modifier, icon: ImageVector? = null, color: Color = MaterialTheme.colorScheme.primary) {
    Button(onClick = onClick, modifier = modifier.fillMaxWidth().heightIn(min = 52.dp), shape = RoundedCornerShape(26.dp),
        colors = ButtonDefaults.buttonColors(containerColor = color)) {
        if (icon != null) { Icon(icon, null, Modifier.size(20.dp)); Spacer(Modifier.width(8.dp)) }
        Text(label, style = MaterialTheme.typography.labelLarge)
    }
}

@Composable
fun SecondaryButton(label: String, onClick: () -> Unit, modifier: Modifier = Modifier, icon: ImageVector? = null) {
    OutlinedButton(onClick = onClick, modifier = modifier.fillMaxWidth().heightIn(min = 52.dp), shape = RoundedCornerShape(26.dp)) {
        if (icon != null) { Icon(icon, null, Modifier.size(20.dp)); Spacer(Modifier.width(8.dp)) }
        Text(label, style = MaterialTheme.typography.labelLarge)
    }
}

/** Top bar for full screens: back arrow, title, optional subtitle and actions. */
@Composable
fun PlentyTopBar(title: String, onBack: (() -> Unit)?, subtitle: String? = null, actions: @Composable RowScope.() -> Unit = {}) {
    Row(Modifier.fillMaxWidth().height(64.dp).padding(horizontal = 6.dp), verticalAlignment = Alignment.CenterVertically) {
        if (onBack != null) IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Rounded.ArrowBack, "Back") } else Spacer(Modifier.width(10.dp))
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.headlineSmall, maxLines = 1, overflow = TextOverflow.Ellipsis)
            if (subtitle != null) Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        actions()
    }
}

/** Small green uppercase heading above a group. */
@Composable
fun GroupHeader(text: String) {
    Text(text.uppercase(), style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
        color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(start = 16.dp, top = 18.dp, bottom = 6.dp))
}

/** A white rounded card holding rows. */
@Composable
fun Group(modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    Surface(shape = RoundedCornerShape(20.dp), color = MaterialTheme.colorScheme.surface,
        modifier = modifier.padding(horizontal = 12.dp).fillMaxWidth().border(1.dp, LocalPlentyColors.current.line, RoundedCornerShape(20.dp))) {
        Column { content() }
    }
}

/** Icon in a soft tinted circle, as used on rows. */
@Composable
fun RowIcon(icon: ImageVector, tint: Color = MaterialTheme.colorScheme.primary, background: Color = LocalPlentyColors.current.tint) {
    Box(Modifier.size(40.dp).clip(CircleShape).background(background), contentAlignment = Alignment.Center) {
        Icon(icon, null, tint = tint, modifier = Modifier.size(21.dp))
    }
}

/** The default right-hand side of a [ListRow]: a chevron, shown only when the row does something. */
val Chevron: @Composable () -> Unit = { Icon(Icons.AutoMirrored.Rounded.KeyboardArrowRight, null, tint = MaterialTheme.colorScheme.outline) }

/** A row: optional icon, title, optional summary, and whatever goes on the right (a chevron if it can be tapped). */
@Composable
fun ListRow(
    title: String,
    summary: String? = null,
    icon: ImageVector? = null,
    divider: Boolean = true,
    enabled: Boolean = true,
    onClick: (() -> Unit)? = null,
    trailing: (@Composable () -> Unit)? = Chevron,
    /** A picture (like a project's logo) instead of [icon]. */
    logo: Int? = null,
) {
    // Rows that only show information don't get a chevron, so they don't look like buttons.
    val trailing = if (trailing === Chevron && (onClick == null || !enabled)) null else trailing
    val mod = if (onClick != null && enabled) Modifier.clickable(onClick = onClick) else Modifier
    Column(mod.fillMaxWidth()) {
        Row(Modifier.fillMaxWidth().heightIn(min = 56.dp).padding(horizontal = 16.dp, vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
            if (logo != null) {
                androidx.compose.foundation.Image(androidx.compose.ui.res.painterResource(logo), null, Modifier.size(36.dp))
                Spacer(Modifier.width(14.dp))
            } else if (icon != null) { RowIcon(icon); Spacer(Modifier.width(14.dp)) }
            Column(Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium),
                    color = if (enabled) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant)
                if (summary != null) Text(summary, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            if (trailing != null) { Spacer(Modifier.width(12.dp)); trailing() }
        }
        if (divider) Box(Modifier.fillMaxWidth().height(1.dp).background(LocalPlentyColors.current.line))
    }
}

/** A row with an on/off switch; the whole row toggles. */
@Composable
fun SwitchRow(title: String, checked: Boolean, onChange: (Boolean) -> Unit, summary: String? = null, icon: ImageVector? = null, divider: Boolean = true) {
    Column(Modifier.fillMaxWidth().clickable(role = Role.Switch) { onChange(!checked) }) {
        Row(Modifier.fillMaxWidth().heightIn(min = 56.dp).padding(horizontal = 16.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
            if (icon != null) { RowIcon(icon); Spacer(Modifier.width(14.dp)) }
            Column(Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium))
                if (summary != null) Text(summary, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Spacer(Modifier.width(12.dp))
            Switch(checked = checked, onCheckedChange = null, colors = SwitchDefaults.colors())
        }
        if (divider) Box(Modifier.fillMaxWidth().height(1.dp).background(LocalPlentyColors.current.line))
    }
}

/** One choice in a group of radio options. */
@Composable
fun RadioRow(title: String, selected: Boolean, onSelect: () -> Unit, summary: String? = null, divider: Boolean = true) {
    Column(Modifier.fillMaxWidth().clickable(role = Role.RadioButton, onClick = onSelect)) {
        Row(Modifier.fillMaxWidth().heightIn(min = 52.dp).padding(horizontal = 12.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            RadioButton(selected = selected, onClick = null)
            Spacer(Modifier.width(10.dp))
            Column(Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.bodyLarge)
                if (summary != null) Text(summary, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        if (divider) Box(Modifier.fillMaxWidth().height(1.dp).background(LocalPlentyColors.current.line))
    }
}

/** The grab handle at the top of a bottom sheet. */
@Composable
fun SheetHandle() {
    Box(Modifier.fillMaxWidth().padding(top = 8.dp, bottom = 8.dp), contentAlignment = Alignment.Center) {
        Box(Modifier.width(36.dp).height(4.dp).clip(RoundedCornerShape(2.dp)).background(Color(0xFFC8CCC6)))
    }
}

/** A soft green note, e.g. "Searches never leave this phone". */
@Composable
fun PrivacyNote(icon: ImageVector, text: String, modifier: Modifier = Modifier) {
    Row(modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp)).background(LocalPlentyColors.current.tint).padding(14.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        Icon(icon, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
        Text(text, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onPrimaryContainer)
    }
}

