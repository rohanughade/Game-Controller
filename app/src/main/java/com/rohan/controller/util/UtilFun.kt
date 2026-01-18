package com.rohan.controller.util

import android.app.Activity
import android.content.pm.ActivityInfo
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat

object UtilFun {

       fun enableImmerse(activity: Activity){
           val window = activity.window
           WindowCompat.setDecorFitsSystemWindows(window, false)
           val controller = WindowCompat.getInsetsController(window,window.decorView)
           controller.systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
           controller.hide(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.navigationBars())


       }

       fun disemberse(activity: Activity){
           val window = activity.window
           val controller = WindowCompat.getInsetsController(window,window.decorView)
           controller.show(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.navigationBars())
       }

    fun landscapeOrientation(activity: Activity){
        activity.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE
    }

    fun releaseOrientation(activity: Activity){
        activity.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED
    }

}