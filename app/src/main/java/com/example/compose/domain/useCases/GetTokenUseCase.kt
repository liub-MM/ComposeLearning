package com.example.compose.domain.useCases

import com.example.compose.domain.repository.TokenRepository
import com.example.compose.data.repository.TokenRepositoryImpl

class GetTokenUseCase(private val repositoryImpl: TokenRepository) {
    operator fun invoke(): String? {
        return repositoryImpl.getToken()
    }
}