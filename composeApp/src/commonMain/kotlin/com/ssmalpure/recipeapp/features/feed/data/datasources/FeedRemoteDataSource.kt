package com.ssmalpure.recipeapp.features.feed.data.datasources

import com.ssmalpure.recipeapp.features.common.domain.entities.RecipeItem

interface FeedRemoteDataSource {
    suspend fun getRecipesList(): List<RecipeItem>
}