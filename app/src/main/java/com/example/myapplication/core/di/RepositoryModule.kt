package com.example.myapplication.core.di

import com.example.myapplication.core.api.MovieApiService
import com.example.myapplication.core.repositary.MovieRepository
import com.example.myapplication.core.repository.MovieRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


//@Module
//@InstallIn(SingletonComponent::class)
//object RepositoryModule {
//
//    @Provides
//    @Singleton
//    fun provideAuthToken(): String {
//        return "Bearer eyJhbGciOiJIUzI1NiJ9.eyJhdWQiOiIwNGFmZTY3ZmQ3ZDUwNWZjOGQ1OTI1ZDJhMGFiYmQ1OSIsIm5iZiI6MTQ4MTUzMjk2My4zNDQsInN1YiI6IjU4NGU2NjIxYzNhMzY4MzIxNTAwYWZlZCIsInNjb3BlcyI6WyJhcGlfcmVhZCJdLCJ2ZXJzaW9uIjoxfQ.xoY6rH2IeUYTrf991i75ng5g0lqUBSN532LnBSK4sCQ"
//    }
//
//    @Provides
//    @Singleton
//    fun provideMovieRepository(
//        movieApiService: MovieApiService,
//        authToken: String
//    ): MovieRepository {
//        return MovieRepositoryImpl(movieApiService, authToken)
//    }
//}



@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    // REMOVED the provideAuthToken() function from this file
    // to resolve the duplicate binding error.

    @Provides
    @Singleton
    fun provideMovieRepository(
        movieApiService: MovieApiService,
        @AuthToken authToken: String // <-- Add the @AuthToken qualifier here
    ): MovieRepository {
        return MovieRepositoryImpl(movieApiService, authToken)
    }
}