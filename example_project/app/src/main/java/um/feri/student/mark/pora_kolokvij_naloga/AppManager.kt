package um.feri.student.mark.pora_kolokvij_naloga

import android.app.Application
import android.content.Context
import android.util.AtomicFile
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.ProcessLifecycleOwner
import com.cioccarellia.ksprefs.KsPrefs
import com.cioccarellia.ksprefs.config.EncryptionType
import com.cioccarellia.ksprefs.config.model.AutoSavePolicy
import com.cioccarellia.ksprefs.config.model.CommitStrategy
import java.io.File
import java.util.UUID

// --- shared preferences ---
// path: /data/data/[package.name]/shared_prefs/[FILE_NAME].xml
const val PREFS_FILE_NAME: String = "normal_data"
const val PREFS_BASE64_FILE_NAME: String = "base64_data"
const val PREFS_CRYPTO_FILE_NAME: String = "crypto_data"
const val PREFS_CRYPTO_ALIAS: String = "pora_kn_alias"
const val PREFS_QUEUE_FILE_NAME: String = "queue_data"
const val PREFS_USERNAME: String = "USERNAME"
const val PREFS_PASSWORD: String = "PASSWORD"
const val PREFS_APP_NAME: String = "APP_NAME"

class AppManager: Application()