package com.example.myapplication.core.di

import javax.inject.Qualifier

/**
 * Custom qualifier annotation to identify the TMDB authorization token.
 * This is used to resolve ambiguity when multiple String bindings exist.
 */
@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class AuthToken
