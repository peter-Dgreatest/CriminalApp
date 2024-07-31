package domain.model.exception


private val ERORR_MESSAGE = "An Error Occurred"
data class UnknownDomainException(override val throwable: Throwable) : DomainException(ERORR_MESSAGE) {
    constructor(errorMessage: String) : this(Throwable(ERORR_MESSAGE))
}