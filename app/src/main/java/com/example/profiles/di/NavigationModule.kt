package com.example.profiles.di

import com.example.feature_home.navigator.FeatureProfileNavigator
import com.example.profiles.AppNavigator
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ActivityComponent

@Module
@InstallIn(ActivityComponent::class)
abstract class NavigationModule {

    @Binds
    abstract fun bindFeatureProfileNavigator(appNavigator: AppNavigator): FeatureProfileNavigator
}