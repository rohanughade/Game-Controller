package com.rohan.controller.di

import com.rohan.controller.data.ControllerRepositoryImp
import com.rohan.controller.domain.ControllerRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class ControllerRepositoryModule {
    @Binds
    @Singleton
    abstract fun bindControllerRepo(impl: ControllerRepositoryImp): ControllerRepository

}