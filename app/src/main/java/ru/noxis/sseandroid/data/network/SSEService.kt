package ru.noxis.sseandroid.data.network

import android.util.Log
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.DelicateCoroutinesApi
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import okhttp3.sse.EventSource
import okhttp3.sse.EventSourceListener
import okhttp3.sse.EventSources
import ru.noxis.sseandroid.data.models.Customer
import java.util.concurrent.TimeUnit

class SSEService {

    private val sseClient = OkHttpClient.Builder()
        .connectTimeout(6, TimeUnit.SECONDS)
        .readTimeout(10, TimeUnit.MINUTES)
        .writeTimeout(10, TimeUnit.MINUTES)
        .build()

    private val sseRequest = Request.Builder()
        .url(GET_MESSAGES_URL)
        .header("Accept", "application/json")
        .addHeader("Accept", "text/event-stream")
        .build()

    val sseCustomersFlow = MutableStateFlow<List<Customer>>(emptyList())
    var customers = emptyList<Customer>()


    @OptIn(DelicateCoroutinesApi::class)
    private var sseEventSourceListener = object : EventSourceListener() {

        override fun onEvent(eventSource: EventSource, id: String?, type: String?, data: String) {
            super.onEvent(eventSource, id, type, data)
            Log.i("alitest", "onEvent: $data")
            if (data.isNotEmpty()) {
                if (data.startsWith("[") and data.endsWith("]")) {
                    val msgData: List<Customer> = Json.decodeFromString(data)
                    val newCustomer = customers.toMutableList()
                    newCustomer.addAll(msgData)
                    customers = newCustomer
                    sseCustomersFlow.tryEmit(customers)
                } else if (data.startsWith("{") and data.endsWith("}")) {
                    val msgData: Customer = Json.decodeFromString(data)
                    val newCustomers = customers.toMutableList()
                    newCustomers.add(msgData)
                    customers = newCustomers
                    sseCustomersFlow.tryEmit(customers)
                }
            }
        }

        override fun onFailure(eventSource: EventSource, t: Throwable?, response: Response?) {
            super.onFailure(eventSource, t, response)
            Log.i("alitest: $eventSource", "onFailure: ${t?.message}")
            //todo test
            GlobalScope.launch {
                delay(2000)
                initEventSource()
            }
        }
    }

    init {
        initEventSource()
    }

    private fun initEventSource() {
        EventSources.createFactory(sseClient)
            .newEventSource(
                request = sseRequest,
                listener = sseEventSourceListener
            )
    }

    companion object {
        private const val GET_MESSAGES_URL = "http://192.168.0.104:8085/json"
        private const val POST_MESSAGE_URL = "http://192.168.0.21:3000/messages"
    }
}