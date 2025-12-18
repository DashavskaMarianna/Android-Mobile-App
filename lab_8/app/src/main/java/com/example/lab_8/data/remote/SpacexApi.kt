package data.remote

import data.remote.dto.LaunchDto
import data.remote.dto.RocketDto
import retrofit2.http.GET
import retrofit2.http.Path

interface SpacexApi {
    @GET("v5/launches")
    suspend fun getLaunches(): List<LaunchDto>

    @GET("v5/launches/{id}")
    suspend fun getLaunch(@Path("id") id: String): LaunchDto

    @GET("v4/rockets")
    suspend fun getRockets(): List<RocketDto>
}
