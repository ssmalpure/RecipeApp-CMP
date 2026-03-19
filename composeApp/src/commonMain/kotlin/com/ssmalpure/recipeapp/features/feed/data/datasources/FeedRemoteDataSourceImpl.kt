package com.ssmalpure.recipeapp.features.feed.data.datasources

import com.ssmalpure.recipeapp.features.common.domain.entities.RecipeItem

class FeedRemoteDataSourceImpl: FeedRemoteDataSource {
    override suspend fun getRecipesList(): List<RecipeItem> {
        TODO("Not yet implemented")
    }
}