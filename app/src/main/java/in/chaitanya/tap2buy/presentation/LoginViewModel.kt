package `in`.chaitanya.tap2buy.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import `in`.chaitanya.tap2buy.data.loginData.LoginRequest
import `in`.chaitanya.tap2buy.data.loginData.LoginResponse
import `in`.chaitanya.tap2buy.data.network.ApiRepository
import `in`.chaitanya.tap2buy.domain.ApiResponseHandler
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val repository: ApiRepository
) : ViewModel() {

    private val _loginState =
        MutableStateFlow<ApiResponseHandler<LoginResponse>>(ApiResponseHandler.Idle)
    val loginState: StateFlow<ApiResponseHandler<LoginResponse>> = _loginState.asStateFlow()

    fun login(username: String, password: String) {
        // Guard against a second tap while the first request is still in flight.
        if (_loginState.value is ApiResponseHandler.Loading) return

        _loginState.value = ApiResponseHandler.Loading

        viewModelScope.launch {
            delay(1000)
            _loginState.value = runCatching {
                repository.login(LoginRequest(username.trim(), password))
            }.fold(
                onSuccess = { response ->
                    val body = response.body()
                    when {
                        response.isSuccessful && body != null ->
                            ApiResponseHandler.Success(body)

                        // dummyjson answers bad credentials with 400
                        response.code() == 400 || response.code() == 401 ->
                            ApiResponseHandler.Error("Invalid username or password")

                        else ->
                            ApiResponseHandler.Error("Login failed (HTTP ${response.code()})")
                    }
                },
                onFailure = { throwable ->
                    ApiResponseHandler.Error(throwable.message ?: "Network error")
                }
            )
        }
    }

    /** Drop an error so the form goes back to its resting state once the user edits a field. */
    fun clearError() {
        if (_loginState.value is ApiResponseHandler.Error) {
            _loginState.value = ApiResponseHandler.Idle
        }
    }
}
