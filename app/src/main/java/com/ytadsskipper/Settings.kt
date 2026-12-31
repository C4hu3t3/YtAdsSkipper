package com.ytadsskipper

import android.content.Context
import android.content.SharedPreferences

class Settings(context: Context) {
    val prefs: SharedPreferences =
        context.getSharedPreferences("settings", Context.MODE_PRIVATE)

    fun isEnabled(action: AdAction) = prefs.getBoolean("enabled_$action", true)

    fun setEnabled(action: AdAction, enabled: Boolean) =
        prefs.edit().putBoolean("enabled_$action", enabled).apply()

    fun count(action: AdAction) = prefs.getInt("count_$action", 0)

    fun increment(action: AdAction) =
        prefs.edit().putInt("count_$action", count(action) + 1).apply()
}
