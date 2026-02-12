package com.example.examenmoviles.data.model

import com.squareup.moshi.Json

data class CharacterDto(
    val page: Int,
    val per_page: Int,
    val total: Int,
    val total_page: Int,
    @Json(name = "portrait_path") val portraitPath: String? = null
)