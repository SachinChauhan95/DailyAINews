package com.example.dailyainews.di

import com.example.dailyainews.data.repository.articles.ArticleRepository
import com.example.dailyainews.data.repository.articles.ArticleRepositoryImpl
import com.example.dailyainews.data.repository.auth.AuthRepository
import com.example.dailyainews.data.repository.auth.AuthRepositoryImpl
import com.example.dailyainews.data.repository.sources.SourceRepository
import com.example.dailyainews.data.repository.sources.SourceRepositoryImpl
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
    abstract fun bindArticleRepository(impl: ArticleRepositoryImpl): ArticleRepository

    @Binds
    @Singleton
    abstract fun bindSourceRepository(impl: SourceRepositoryImpl): SourceRepository

    @Binds
    @Singleton
    abstract fun bindAuthRepository(impl: AuthRepositoryImpl): AuthRepository
}
