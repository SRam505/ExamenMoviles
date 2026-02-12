package com.example.examenmoviles.data.remote



import com.example.examenmoviles.data.model.CharacterDto
import com.example.examenmoviles.data.model.PagedResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface SimpsonsApi {

    @GET("characters")
    suspend fun getCharacters(
        @Query("page") page: Int = 1
    ): PagedResponse<CharacterDto>
}