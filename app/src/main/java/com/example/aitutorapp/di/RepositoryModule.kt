package com.example.aitutorapp.di

import com.example.aitutorapp.data.repository.AuthRepositoryImpl
import com.example.aitutorapp.data.repository.ConversationRepositoryImpl
import com.example.aitutorapp.data.storage.TokenStore
import com.example.aitutorapp.domain.repository.AuthRepository
import com.example.aitutorapp.domain.repository.ConversationRepository
import com.example.aitutorapp.domain.repository.TokenStorage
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
    abstract fun bindAuthRepository(authRepositoryImpl: AuthRepositoryImpl): AuthRepository

    @Binds
    @Singleton
    abstract fun bindConversationRepository(impl: ConversationRepositoryImpl): ConversationRepository

    @Binds
    @Singleton
    abstract fun bindTokenStorage(tokenStore: TokenStore): TokenStorage
}
