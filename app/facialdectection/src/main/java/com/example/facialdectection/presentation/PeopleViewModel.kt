package com.example.facialdectection.presentation

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.viewModelScope
import domain.helpers.UseCaseExecutor
import domain.model.exception.DomainException
import ui.navigation.events.PersonListNavigationEvents

class PeopleViewModel(
    private val getPeopleUseCase: GetPeopleUseCase,
    private val useCaseExecutor: UseCaseExecutor
) : BaseViewModel<PeopleViewState, DialogCommand, PersonListNavigationEvents>() {

    val isRefreshing = mutableStateOf(false)

    override fun initialState(): PeopleViewState {
        return PeopleViewState(
            people = listOf(),
            message = ""
        )
    }

    override fun clearMessage() {
        updateState {
            it.copy(
                message = ""
            )
        }
    }

    fun onViewCreated(){
        getPeople()
    }

    private fun onPeopleGotten(people: List<PersonPresentationModel>){
        updateState {
            it.copy(
                people = people
            )
        }
    }

    fun onError(domainException: DomainException) {
        updateState {
            it.copy(
                message = domainException.throwable.cause?.message.toString()
            )
        }
    }

    private fun getPeople() {
        useCaseExecutor.execute(
            getPeopleUseCase,
            Unit,
            viewModelScope,
            ::onPeopleGotten,
            ::onError
        )
    }

    override fun addNavigationController(navigationComponent: (PersonListNavigationEvents) -> Unit) {
        navigationController = navigationComponent
    }

    fun clearMessage(msg: String) {
        updateState {
            it.copy(
                message = ""
            )
        }
    }

    fun onPersonClick(Person: PersonPresentationModel) {
        navigationController.invoke(
            PersonListNavigationEvents.ProductDetailsEvent(
                false,
                Person
            )
        )
    }

    fun refresh(){
        onViewCreated()
        isRefreshing.value = false
    }
}
