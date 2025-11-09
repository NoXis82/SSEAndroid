package ru.noxis.sseandroid.presentation.viewmodel

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import ru.noxis.sseandroid.data.repository.MyRepository
import javax.inject.Inject
import javax.inject.Provider

@HiltViewModel
class MyViewModel @Inject constructor(
    private val repository: Provider<MyRepository>
) : ViewModel() {

    val customers = repository.get().getCustomers()
}