package `in`.chaitanya.tap2buy.presentation

import androidx.compose.animation.animateColor
import androidx.compose.animation.core.animateDp
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.updateTransition
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import `in`.chaitanya.tap2buy.ui.theme.BLACK
import `in`.chaitanya.tap2buy.ui.theme.DARK_BLUE_GRAY

@Composable
fun TransitionDemo() {

    var isExpanded by remember { mutableStateOf(false) }

    // One Transition owns the state; every animate* below reads the same target,
    // so the four properties start, run and finish together.
    val transition = updateTransition(targetState = isExpanded, label = "box")

    val boxSize by transition.animateDp(label = "size") { expanded ->
        if (expanded) 220.dp else 120.dp
    }
    val corner by transition.animateDp(label = "corner") { expanded ->
        if (expanded) 40.dp else 8.dp
    }
    val rotation by transition.animateFloat(label = "rotation") { expanded ->
        if (expanded) 45f else 0f
    }
    val color by transition.animateColor(label = "color") { expanded ->
        if (expanded) DARK_BLUE_GRAY else BLACK
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(24.dp))

        Column(
            modifier = Modifier
                .size(boxSize)
                .rotate(rotation)
                .clip(RoundedCornerShape(corner))
                .background(color)
                .clickable { isExpanded = !isExpanded }
        ) { }

        Spacer(Modifier.height(24.dp))

        Text(text = if (isExpanded) "Tap to shrink" else "Tap to expand")
    }
}

@Preview(showBackground = true)
@Composable
fun TransitionDemoPreview() {
    TransitionDemo()
}
