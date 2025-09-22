package com.example.compose.domain.useCases

import com.example.compose.domain.repository.TokenRepository
import com.example.compose.data.repository.TokenRepositoryImpl
import javax.inject.Inject

class ClearTokenUseCase @Inject constructor(private val repositoryImpl: TokenRepository) {
    operator fun invoke() {
        repositoryImpl.clearToken()
    }
}