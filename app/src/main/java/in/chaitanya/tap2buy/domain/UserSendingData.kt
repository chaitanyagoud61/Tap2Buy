package `in`.chaitanya.tap2buy.domain

import androidx.compose.ui.platform.LocalContext
import `in`.chaitanya.tap2buy.domain.interfaces.SendMyOwnData

class UserSendingData(private val fragmentDatapassing: FragmentsDatapasing)
    : SendMyOwnData by fragmentDatapassing{

}