package data.remote.dto


data class LaunchDto(
    val id: String,
    val name: String,
    val date_utc: String,
    val details: String?
)
