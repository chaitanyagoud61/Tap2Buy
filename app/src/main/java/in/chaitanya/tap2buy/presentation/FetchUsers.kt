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

    Scaffold { innpadding ->
        Column(
            modifier = Modifier
                .padding(innpadding)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            when (val state = uiState) {

                is UserResponsehandling.Error -> {
                    Text(text = "Error: ${state.exception}")
                }
                is UserResponsehandling.Loading -> {
                    CircularProgressIndicator()
                }
                is UserResponsehandling.Response -> {
                    // Read the users out during composition. LazyColumn's content lambda
                    // runs at measure time, so a smart cast on `state` inside it would be
                    // evaluated against whatever the state is then (ClassCastException).
                    val users = state.data.users
                    LazyColumn {
                        items(users, key = { it.id }) { user ->
                            Text(text = "${user.firstName} ${user.lastName} — ${user.height}")
                        }
                    }
                }
            }
        }
    }
}
