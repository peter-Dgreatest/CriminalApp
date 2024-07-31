package com.example.facialdectection.presentation

import domain.helpers.BaseUseCase

class GetPeopleUseCase :
    BaseUseCase<Unit, List<PersonPresentationModel>> {
    override suspend fun execute(value: Unit, callback: (List<PersonPresentationModel>) -> Unit) {
        TODO("Not yet implemented")
    }

}
