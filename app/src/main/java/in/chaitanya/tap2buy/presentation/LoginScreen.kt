package `in`.chaitanya.tap2buy.presentation

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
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
import androidx.compose.ui.platform.LocalFocusManager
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
import `in`.chaitanya.tap2buy.data.loginData.LoginResponse
import `in`.chaitanya.tap2buy.domain.ApiResponseHandler
import `in`.chaitanya.tap2buy.ui.theme.BLACK
import `in`.chaitanya.tap2buy.ui.theme.DARK_BLUE_GRAY
import `in`.chaitanya.tap2buy.ui.theme.ERROR_RED
import `in`.chaitanya.tap2buy.ui.theme.WHITE

@Composable
fun Login(viewModel: LoginViewModel = hiltViewModel()) {

    val loginState by viewModel.loginState.collectAsStateWithLifecycle()

    val CurvedBottomShape = GenericShape { size, _ ->
        moveTo(0f, 0f)
        lineTo(size.width, 0f)
        lineTo(size.width, size.height * 0.7f)

        quadraticTo(
            size.width / 2f, size.height, // Curve control point (pulls curve down)
            0f, size.height * 0.7f         // End point
        )
        close()
    }

    Scaffold() { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(BLACK)
        ) {

            Box(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxWidth()
                    .weight(1f)
                    .clip(CurvedBottomShape)
                    .background(DARK_BLUE_GRAY)
            ) {

            }

            LoginCardDesign(
                modifier = Modifier.weight(0.7f),
                loginState = loginState,
                onSubmit = viewModel::login,
                onEdit = viewModel::clearError
            )

        }

    }
}

@Composable
fun LoginCardDesign(
    modifier: Modifier,
    loginState: ApiResponseHandler<LoginResponse>,
    onSubmit: (username: String, password: String) -> Unit,
    onEdit: () -> Unit = {}
) {

    var username by rememberSaveable { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by rememberSaveable { mutableStateOf(false) }

    val isLoading = loginState is ApiResponseHandler.Loading
    val canSubmit = username.isNotBlank() && password.isNotBlank() && !isLoading
    val focusManager = LocalFocusManager.current

    val submit = {
        focusManager.clearFocus()
        onSubmit(username, password)
    }

    // TextFieldColors' constructor requires all ~25 color slots with no defaults,
    // so go through the defaults factory and override only what changes.
    val fieldColors = OutlinedTextFieldDefaults.colors(
        focusedContainerColor = WHITE,
        unfocusedContainerColor = WHITE,
        focusedTextColor = BLACK,
        unfocusedTextColor = BLACK,
        focusedLabelColor = BLACK,
        unfocusedLabelColor = DARK_BLUE_GRAY,
        cursorColor = BLACK,
        focusedBorderColor = DARK_BLUE_GRAY,
        unfocusedBorderColor = WHITE
    )

    Card(
        colors = CardDefaults.cardColors(containerColor = BLACK),
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 20.dp, start = 20.dp, end = 20.dp),


        ) {

        // Column, not Box: a Box stacks its children on top of each other, so the two
        // fields and the button would have been drawn over one another.
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(start = 16.dp, end = 16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {


            OutlinedTextField(
                value = username,
                onValueChange = { username = it; onEdit() },
                label = { Text("Username") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Next
                ),
                keyboardActions = KeyboardActions(
                    onNext = { focusManager.moveFocus(FocusDirection.Down) }
                ),
                modifier = Modifier.fillMaxWidth(),
                colors = fieldColors
            )

            Spacer(Modifier.height(16.dp))

            OutlinedTextField(
                value = password,
                onValueChange = { password = it; onEdit() },
                label = { Text("Password") },
                singleLine = true,
                visualTransformation = if (passwordVisible) {
                    VisualTransformation.None
                } else {
                    PasswordVisualTransformation()
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password,
                    imeAction = ImeAction.Done
                ),
                keyboardActions = KeyboardActions(
                    onDone = { if (canSubmit) submit() }
                ),
                trailingIcon = {
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        EyeIcon(
                            open = passwordVisible,
                            tint = BLACK,
                            contentDescription = if (passwordVisible) {
                                "Hide password"
                            } else {
                                "Show password"
                            }
                        )
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = fieldColors
            )

            if (loginState is ApiResponseHandler.Error) {
                Spacer(Modifier.height(8.dp))
                Text(
                    text = loginState.exception,
                    style = TextStyle(color = ERROR_RED, fontWeight = FontWeight.Medium)
                )
            }

            Spacer(Modifier.height(24.dp))

            Button(
                onClick = submit,
                enabled = canSubmit,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = DARK_BLUE_GRAY,
                    contentColor = WHITE,
                    disabledContainerColor = DARK_BLUE_GRAY.copy(alpha = 0.4f),
                    disabledContentColor = WHITE.copy(alpha = 0.5f)
                )
            ) {
                if (isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        color = WHITE,
                        strokeWidth = 2.dp
                    )
                } else {
                    Text(
                        "Submit",
                        style = TextStyle(color = WHITE, fontWeight = FontWeight.Bold)
                    )
                }
            }
        }
    }

}

@Composable
private fun EyeIcon(
    open: Boolean,
    tint: Color,
    contentDescription: String,
    modifier: Modifier = Modifier
) {
    Canvas(
        modifier = modifier
            .size(24.dp)
            .semantics { this.contentDescription = contentDescription }
    ) {
        val w = size.width
        val h = size.height
        val lens = Path().apply {
            moveTo(w * 0.08f, h * 0.5f)
            quadraticTo(w * 0.5f, h * 0.14f, w * 0.92f, h * 0.5f)
            quadraticTo(w * 0.5f, h * 0.86f, w * 0.08f, h * 0.5f)
            close()
        }
        drawPath(path = lens, color = tint, style = Stroke(width = w * 0.08f))
        drawCircle(color = tint, radius = w * 0.13f, center = Offset(w * 0.5f, h * 0.5f))

        if (!open) {
            drawLine(
                color = tint,
                start = Offset(w * 0.16f, h * 0.84f),
                end = Offset(w * 0.84f, h * 0.16f),
                strokeWidth = w * 0.09f,
                cap = StrokeCap.Round
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun LoginPreview() {
    // Previews the card only — Login() needs a Hilt ViewModel, which previews can't build.
    LoginCardDesign(
        modifier = Modifier,
        loginState = ApiResponseHandler.Idle,
        onSubmit = { _, _ -> }
    )
}