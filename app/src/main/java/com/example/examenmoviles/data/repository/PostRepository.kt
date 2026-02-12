package com.example.examenmoviles.data.repository

import com.example.examenmoviles.data.model.PagedResponse
import com.example.examenmoviles.data.remote.RetrofitInstance

class PostRepository {
    suspend fun getPosts(): List<PagedResponse> {
        return RetrofitInstance.api.getPosts()
    }
}