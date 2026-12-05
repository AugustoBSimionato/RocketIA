package com.augusto.rocketia.core.di

import androidx.room.Room
import com.augusto.rocketia.data.datasource.AIChatLocalDataSource
import com.augusto.rocketia.data.datasource.AIChatLocalDataSourceImpl
import com.augusto.rocketia.data.datasource.AIChatRemoteDataSource
import com.augusto.rocketia.data.datasource.AIChatRemoteDataSourceImpl
import com.augusto.rocketia.data.local.database.AIChatHistoryDao
import com.augusto.rocketia.data.local.database.ROCKET_AI_DATABASE_NAME
import com.augusto.rocketia.data.local.database.RocketAIDatabase
import com.augusto.rocketia.data.local.preferences.UserSettingsDataStorePreferencesImpl
import com.augusto.rocketia.data.local.preferences.UserSettingsPreferences
import com.augusto.rocketia.data.remote.api.AIAPIService
import com.augusto.rocketia.data.remote.api.AIGeminiAPIServiceImpl
import com.augusto.rocketia.data.repository.AIChatRepositoryImpl
import com.augusto.rocketia.domain.repository.AIChatRepository
import com.augusto.rocketia.domain.usecase.ChangeStackUseCase
import com.augusto.rocketia.domain.usecase.CheckHasSelectedStackUseCase
import com.augusto.rocketia.domain.usecase.GetAIChatBySelectedStackUseCase
import com.augusto.rocketia.domain.usecase.GetSelectedStackUseCase
import com.augusto.rocketia.domain.usecase.SendUserQuestionUseCase
import com.augusto.rocketia.ui.viewmodel.AIChatHistoryViewModel
import com.augusto.rocketia.ui.viewmodel.AIChatViewModel
import com.augusto.rocketia.ui.viewmodel.ChooseStackViewModel
import com.augusto.rocketia.ui.viewmodel.WelcomeViewModel
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import org.koin.android.ext.koin.androidApplication
import org.koin.core.module.dsl.viewModelOf
import org.koin.core.qualifier.named
import org.koin.dsl.module

val dataModule = module {
    single<CoroutineDispatcher>(named("IO")) { Dispatchers.IO }

    single<AIAPIService> { AIGeminiAPIServiceImpl() }
    single<UserSettingsPreferences> {
        UserSettingsDataStorePreferencesImpl(
            context = androidApplication()
        )
    }
    single<RocketAIDatabase> {
        Room.databaseBuilder(
            androidApplication(),
            RocketAIDatabase::class.java,
            ROCKET_AI_DATABASE_NAME
        ).build()
    }
    single<AIChatHistoryDao> { get<RocketAIDatabase>().aiChatHistoryDao() }

    single<AIChatLocalDataSource> {
        AIChatLocalDataSourceImpl(
            get(named("IO")),
            get<AIChatHistoryDao>(),
            get<UserSettingsPreferences>()
        )
    }

    single<AIChatRemoteDataSource> {
        AIChatRemoteDataSourceImpl(
            get(named("IO")),
            get<AIAPIService>()
        )
    }

    single<AIChatRepository> {
        AIChatRepositoryImpl(
            get<AIChatLocalDataSource>(),
            get<AIChatRemoteDataSource>()
        )
    }
}

val domainModule = module {
    factory { ChangeStackUseCase(get()) }
    factory { CheckHasSelectedStackUseCase(get()) }
    factory { GetAIChatBySelectedStackUseCase(get()) }
    factory { GetSelectedStackUseCase(get()) }
    factory { SendUserQuestionUseCase(get()) }
}

val uiModule = module {
    viewModelOf(::WelcomeViewModel)
    viewModelOf(::ChooseStackViewModel)
    viewModelOf(::AIChatViewModel)
    viewModelOf(::AIChatHistoryViewModel)
}