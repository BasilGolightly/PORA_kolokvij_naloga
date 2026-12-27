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
const val PREFS_CRYPTO_FILE_NAME: String = "crypto_data"
const val PREFS_CRYPTO_ALIAS: String = "pora_kn_alias"
const val PREFS_QUEUE_FILE_NAME: String = "queue_data"
const val PREFS_USERNAME: String = "USERNAME"
const val PREFS_PASSWORD: String = "PASSWORD"
const val PREFS_APP_NAME: String = "APP_NAME"

class AppManager: Application() {
    private lateinit var prefs: KsPrefs
    private lateinit var cryptoPrefs: KsPrefs
    private lateinit var queuePrefs: KsPrefs

    // default vals
    private var username = "JanezNovak"
    private var password = "SuperSafePass123"
    private var appName = "PORA_KN"

    private var usernameCrypto = "JanezNovak"
    private var passwordCrypto = "SuperSafePass123"
    private var appNameCrypto = "PORA_KN"

    private var usernameQueue = "JanezNovak"
    private var passwordQueue = "SuperSafePass123"
    private var appNameQueue = "PORA_KN"

    override fun onCreate() {
        super.onCreate()

        /* ----- INICIALIZACIJA ----- */
        cryptoPrefs = KsPrefs(
            appContext = applicationContext,
            namespace = PREFS_CRYPTO_FILE_NAME
        ){
            encryptionType = EncryptionType.KeyStore(alias = PREFS_CRYPTO_ALIAS) // Android Keystore
            autoSave = AutoSavePolicy.AUTOMATIC // vsak `push()` se avtomatsko shrani v XML
            commitStrategy = CommitStrategy.APPLY // asinhrono, atomična operacija
            mode = Context.MODE_PRIVATE
            charset = Charsets.UTF_8
            keyRegex = null
        }

        prefs = KsPrefs(
            appContext = applicationContext,
            namespace = PREFS_FILE_NAME
        ){
            encryptionType = EncryptionType.PlainText() // Plain text
            autoSave = AutoSavePolicy.AUTOMATIC // vsak `push()` se avtomatsko shrani v XML
            commitStrategy = CommitStrategy.APPLY // asinhrono, atomična operacija
            mode = Context.MODE_PRIVATE
            charset = Charsets.UTF_8
            keyRegex = null
        }

        queuePrefs = KsPrefs(
            appContext = applicationContext,
            namespace = PREFS_QUEUE_FILE_NAME
        ){
            encryptionType = EncryptionType.Base64() // Base 64
            autoSave = AutoSavePolicy.AUTOMATIC // vsak `push()` se avtomatsko shrani v XML
            commitStrategy = CommitStrategy.COMMIT // sinhrono
            mode = Context.MODE_PRIVATE
            charset = Charsets.UTF_8
            keyRegex = null
        }

        fetchStandard()
        fetchCrypto()
        fetchQueue()
    }

    fun fetchStandard(){
        username = prefs.pull(PREFS_USERNAME, "JanezNovak")
        password = prefs.pull(PREFS_PASSWORD, "SuperSafePass123")
        appName = prefs.pull(PREFS_APP_NAME, "PORA_KN")
    }

    fun fetchCrypto(){
        usernameCrypto = cryptoPrefs.pull(PREFS_USERNAME, "JanezNovak")
        passwordCrypto = cryptoPrefs.pull(PREFS_PASSWORD, "SuperSafePass123")
        appNameCrypto = cryptoPrefs.pull(PREFS_APP_NAME, "PORA_KN")
    }

    fun fetchQueue(){
        usernameQueue = queuePrefs.pull(PREFS_USERNAME, "JanezNovak")
        passwordQueue = queuePrefs.pull(PREFS_PASSWORD, "SuperSafePass123")
        appNameQueue = queuePrefs.pull(PREFS_APP_NAME, "PORA_KN")
    }

    fun saveStandard(key: String, value: String){
        prefs.push(key, value)
    }

    fun getStandard(key: String): String{
        return prefs.pull(key, "")
    }

    fun saveCrypto(key: String, value: String){
        cryptoPrefs.push(key, value)
    }

    fun getCrypto(key: String): String{
        return cryptoPrefs.pull(key, "")
    }

    fun queuePref(key: String, value: String){
        queuePrefs.queue(key, value)
    }

    fun getQueue(key: String): String{
        return queuePrefs.pull(key, "")
    }

    fun saveQueue(){
        queuePrefs.save()
    }
}