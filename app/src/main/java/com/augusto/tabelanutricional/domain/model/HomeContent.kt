package com.augusto.tabelanutricional.domain.model

import com.augusto.tabelanutricional.data.model.HealthyRecipe
import com.augusto.tabelanutricional.data.model.WellnessNews

data class HomeContent(
    val wellnessNewsList: List<WellnessNews>,
    val healthyRecipeList: List<HealthyRecipe>,
)