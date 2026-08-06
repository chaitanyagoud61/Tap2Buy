package `in`.chaitanya.tap2buy.presentation

import androidx.compose.animation.animateColor
import androidx.compose.animation.core.animateDp
import androidx.compose.animation.core.updateTransition
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import `in`.chaitanya.tap2buy.ui.theme.BLACK
import `in`.chaitanya.tap2buy.ui.theme.DARK_BLUE_GRAY

@Preview
@Composable
fun CustomsubmitButton() {

    var isClicked by rememberSaveable() { mutableStateOf(false) }

    val buttonTransition = updateTransition(
        targetState = isClicked,
        label = "Button to Loader"
    )

    // `by`, not `=`: animate* returns State<T>, and the modifiers want the value.
    val buttonColor by buttonTransition.animateColor(label = "color") { isclick ->
        if (isclick) DARK_BLUE_GRAY else BLACK
    }

    val size by buttonTransition.animateDp(label = "size") { isclick ->
        if (isclick) 50.dp else 120.dp
    }

    val corner by buttonTransition.animateDp(label = "corner") { isclick ->
        if (isclick) 100.dp else 20.dp
    }

    Column(
        modifier = Modifier.padding(10.dp),
        horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally,
        verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center
    ) {

        Button(
            modifier = Modifier.size(size),
            shape = RoundedCornerShape(corner),
            colors = ButtonDefaults.buttonColors(containerColor = buttonColor),
            onClick = { isClicked = !isClicked }
        ) {
            Text(text = if(isClicked) "Loader" else "Submit")
        }
    }
}