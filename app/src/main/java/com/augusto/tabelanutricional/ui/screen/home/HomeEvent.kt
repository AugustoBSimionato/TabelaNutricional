package com.augusto.tabelanutricional.ui.screen.home

sealed interface HomeEvent {
    data object OnInit: HomeEvent
}