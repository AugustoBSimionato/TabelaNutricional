package com.augusto.tabelanutricional.data.repository

import com.augusto.tabelanutricional.data.datasource.local.HealthyRecipeLocalDataSource
import com.augusto.tabelanutricional.data.model.HealthyRecipe
import com.augusto.tabelanutricional.domain.repository.HealthyRecipeRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class HealthyRecipeRepositoryImpl(
    private val localDataSource: HealthyRecipeLocalDataSource
) : HealthyRecipeRepository {
    override suspend fun getHealthyRecipeById(id: String): HealthyRecipe? =
        withContext(Dispatchers.Default) {
            localDataSource.getHealthyRecipeById(id)
        }
}