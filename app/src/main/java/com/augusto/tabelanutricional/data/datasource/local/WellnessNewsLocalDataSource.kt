package com.augusto.tabelanutricional.data.datasource.local

import com.augusto.tabelanutricional.data.model.WellnessNews

interface WellnessNewsLocalDataSource {
    suspend fun getAllWellnessNews(): List<WellnessNews>
}