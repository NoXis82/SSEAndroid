package ru.noxis.sseandroid.data.repository

import kotlinx.coroutines.flow.Flow
import ru.noxis.sseandroid.data.models.Customer
import ru.noxis.sseandroid.data.network.MyRemoteDataSource
import javax.inject.Inject

class MyRepository @Inject constructor(
    private val myRemoteDataSource: MyRemoteDataSource
) {

    fun getCustomers(): Flow<List<Customer>> {
        return myRemoteDataSource.getCustomers()
    }
}