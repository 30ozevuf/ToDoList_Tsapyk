interface SortPriority {
    val priority: Priority
}

enum class Priority {
    LOW, MEDIUM, HIGH
}

enum class Status {
    TO_DO, IN_PROGRESS, DONE
}

sealed class Tasks (
    open var summary: String,
    open var description: String?
) {
    data class Business (
        override var summary: String,
        override var description: String?,
        override val priority: Priority,
        val status: Status,
        val estimate: Int,
    ) : Tasks (summary, description), SortPriority

    data class Personal (
        override var summary: String,
        override var description: String?,
        override var priority: Priority,
        var status: Status
    ): Tasks (summary, description), SortPriority

    data class List (
        override var summary: String,
        override var description: String?
    ) : Tasks (summary, description)
}