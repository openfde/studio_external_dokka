abstract class OuterParent {
    sealed class SelfParent {
        class Error(val throwable: Throwable) : SelfParent()

        class Success() : SelfParent()
    }
}