package `in`.chaitanya.tap2buy.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.paging.compose.itemKey
import `in`.chaitanya.tap2buy.data.UserListViewModel
import `in`.chaitanya.tap2buy.ui.theme.BLACK

@Composable
fun HomeScreen(viewModel: UserListViewModel){
    val res = viewModel.pager.collectAsLazyPagingItems()

    // Read the load states during composition, not inside the LazyColumn content lambda.
    val appendState = res.loadState.append

    Scaffold() {innerpadding->
        LazyColumn(modifier = Modifier.padding(innerpadding)) {
            items(
                count = res.itemCount,
                key = res.itemKey { it.id }
            ) { index ->
                // Going through res[index] is what registers the access with Paging and
                // triggers the next append load. Reading itemSnapshotList does not.
                val item = res[index]
                Text(text = "${item?.id}", fontSize = 14.sp, style = TextStyle(color = BLACK, fontWeight = FontWeight.Bold),
                    modifier = Modifier.padding(10.dp))
            }

            when (appendState) {
                is LoadState.Loading -> item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }
                is LoadState.Error -> item {
                    Text(
                        text = "Error: ${appendState.error.message}",
                        modifier = Modifier.padding(16.dp)
                    )
                }
                is LoadState.NotLoading -> Unit
            }
        }
    }

}
