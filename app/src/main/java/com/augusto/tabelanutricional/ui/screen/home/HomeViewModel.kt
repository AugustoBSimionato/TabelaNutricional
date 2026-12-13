package com.augusto.tabelanutricional.ui.screen.home

import androidx.lifecycle.ViewModel
import com.augusto.tabelanutricional.domain.usecase.GetHomeContentUseCase

class HomeViewModel(
    private val getHomeContentUseCase: GetHomeContentUseCase
): ViewModel() {
}