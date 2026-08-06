package `in`.chaitanya.tap2buy.data.network

import `in`.chaitanya.tap2buy.data.homeScreenData.HomeScreenDataClass
import `in`.chaitanya.tap2buy.data.loginData.LoginRequest
import `in`.chaitanya.tap2buy.data.loginData.LoginResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {

    @GET("products")
    suspend fun getHomeScreenData(): Response<HomeScreenDataClass>

    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>
}
