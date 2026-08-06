package `in`.chaitanya.tap2buy.data.homeScreenData

data class HomeScreenDataClass(
    val limit: Int,
    val products: List<Product>,
    val skip: Int,
    val total: Int
)