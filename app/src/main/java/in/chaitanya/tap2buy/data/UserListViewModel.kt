package `in`.chaitanya.tap2buy.data

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import javax.inject.Inject

@HiltViewModel
class UserListViewModel @Inject constructor(val apiService: ApiService): ViewModel() {

    val _userList = MutableStateFlow<UserResponsehandling<UserData>>(UserResponsehandling.Loading)
    val userList: StateFlow<UserResponsehandling<UserData>> = _userList



    fun getData(){

        viewModelScope.launch {
            apiService.getUsers().runCatching {

                if(this.isSuccessful){
                    this.body()?: throw Exception("Empty response")
                }else{
                    throw Exception(this.errorBody().toString())
                }
            }.fold(
                onFailure = {exception -> _userList.value = UserResponsehandling.Error(exception.message.toString())},
                onSuccess = {response-> _userList.value = UserResponsehandling.Response(response)}
            )

        }
    }
}