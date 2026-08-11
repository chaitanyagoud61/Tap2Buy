package `in`.chaitanya.tap2buy.presentation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColor
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.updateTransition
import androidx.compose.animation.expandVertically
import androidx.compose.animation.scaleIn
import androidx.compose.animation.slideInHorizontally
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.BiasAlignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import `in`.chaitanya.tap2buy.R
import `in`.chaitanya.tap2buy.ui.theme.BLACK
import `in`.chaitanya.tap2buy.ui.theme.ORANGE
import `in`.chaitanya.tap2buy.ui.theme.RED
import `in`.chaitanya.tap2buy.ui.theme.WHITE
import kotlinx.coroutines.delay

@Preview
@Composable
fun Login() {

    // Starts false so the first composition has something to animate *to*.
    // Plain remember, not rememberSaveable: a restored `true` would skip the enter again.
    val isVisible = remember { mutableStateOf(false) }
    val redVerticalGradient = Brush.verticalGradient(listOf(RED, ORANGE))
    var changeBackgorundUsingAnimation by rememberSaveable() { mutableStateOf(false) }

    val progress by animateFloatAsState(
        targetValue = if (changeBackgorundUsingAnimation) 1f else 0f,
        animationSpec = tween(durationMillis = 500),
        label = "backgroundTransition"
    )

    val animatedBrush = Brush.verticalGradient(
        colors = listOf(
            lerp(RED, WHITE, progress),
            lerp(ORANGE, WHITE, progress)
        )
    )


    val tintAndBrush = Brush.verticalGradient(
        colors = listOf(
            lerp(WHITE, RED, progress),
            lerp(WHITE, ORANGE, progress)
        )
    )


    LaunchedEffect(Unit) {

        isVisible.value = true      // false -> true is what triggers the enter animation
        delay(4000)                 // 2s enter + 2s on screen
        isVisible.value = false
        delay((1000))
        changeBackgorundUsingAnimation = true
    }
    // -1f = top, 0f = centre. Animating the alignment moves the logo on its own clock
    // instead of snapping when the bottom section takes or releases layout space.
    val logoBias by animateFloatAsState(
        targetValue = if (isVisible.value) -0.35f else 0f,
        animationSpec = tween(durationMillis = 1500),
        label = "logoPosition"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(animatedBrush)
            .navigationBarsPadding() // Respects bottom system gesture bar
    ) {
        // 1. Logo — rides up when the bottom views appear, drifts back to centre when they go.
        Row(
                modifier = Modifier.align(BiasAlignment(0f, logoBias)),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Icon(
                    painter = painterResource(R.drawable.enmovil),
                    contentDescription = "Logo",
                    tint = WHITE,
                    modifier = Modifier
                        .size(30.dp)
                        .padding(end = 5.dp)
                        .graphicsLayer(alpha = 0.99f)
                        .drawWithContent {
                            drawContent()
                            drawRect(
                                brush = tintAndBrush,
                                blendMode = BlendMode.SrcIn
                            )
                        },
                )
                Text(
                    text = "Enmovil",
                    color = WHITE,
                    style = TextStyle(
                        brush = tintAndBrush,
                        fontWeight = FontWeight.Bold,
                        fontSize = 30.sp
                    )
                )
            }

        // 2. Bottom views — pinned to the bottom, so showing/hiding them no longer
        // resizes anything the logo depends on.
        AnimatedVisibility(
            visible = isVisible.value,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 24.dp),
            // { it } is the section's own height, so it slides its full height downwards.
            enter = slideInVertically(
                initialOffsetY = { it },
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessLow
                )
            ) + slideInHorizontally(
                initialOffsetX = { it / 2 },
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessLow
                )
            ) + fadeIn(
                animationSpec = tween(600)
            ),
            exit = slideOutVertically(animationSpec = tween(1000)) { it } +
                    fadeOut(animationSpec = tween(1000))
        ) {
            BottomScetion()
        }
    }
}

@Composable
fun BottomScetion() {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "By tapping on Create Account or Sign In, you agree \n " +
                    "to our Terms. Learn how we process your data \n " +
                    "in our Privacy Policy and Cookies Policy",
            color = WHITE,
            modifier = Modifier.align(Alignment.CenterHorizontally),
            style = TextStyle(
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp
            ),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(25.dp))
        Button(
            onClick = {}, modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .width(250.dp),
            colors = ButtonDefaults.buttonColors(containerColor = WHITE)
        ) {
            Text(text = "Create Account", color = BLACK)
        }

        Spacer(modifier = Modifier.height(5.dp))
        Button(
            onClick = {}, modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .width(250.dp),
            colors = ButtonDefaults.buttonColors(containerColor = WHITE)
        ) {
            Text(text = "Continue", color = BLACK)
        }
    }
}