package binary.souls.kannadamithra.utils

import android.content.Context
import android.content.SharedPreferences

class PreferencesManager(context: Context) {
    private val sharedPreferences: SharedPreferences = context.getSharedPreferences(
        "KannadaMitra",
        Context.MODE_PRIVATE
    )

    fun setUserLoggedIn(isLoggedIn: Boolean) {
        sharedPreferences.edit().putBoolean("user_logged_in", isLoggedIn).apply()
    }

    fun isUserLoggedIn(): Boolean {
        return sharedPreferences.getBoolean("user_logged_in", false)
    }

    fun clearLoginState() {
        sharedPreferences.edit().putBoolean("user_logged_in", false).apply()
    }

    fun setOnboardingCompleted(isCompleted: Boolean) {
        sharedPreferences.edit().putBoolean("onboarding_completed", isCompleted).apply()
    }

    fun isOnboardingCompleted(): Boolean {
        return sharedPreferences.getBoolean("onboarding_completed", false)
    }
}
