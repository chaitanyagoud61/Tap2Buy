package `in`.chaitanya.tap2buy.data.homeScreenData

data class Review(
    val comment: String,
    val date: String,
    val rating: Int,
    val reviewerEmail: String,
    val reviewerName: String
)