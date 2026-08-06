package `in`.chaitanya.tap2buy.presentation

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import `in`.chaitanya.tap2buy.ui.theme.BLACK
import `in`.chaitanya.tap2buy.ui.theme.DARK_BLUE_GRAY
import `in`.chaitanya.tap2buy.ui.theme.WHITE

/**
 * The wave from the old Canvas path, expressed as a clip shape: a filled block whose
 * bottom edge is the curve. Coordinates are fractions of the given size, so it scales
 * with whatever it clips instead of being fixed pixels.
 */
val WavyBottomShape = GenericShape { size, _ ->
    val w = size.width
    val h = size.height

    moveTo(0f, 0f)
    lineTo(w, 0f)
    lineTo(w, h * 0.80f)

    quadraticTo(w * 0.82f, h * 0.60f, w * 0.62f, h * 0.82f)
    quadraticTo(w * 0.45f, h * 1.00f, w * 0.30f, h * 0.78f)
    quadraticTo(w * 0.14f, h * 0.60f, 0f, h * 0.88f)

    close()
}

@Preview
@Composable
fun CurvedPathInColumn() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BLACK),   // shows through the cut-away under the wave
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // clip before background, or the fill is drawn before the shape is applied
        // and you get a plain rectangle.
        Column(modifier = Modifier.weight(0.5f)
            .fillMaxWidth()
            .clip(WavyBottomShape)
            .background(WHITE)) { }

        Column(modifier = Modifier.weight(0.5f)
            .fillMaxWidth()
            .background(BLACK)) { }

    }
}



