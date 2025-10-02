package com.example.myapplication.dashboard.model

import com.google.gson.annotations.SerializedName

data class ListsResponse(
    @SerializedName("page")
    val page: Int,
    
    @SerializedName("results")
    val results: List<ListItem>,
    
    @SerializedName("total_pages")
    val totalPages: Int,
    
    @SerializedName("total_results")
    val totalResults: Int
)

data class ListItem(
    @SerializedName("id")
    val id: String,
    
    @SerializedName("name")
    val name: String,
    
    @SerializedName("description")
    val description: String,
    
    @SerializedName("item_count")
    val itemCount: Int,
    
    @SerializedName("created_by")
    val createdBy: String,
    
    @SerializedName("iso_639_1")
    val iso6391: String,
    
    @SerializedName("poster_path")
    val posterPath: String?,
    
    @SerializedName("favorite_count")
    val favoriteCount: Int,
    
    @SerializedName("list_type")
    val listType: String,
    
    @SerializedName("public")
    val isPublic: Boolean
)
