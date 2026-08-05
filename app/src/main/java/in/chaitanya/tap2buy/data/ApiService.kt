package `in`.chaitanya.tap2buy.data

import `in`.chaitanya.tap2buy.data.fakegps.fakeproducts
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("users")
    suspend fun getUsers(): Response<UserData>

    //@GET("https://api.escuelajs.co/api/v1/products")
    @GET("https://api.escuelajs.co/api/v1/products")
    suspend fun getUsers(
        @Query("offset") page:Int,
        @Query("limit") size:Int
    ):Response<fakeproducts>
}
