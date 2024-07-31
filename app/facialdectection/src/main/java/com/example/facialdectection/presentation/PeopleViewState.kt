package com.example.facialdectection.presentation

data class PeopleViewState(
    val people: List<PersonPresentationModel>,
    override val message: String,
    override val isLoadingBlocking: Boolean = false
): ViewState()