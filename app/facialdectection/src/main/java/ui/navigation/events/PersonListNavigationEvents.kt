package ui.navigation.events

import com.example.facialdectection.presentation.PersonPresentationModel

sealed class PersonListNavigationEvents(productInfo: PersonPresentationModel? = null): NavigationEvent {
    data class AddProductEvent(
        val shouldPopBack: Boolean
    ) : PersonListNavigationEvents(null)

    data class ProductDetailsEvent(
        val shouldPopBack: Boolean,
        val productInfo: PersonPresentationModel
    ) : PersonListNavigationEvents(productInfo)
}
