class Bar {
    fun replacementBarMethod(): Bar { return Bar() }

    fun badBarMethod(): DeprecatedBar { return DeprecatedBar() }

    /**
     * @deprecated Use {@link #replacementBarMethod()} instead.
     */
    @Deprecated("Obsolete method", ReplaceWith("replacementBarMethod()"))
    fun goodBarMethod(): DeprecatedBar { return DeprecatedBar() }
}

/**
 * @deprecated Use {@link #Bar} instead.
 */
@Deprecated("Obsolete class", ReplaceWith("Bar"))
@Deprecated
class DeprecatedBar