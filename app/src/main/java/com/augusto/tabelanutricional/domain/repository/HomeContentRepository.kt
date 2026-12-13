package com.augusto.tabelanutricional.domain.repository

import com.augusto.tabelanutricional.domain.model.HomeContent

interface HomeContentRepository {
    suspend fun getHomeContent(): HomeContent
}