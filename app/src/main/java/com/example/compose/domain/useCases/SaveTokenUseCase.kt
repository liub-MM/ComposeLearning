package com.example.compose.domain.useCases

import com.example.compose.data.repository.TokenRepository
import com.example.compose.data.repository.TokenRepositoryImpl

class SaveTokenUseCase(private val repositoryImpl: TokenRepositoryImpl) {
    operator fun invoke(token : String) {
        repositoryImpl.saveToken(token)
    }
}