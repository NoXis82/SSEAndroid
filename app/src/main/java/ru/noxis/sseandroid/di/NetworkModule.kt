package ru.noxis.sseandroid.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import ru.noxis.sseandroid.data.network.SSEService

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    fun provideSSEService(): SSEService {
        return SSEService()
    }
}