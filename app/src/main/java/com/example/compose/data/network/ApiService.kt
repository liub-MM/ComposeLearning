package com.example.compose.data.network

import com.example.compose.data.RedditListingResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {

    @GET("/r/{subreddit}/new.json")
    suspend fun getPosts(
        @Path("subreddit") subreddit : String,
        @Query("limit") limit : Int
    ) : retrofit2.Response<RedditListingResponse>
}