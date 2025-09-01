package com.example.compose.domain.useCases

import com.example.compose.data.repository.TokenRepository
import com.example.compose.data.repository.TokenRepositoryImpl

class ClearTokenUseCase(private val repositoryImpl: TokenRepositoryImpl) {
    operator fun invoke() {
        repositoryImpl.clearToken()
    }
}