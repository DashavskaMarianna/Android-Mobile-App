package domain.model

data class Launch(
    val id: String,
    val name: String,
    val dateUtc: String,
    val details: String?
)
