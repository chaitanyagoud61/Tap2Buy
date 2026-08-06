package `in`.chaitanya.tap2buy.presentation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import `in`.chaitanya.tap2buy.R


@Composable
fun CustomView(
    initialExpand: Boolean = false,
    title: String,
    content: @Composable () -> Unit,
) {

    var isExpand by rememberSaveable() { mutableStateOf(initialExpand) }
    val animationRotate by animateFloatAsState(
        targetValue = if (isExpand) 180f else 0f,
        label = "Animation"
    )

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
        ) {

            // Only the header toggles. On the whole Card it competed with the list's
            // drag gesture and any tap on an item collapsed the card.
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { isExpand = !isExpand }
                    .padding(10.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = title, textAlign = TextAlign.Center,
                    modifier = Modifier.align(Alignment.CenterVertically)
                )
                Icon(
                    painter = painterResource(R.drawable.racing),
                    contentDescription = "",
                    modifier = Modifier.rotate(animationRotate)
                )
            }

            AnimatedVisibility(
                visible = isExpand,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp, end = 16.dp, bottom = 16.dp)
                ) {
                    content()
                }
            }

        }

    }
}

@Preview
@Composable
fun CustomExpand() {
    Scaffold() { innerPadding ->

        Column(modifier = Modifier.padding(innerPadding)) {
            CustomView(
                title = "Details"
            ) {

                val list by rememberSaveable() {
                    mutableStateOf(
                        listOf("enmovil", "android",
                            "enmovil", "android",
                            "enmovil", "android",
                            "enmovil", "android",
                            "enmovil", "android",
                            "enmovil", "android",
                            "enmovil", "android",
                            "enmovil", "android",
                            "enmovil", "android",
                            "enmovil", "android",
                            "enmovil", "android",
                            "enmovil", "android",
                            "enmovil", "android")
                    )
                }
                Text(text = "Address: 123 Main Street, Suite 400")
                Text(text = "Delivery Option: Standard Shipping (3-5 days)")

                LazyColumn(modifier = Modifier
                    .height(300.dp)) {
                    items(list){item->
                        Text(text = item.toString(), modifier = Modifier.padding(10.dp))
                    }
                }
            }

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {

            }
        }
    }


}