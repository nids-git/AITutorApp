package com.example.aitutorapp.di

import com.example.aitutorapp.data.repository.FakeScenarioRepository
import com.example.aitutorapp.domain.repository.ScenarioRepository
import com.example.aitutorapp.feature.auth.data.repository.AuthRepositoryImpl
import com.example.aitutorapp.feature.auth.data.storage.TokenStore
import com.example.aitutorapp.feature.auth.domain.repository.AuthRepository
import com.example.aitutorapp.feature.auth.domain.repository.TokenStorage
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindScenarioRepository(
        fakeScenarioRepository: FakeScenarioRepository
    ): ScenarioRepository

    @Binds
    @Singleton
    abstract fun bindAuthRepository(authRepositoryImpl: AuthRepositoryImpl): AuthRepository

    @Binds
    @Singleton
    abstract fun bindTokenStorage(tokenStore: TokenStore): TokenStorage
}
