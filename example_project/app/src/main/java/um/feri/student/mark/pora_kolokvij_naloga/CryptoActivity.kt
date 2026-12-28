package um.feri.student.mark.pora_kolokvij_naloga

import android.content.Context
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.cioccarellia.ksprefs.KsPrefs
import com.cioccarellia.ksprefs.config.EncryptionType
import com.cioccarellia.ksprefs.config.model.AutoSavePolicy
import com.cioccarellia.ksprefs.config.model.CommitStrategy
import um.feri.student.mark.pora_kolokvij_naloga.databinding.ActivityCryptoBinding

class CryptoActivity : AppCompatActivity() {
    private lateinit var binding: ActivityCryptoBinding
    private lateinit var prefs: KsPrefs

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityCryptoBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        prefs = KsPrefs(applicationContext, PREFS_CRYPTO_FILE_NAME) {
            encryptionType = EncryptionType.KeyStore(alias = PREFS_CRYPTO_ALIAS)
            autoSave = AutoSavePolicy.AUTOMATIC
            commitStrategy = CommitStrategy.APPLY
            mode = Context.MODE_PRIVATE
            charset = Charsets.UTF_8
            keyRegex = null
        }

        binding.usernameKeyCrypto.text = getString(R.string.crypto_key, PREFS_USERNAME)
        binding.passwordKeyCrypto.text = getString(R.string.crypto_key, PREFS_PASSWORD)
        binding.appKeyCrypto.text = getString(R.string.crypto_key, PREFS_APP_NAME)
        showValues()

        binding.cryptoButton.setOnClickListener { saveValues() }
        binding.backButtonCrypto.setOnClickListener { finish() }
    }

    private fun showValues() {
        binding.usernameValueCrypto.setText(prefs.pull(PREFS_USERNAME, ""))
        binding.passwordValueCrypto.setText(prefs.pull(PREFS_PASSWORD, ""))
        binding.appValueCrypto.setText(prefs.pull(PREFS_APP_NAME, ""))
    }

    private fun put(key: String, value: String) {
        prefs.push(key, value)
    }

    private fun saveValues() {
        put(PREFS_USERNAME, binding.usernameValueCrypto.text.toString())
        put(PREFS_PASSWORD, binding.passwordValueCrypto.text.toString())
        put(PREFS_APP_NAME, binding.appValueCrypto.text.toString())
        Toast.makeText(
            this,
            "Šifrirane vrednosti shranjene!",
            Toast.LENGTH_SHORT
        ).show()
    }
}