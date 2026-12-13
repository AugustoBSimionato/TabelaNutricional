package com.augusto.tabelanutricional.domain.usecase

import com.augusto.tabelanutricional.data.model.HealthyRecipe
import com.augusto.tabelanutricional.domain.repository.HealthyRecipeRepository

class GetHealthyRecipeByIdUseCase(
    private val repository: HealthyRecipeRepository
) {

    suspend operator fun invoke(id: String): HealthyRecipe? = repository.getHealthyRecipeById(id)
}