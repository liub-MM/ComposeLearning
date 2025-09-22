package com.example.compose.domain.useCases

import com.example.compose.domain.repository.TokenRepository
import com.example.compose.data.repository.TokenRepositoryImpl
import javax.inject.Inject

class SaveTokenUseCase @Inject constructor(private val repositoryImpl: TokenRepository) {
    operator fun invoke(token : String) {
        repositoryImpl.saveToken(token)
    }
}