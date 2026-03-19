package com.ssmalpure.recipeapp.features.feed.data.datasources

import com.ssmalpure.recipeapp.features.common.domain.entities.RecipeItem

interface FeedLocalDataSource {
    suspend fun getRecipesList(): List<RecipeItem>
    suspend fun saveRecipesList(recipes: List<RecipeItem>)
}