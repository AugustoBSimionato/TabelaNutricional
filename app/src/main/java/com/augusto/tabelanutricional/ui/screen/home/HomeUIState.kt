package com.augusto.tabelanutricional.ui.screen.home

import com.augusto.tabelanutricional.domain.model.HomeContent

data class HomeUIState(
    val isLoading: Boolean = false,
    val homeContent: HomeContent? = null,
    val userName: String? = null,
)