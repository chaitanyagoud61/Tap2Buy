package `in`.chaitanya.tap2buy.domain

sealed class ApiResponseHandler<out T> {

    data class Success<out T>(val data:T): ApiResponseHandler<T>()
    // `Error<String>` declared a type parameter *named* String that shadowed
    // kotlin.String, so `exception` came out as a type variable, not text.
    data class Error(val exception: String): ApiResponseHandler<Nothing>()
    object Loading: ApiResponseHandler<Nothing>()

    /** Nothing requested yet — the resting state of a form. */
    object Idle: ApiResponseHandler<Nothing>()
}