package com.example.profiles

import android.app.Activity
import androidx.fragment.app.FragmentActivity
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import com.example.feature_home.fragment.HomeFragmentDirections
import com.example.feature_home.model.Profile
import com.example.feature_home.navigator.FeatureProfileNavigator
import dagger.hilt.android.scopes.ActivityScoped
import javax.inject.Inject

@ActivityScoped
class AppNavigator @Inject constructor(private val activity: Activity) :
    FeatureProfileNavigator {

    private val navController: NavController by lazy {
        (activity as FragmentActivity)
            .supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment)
            .let { it as NavHostFragment }
            .navController
    }



    override fun navigateToProfile(profile: Profile) {
        val action = HomeFragmentDirections.actionHomeFragmentToProfileFragment(
            profile.username, profile.age,
            profile.gender.name,
            profile.email
        )
        navController.navigate(action)
    }
}