package com.example.facialdectection.presentation

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

abstract class BaseViewModel<VIEW_STATE : ViewState, DIALOG_COMMAND : DialogCommand, NAVIGATION_EVENT> : ViewModel() {
    private val _viewState: MutableStateFlow<VIEW_STATE> by lazy { MutableStateFlow(initialState()) }

    abstract fun initialState(): VIEW_STATE

    lateinit var navigationController: (NAVIGATION_EVENT) -> Unit

    val viewState: StateFlow<VIEW_STATE>
        get() = _viewState

    private fun updateState(newViewState: VIEW_STATE) {
        _viewState.value = newViewState
    }

    fun updateState(updatedState: (lastState: VIEW_STATE) -> VIEW_STATE) =
        updateState(updatedState(currentViewState()))

    private fun currentViewState() = viewState.value

    abstract fun addNavigationController(navigationComponent: (NAVIGATION_EVENT) -> Unit)
    abstract fun clearMessage()
}

abstract class ViewState {
    abstract val message: String
    abstract val isLoadingBlocking: Boolean
}
