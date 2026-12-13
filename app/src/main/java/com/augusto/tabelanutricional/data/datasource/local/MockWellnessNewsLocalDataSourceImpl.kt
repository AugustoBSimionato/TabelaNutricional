package com.augusto.tabelanutricional.data.datasource.local

import com.augusto.tabelanutricional.data.model.mock.mockWellnessNews

class MockWellnessNewsLocalDataSourceImpl: WellnessNewsLocalDataSource {
    override suspend fun  getAllWellnessNews() = mockWellnessNews
}