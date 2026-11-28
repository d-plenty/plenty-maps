package family.plenty.maps.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import family.plenty.maps.ui.components.PlentyTopBar
import family.plenty.maps.ui.theme.LocalPlentyColors

/** Stand-in for screens still being built. None of these ship in a release. */
@Composable
fun ComingTogetherScreen(name: String, onBack: () -> Unit) {
    Column(Modifier.fillMaxSize().background(LocalPlentyColors.current.ground).statusBarsPadding()) {
        PlentyTopBar(name.replaceFirstChar { it.uppercase() }, onBack)
        Text("This screen is being built.", style = MaterialTheme.typography.bodyLarge, modifier = Modifier.padding(24.dp))
    }
}

/** The Saved tab (Home and Work, lists, tracks) – being built. */
@Composable
fun SavedTab(onOpen: (String) -> Unit) {
    Column(Modifier.fillMaxSize().background(LocalPlentyColors.current.ground).statusBarsPadding()) {
        PlentyTopBar("Saved", null)
        Text("Your Home, Work, lists and tracks will be here.", style = MaterialTheme.typography.bodyLarge, modifier = Modifier.padding(24.dp))
    }
}
