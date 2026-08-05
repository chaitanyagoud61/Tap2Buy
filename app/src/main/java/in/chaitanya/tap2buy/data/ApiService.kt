package `in`.chaitanya.tap2buy.data

import retrofit2.Response
import retrofit2.http.GET

interface ApiService {

    @GET("users")
    suspend fun getUsers(): Response<UserData>
}
