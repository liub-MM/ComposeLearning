package com.example.compose.domain.useCases

import com.example.compose.domain.repository.TokenRepository

class GetTokenUseCase(private val repository: TokenRepository) {
    operator fun invoke(): String? {
        return repository.getToken()
    }
}