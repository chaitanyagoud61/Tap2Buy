package `in`.chaitanya.tap2buy.data

data class UserData(
    val limit: Int,
    val skip: Int,
    val total: Int,
    val users: List<User>
)