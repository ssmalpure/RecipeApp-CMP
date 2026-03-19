package com.ssmalpure.recipeapp.features.feed.data.datasources

import com.ssmalpure.recipeapp.features.common.domain.entities.RecipeItem

class FeedLocalDataSourceImpl: FeedLocalDataSource {
    override suspend fun getRecipesList(): List<RecipeItem>{
        TODO("Not yet implemented")
    }

   override suspend fun saveRecipesList(recipes: List<RecipeItem>){
        TODO("Not yet implemented")
    }
}