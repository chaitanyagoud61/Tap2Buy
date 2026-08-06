package `in`.chaitanya.tap2buy.data.network

import `in`.chaitanya.tap2buy.data.loginData.LoginRequest
import javax.inject.Inject

class ApiRepository @Inject constructor(private val apiService: ApiService)  {

    suspend fun getHomeScreenData() = apiService.getHomeScreenData()

    suspend fun login(request: LoginRequest) = apiService.login(request)
}
