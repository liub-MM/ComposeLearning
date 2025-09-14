package com.example.compose.data.network

import com.example.compose.data.RedditCommentResponse
import com.example.compose.data.RedditListingResponse
import retrofit2.Response
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {

    @GET("/r/{subreddit}/new.json")
    suspend fun getPosts(
        @Path("subreddit") subreddit : String,
        @Query("limit") limit : Int
    ) : retrofit2.Response<RedditListingResponse>

    @GET("/r/{subreddit}/new.json")
    suspend fun getPostsAuth(
        @Header("Authorization") auth: String,
        @Path("subreddit") subreddit: String,
        @Query("limit") limit: Int
    ): Response<RedditListingResponse>



    @GET("/r/{subreddit}/comments/{postId}.json")
    suspend fun getComments(
        @Path("subreddit") subreddit: String,
        @Path("postId") postId: String
    ): List<RedditCommentResponse>

        @POST("api/vote")
        @FormUrlEncoded
        suspend fun vote(
            @Header("Authorization") authHeader: String,
            @Field("id") id: String,
            @Field("dir") dir: Int
        ): Response<Unit>

}