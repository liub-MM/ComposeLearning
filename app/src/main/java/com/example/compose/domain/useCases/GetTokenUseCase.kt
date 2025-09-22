package com.example.compose.domain.useCases

import com.example.compose.domain.repository.TokenRepository
import javax.inject.Inject

class GetTokenUseCase @Inject constructor(private val repository: TokenRepository) {
    operator fun invoke(): String? {
        return repository.getToken()
    }
}