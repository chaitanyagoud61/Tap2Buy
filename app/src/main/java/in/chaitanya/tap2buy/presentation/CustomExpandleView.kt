package `in`.chaitanya.tap2buy.presentation

import android.graphics.drawable.Icon
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.SegmentedButtonDefaults.Icon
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
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import `in`.chaitanya.tap2buy.R
import `in`.chaitanya.tap2buy.ui.theme.BLACK
import java.nio.file.WatchEvent

@Composable
fun CustomExpandaleView(
    initialExpand: Boolean = false,
    title: String,
    content:@Composable ()->Unit
) {

    var isExpanded by rememberSaveable() { mutableStateOf(initialExpand) }
    val arrowRotation by animateFloatAsState(
        targetValue = if (isExpanded) 180f else 0f,
        label = "ArrowRotation"
    )

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults
            .cardElevation(defaultElevation = 2.dp)
    ) {

        Column(modifier = Modifier.fillMaxWidth()) {

            //Header of the card

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { isExpanded = !isExpanded }
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = title,
                    style = TextStyle(
                        color = BLACK,
                        fontWeight = FontWeight.Bold
                    )
                )

                Icon(
                    painter = painterResource(R.drawable.racing),
                    contentDescription = "",
                    modifier = Modifier.rotate(arrowRotation)
                )
            }

            AnimatedVisibility(
                visible = isExpanded,
                enter = expandVertically()+ fadeIn(),
                exit = shrinkVertically()+ fadeOut()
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

@Composable
fun ExpandableCardDemo() {
    Column(modifier = Modifier.padding(16.dp)) {
        CustomExpandaleView (title = "Shipping Details") {
            Text("Address: 123 Main Street, Suite 400")
            Text("Delivery Option: Standard Shipping (3-5 days)")
        }

        CustomExpandaleView(title = "Payment Methods") {
            Text("Card ending in **** 4242")
            Text("UPI ID: user@upi")
        }
    }
}