package `in`.chaitanya.tap2buy.presentation

import android.widget.Toast
import androidx.compose.animation.animateColor
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateDp
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateValue
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.updateTransition
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import `in`.chaitanya.tap2buy.R
import `in`.chaitanya.tap2buy.data.loginData.LoginResponse
import `in`.chaitanya.tap2buy.domain.ApiResponseHandler
import `in`.chaitanya.tap2buy.domain.FragmentsDatapasing
import `in`.chaitanya.tap2buy.domain.UserSendingData
import `in`.chaitanya.tap2buy.ui.theme.BLACK
import `in`.chaitanya.tap2buy.ui.theme.DARK_BLUE_GRAY
import `in`.chaitanya.tap2buy.ui.theme.ERROR_RED
import `in`.chaitanya.tap2buy.ui.theme.GREEN
import `in`.chaitanya.tap2buy.ui.theme.WHITE
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

// dummyjson's seeded test account — swap for real form input.
private const val DEMO_USERNAME = "emilys"
private const val DEMO_PASSWORD = "emilyspass"

private val BUTTON_HEIGHT = 50.dp

@Composable
fun Login(viewModel: LoginViewModel = hiltViewModel()) {

    val context = LocalContext.current.applicationContext
    val loginstateData by viewModel.loginState.collectAsStateWithLifecycle()

    // The request state IS the animation state — no separate isClicked to drift out of sync.
    val isLoading = loginstateData is ApiResponseHandler.Loading

    val updateTransition = updateTransition(
        targetState = isLoading,
        label = "Loading check"
    )

    // Width shrinks to the height while loading, so the pill becomes a circle.
    val buttonWidth by updateTransition.animateDp(label = "width") { loading ->
        if (loading) BUTTON_HEIGHT else 200.dp
    }

    // M3's default button shape is a full pill (50% corners). Animate the radius so it
    // starts as an ordinary button and only rounds up once clicked.
    val buttonCorner by updateTransition.animateDp(label = "corner") { loading ->
        if (loading) BUTTON_HEIGHT / 2 else 12.dp
    }

    val buttonColor by updateTransition.animateColor(label = "color") { loading ->
        if (loading) GREEN else BLACK
    }

    Scaffold() { innerpadding ->

        Column(
            modifier = Modifier
                .padding(innerpadding)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Button(
                modifier = Modifier
                    .width(buttonWidth)
                    .height(BUTTON_HEIGHT),
                enabled = !isLoading,
                shape = RoundedCornerShape(buttonCorner),
                colors = ButtonDefaults.buttonColors(
                    containerColor = buttonColor,
                    disabledContainerColor = buttonColor
                ),
                // Default content padding is 24.dp a side — nothing would fit in the
                // 50.dp circle, so drop it while loading.
                contentPadding = if (isLoading) {
                    PaddingValues(0.dp)
                } else {
                    ButtonDefaults.ContentPadding
                },
                onClick = { viewModel.login(DEMO_USERNAME, DEMO_PASSWORD) }) {

                if (isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        color = WHITE,
                        strokeWidth = 2.dp
                    )
                } else {
                    Text(text = "Submit", color = WHITE)
                }
            }

            Spacer(Modifier.height(16.dp))

            Text(
                text = when (val data = loginstateData) {
                    ApiResponseHandler.Idle -> "Tap to sign in"
                    ApiResponseHandler.Loading -> "Loading..."
                    is ApiResponseHandler.Success -> {

                        UserSendingData(FragmentsDatapasing()).sendDataToDestination("").ifEmpty {
                            Toast.makeText(context, "Empty data", Toast.LENGTH_LONG).show()
                            " "
                        }
                    }
                    is ApiResponseHandler.Error -> data.exception
                }
            )

            if(isLoading){
                val list = listOf("enmovil", "android")
                LazyColumn(){
                    items(list){items->
                        Text(text = "${items}")
                    }
                }
            }

        }
    }

}