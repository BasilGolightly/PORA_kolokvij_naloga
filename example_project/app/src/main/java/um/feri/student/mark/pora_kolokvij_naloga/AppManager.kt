package um.feri.student.mark.pora_kolokvij_naloga

import android.app.Application
import android.util.AtomicFile
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.ProcessLifecycleOwner
import com.cioccarellia.ksprefs.KsPrefs
import com.cioccarellia.ksprefs.config.model.CommitStrategy
import java.io.File
import java.util.UUID

// --- shared preferences ---
// path: /data/data/[package.name]/shared_prefs/flat_out_data.xml
const val PREFS_FILE_NAME: String = "flat_out_data"
const val PREFS_UUID_KEY: String = "APP_UUID"
const val PREFS_THEME_KEY: String = "THEME"
const val PREFS_LANGUAGE_KEY: String = "LANG"
const val PREFS_NOTIFICATIONS_KEY: String = "PUSH_NOTIFICATIONS"

class AppManager: Application() {
    // prefs
    private lateinit var appUUID: String
    private lateinit var prefs: KsPrefs
    var darkMode: Boolean = false
        private set
    var language: String = "en"
        private set
    var notifications: Boolean = false
        private set

    override fun onCreate() {
        super.onCreate()

        /* -------------- KS PREFS ---------------- */
        prefs = KsPrefs(applicationContext, PREFS_FILE_NAME)
        loadPrefs()
        applyTheme()
        applyLang()


        /* -------------- EVENTS, LIFECYCLE --------------*/
        /*
        ProcessLifecycleOwner.get().lifecycle.addObserver(
            object : DefaultLifecycleObserver {
                override fun onStop(owner: LifecycleOwner) {
                    saveJSON()
                }
            }
        )
        */
    }

    // --- KSprefs ---

    private fun loadPrefs() {
        var storedUUID: String = prefs.pull(key = PREFS_UUID_KEY, fallback = "")
        if (storedUUID.isBlank()) {
            storedUUID = UUID.randomUUID().toString()
            prefs.push(PREFS_UUID_KEY, storedUUID, CommitStrategy.COMMIT)
        }
        appUUID = storedUUID

        darkMode = prefs.pull(key = PREFS_THEME_KEY, fallback = darkMode)
        language = prefs.pull(key = PREFS_LANGUAGE_KEY, fallback = language)
        notifications = prefs.pull(key = PREFS_NOTIFICATIONS_KEY, fallback = notifications)
    }

    // --- Language, theme ---

    private fun applyLang() {
        AppCompatDelegate.setApplicationLocales(
            LocaleListCompat.forLanguageTags(language)
        )
    }

    fun toggleLang(lang: String = "en") {
        language = lang
        prefs.push(PREFS_LANGUAGE_KEY, language, CommitStrategy.APPLY)
        applyLang()
    }

    fun updateNotifications(enabled: Boolean) {
        notifications = enabled
        prefs.push(PREFS_NOTIFICATIONS_KEY, enabled, CommitStrategy.APPLY)
    }

    private fun applyTheme() {
        AppCompatDelegate.setDefaultNightMode(
            if (darkMode) AppCompatDelegate.MODE_NIGHT_YES
            else AppCompatDelegate.MODE_NIGHT_NO
        )
    }

    fun toggleTheme() {
        darkMode = !darkMode
        prefs.push(PREFS_THEME_KEY, darkMode, CommitStrategy.APPLY)
        applyTheme()
    }
}