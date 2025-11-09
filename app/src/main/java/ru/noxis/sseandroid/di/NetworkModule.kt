package ru.noxis.sseandroid.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import ru.noxis.sseandroid.data.network.MyRemoteDataSource
import ru.noxis.sseandroid.data.network.SSEService
import ru.noxis.sseandroid.data.repository.MyRepository

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    fun provideSSEService(): SSEService {
        return SSEService()
    }

    @Provides
    fun provideDataSource(sseService: SSEService): MyRemoteDataSource {
        return MyRemoteDataSource(sseService)
    }


    @Provides
    fun provideRepository(
        dataSource: MyRemoteDataSource
    ): MyRepository {
        return MyRepository(dataSource)
    }
}