package `in`.chaitanya.tap2buy.data

sealed class UserResponsehandling<out T>(){


    data class Response<out T>(val data :T): UserResponsehandling<T>()
    data class Error(val exception: String): UserResponsehandling<Nothing>()
    object Loading: UserResponsehandling<Nothing>()
}
