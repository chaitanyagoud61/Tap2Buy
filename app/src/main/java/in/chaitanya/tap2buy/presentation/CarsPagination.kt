package `in`.chaitanya.tap2buy.presentation


import androidx.paging.PagingSource
import androidx.paging.PagingState
import `in`.chaitanya.tap2buy.data.ApiService
import `in`.chaitanya.tap2buy.data.fakegps.fakeproductsItem
import javax.inject.Inject

class CarsPagination @Inject constructor(private val apiService: ApiService) :
    PagingSource<Int, fakeproductsItem>() {

    // The key is the API's `offset`, not a page index, so refreshing has to step back
    // from the anchor by one page worth of items.
    override fun getRefreshKey(state: PagingState<Int, fakeproductsItem>): Int? {
        val anchor = state.anchorPosition ?: return null
        val page = state.closestPageToPosition(anchor) ?: return null
        return page.prevKey?.plus(state.config.pageSize)
            ?: page.nextKey?.minus(state.config.pageSize)
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, fakeproductsItem> {

        return try {

            val offset = params.key ?: 0
            val response = apiService.getUsers(offset, params.loadSize)
            if (response.isSuccessful) {
                val items = response.body().orEmpty()
                LoadResult.Page(
                    data = items,
                    // offset is item-based: step by the number of items, not by 1
                    prevKey = if (offset == 0) null else (offset - params.loadSize).coerceAtLeast(0),
                    nextKey = if (items.size < params.loadSize) null else offset + items.size
                )

            } else {
                LoadResult.Error(Exception("HTTP ${response.code()} ${response.message()}"))
            }

        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }
}
