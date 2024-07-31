package domain.helpers

import domain.model.exception.DomainException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

open class UseCaseExecutor {
    fun <IN_TYPE, OUT_TYPE> execute(
        useCase: BaseUseCase<IN_TYPE, OUT_TYPE>,
        value: IN_TYPE,
        coroutineScope: CoroutineScope,
        callBack: (OUT_TYPE) -> Unit,
        onError: (DomainException) -> Unit
    ) = coroutineScope.launch {
        try {
            useCase.execute(value, callBack)
        } catch (throwable: Throwable) {
            onError(
                if (throwable is DomainException) {
                    throwable
                } else {
                    useCase.onError(throwable)
                }
            )
        }
    }
}
