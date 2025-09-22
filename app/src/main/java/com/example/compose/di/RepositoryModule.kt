package com.example.compose.di

import com.example.compose.data.repository.RedditRepositoryImpl
import com.example.compose.data.repository.TokenRepositoryImpl
import com.example.compose.domain.repository.RedditRepository
import com.example.compose.domain.repository.TokenRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindRedditRepository(impl : RedditRepositoryImpl) : RedditRepository

    @Binds
    @Singleton
    abstract fun bindTokenRepository(impl : TokenRepositoryImpl) : TokenRepository

}