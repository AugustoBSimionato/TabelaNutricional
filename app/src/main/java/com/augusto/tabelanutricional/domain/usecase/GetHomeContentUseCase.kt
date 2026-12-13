package com.augusto.tabelanutricional.domain.usecase

import com.augusto.tabelanutricional.domain.model.HomeContent
import com.augusto.tabelanutricional.domain.repository.HomeContentRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class GetHomeContentUseCase(
    private val homeContentRepository: HomeContentRepository
) {
    operator fun invoke(): Flow<HomeContent> = flow {
        emit(homeContentRepository.getHomeContent())
    }
}