package com.animekun32.models.home

import kotlinx.serialization.Serializable
import com.animekun32.models.wiki.WikiPage
import com.animekun32.models.users.User

@Serializable
data class Search(
    val user: SearchResult<User>? = null,
    val wikiPage: SearchResult<WikiPage>? = null
) {

    @Serializable
    data class SearchResult<T>(
        val data: List<T>,
        val total: Int
    )
}