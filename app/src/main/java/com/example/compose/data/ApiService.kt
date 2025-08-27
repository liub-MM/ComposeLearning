package com.example.compose.data

import okhttp3.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {

    @GET("/r/{subreddit}/hot.json")
    suspend fun getPosts(
        @Path("subreddit") subreddit : String,
        @Query("limit") limit : Int
    ) : retrofit2.Response<RedditListingResponse>
}