package `in`.chaitanya.tap2buy.domain

import `in`.chaitanya.tap2buy.domain.interfaces.SendMyOwnData

class FragmentsDatapasing: SendMyOwnData {
    override fun sendDataToDestination(data: String): String {
        return data.ifEmpty {
            return ""
        }
    }
}