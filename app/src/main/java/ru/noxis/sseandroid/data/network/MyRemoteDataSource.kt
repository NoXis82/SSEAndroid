package ru.noxis.sseandroid.data.network

import kotlinx.coroutines.flow.Flow
import ru.noxis.sseandroid.data.models.Customer
import javax.inject.Inject

class MyRemoteDataSource @Inject constructor(
    private val sseService: SSEService
) {

    fun getCustomers(): Flow<List<Customer>> {
        return sseService.sseCustomersFlow
    }
}