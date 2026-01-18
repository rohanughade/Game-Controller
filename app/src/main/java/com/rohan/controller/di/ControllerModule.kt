package com.rohan.controller.di

import com.rohan.controller.data.ControllerRepositoryImp
import com.rohan.controller.data.GamePadClient
import com.rohan.controller.domain.ControllerRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ControllerModule {

    @Provides
    @Singleton
    fun getGamepadClient(): GamePadClient{
        return GamePadClient
    }




}