package com.augusto.tabelanutricional.core.di

import com.augusto.tabelanutricional.data.datasource.local.HealthyRecipeLocalDataSource
import com.augusto.tabelanutricional.data.datasource.local.MockHealthyRecipeLocalDataSourceImpl
import com.augusto.tabelanutricional.data.datasource.local.MockWellnessNewsLocalDataSourceImpl
import com.augusto.tabelanutricional.data.datasource.local.WellnessNewsLocalDataSource
import com.augusto.tabelanutricional.data.repository.HealthyRecipeRepositoryImpl
import com.augusto.tabelanutricional.data.repository.HomeContentRepositoryImpl
import com.augusto.tabelanutricional.domain.repository.HealthyRecipeRepository
import com.augusto.tabelanutricional.domain.repository.HomeContentRepository
import com.augusto.tabelanutricional.domain.usecase.GetHealthyRecipeByIdUseCase
import com.augusto.tabelanutricional.domain.usecase.GetHomeContentUseCase
import com.augusto.tabelanutricional.domain.usecase.IsHealthyRecipeFavoriteUseCase
import com.augusto.tabelanutricional.domain.usecase.UpdateHealthyRecipeIsFavoriteUseCase
import com.augusto.tabelanutricional.ui.screen.healthy_recipe_details.HealthyRecipeDetailsViewModel
import com.augusto.tabelanutricional.ui.screen.home.HomeViewModel
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

object AppModules {

    val uiModule = module {
        viewModelOf(::HomeViewModel)
        viewModelOf(::HealthyRecipeDetailsViewModel)
    }

    val domainModule = module {
        factory { GetHomeContentUseCase(get()) }
        factory { GetHealthyRecipeByIdUseCase(get()) }
        factory { IsHealthyRecipeFavoriteUseCase(get()) }
        factory { UpdateHealthyRecipeIsFavoriteUseCase(get()) }
    }

    val dataModule = module {
        singleOf(::MockWellnessNewsLocalDataSourceImpl) {
            bind<WellnessNewsLocalDataSource>()
        }

        singleOf(::MockHealthyRecipeLocalDataSourceImpl) {
            bind<HealthyRecipeLocalDataSource>()
        }

        singleOf(::HomeContentRepositoryImpl) {
            bind<HomeContentRepository>()
        }

        singleOf(::HealthyRecipeRepositoryImpl) {
            bind<HealthyRecipeRepository>()
        }
    }
}