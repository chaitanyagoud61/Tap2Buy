package `in`.chaitanya.tap2buy.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import `in`.chaitanya.tap2buy.data.UserListViewModel
import `in`.chaitanya.tap2buy.data.UserResponsehandling

@Composable
fun FetchUsers(viewModel: UserListViewModel) {

    val uiState by viewModel.userList.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.getData()
    }

    when (val state = uiState) {

        is UserResponsehandling.Error -> {
            Text(text = "Error: ${state.exception}")
        }
        is UserResponsehandling.Loading -> {

            Scaffold() {innpadding->
                Column(modifier = Modifier.padding(innpadding)
                    .fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center) {

                    CircularProgressIndicator()
                }
            }
        }
        is UserResponsehandling.Response -> {
            Scaffold() {innpadding->
                Column(modifier = Modifier.padding(innpadding)
                    .fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center) {

                    LazyColumn {
                        items(state.data.users) { user ->
                            Text(text = "${user.firstName} ${user.lastName} — ${user.height}")
                        }
                    }
                }
            }

        }
    }
}
