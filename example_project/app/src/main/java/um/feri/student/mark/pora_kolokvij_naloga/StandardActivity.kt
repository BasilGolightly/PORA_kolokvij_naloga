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
import um.feri.student.mark.pora_kolokvij_naloga.databinding.ActivityStandardBinding

class StandardActivity : AppCompatActivity() {
    private lateinit var binding: ActivityStandardBinding
    private lateinit var prefs: KsPrefs

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityStandardBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        prefs = KsPrefs(applicationContext, PREFS_FILE_NAME) {
            encryptionType = EncryptionType.PlainText()
            autoSave = AutoSavePolicy.AUTOMATIC
            commitStrategy = CommitStrategy.APPLY
            mode = Context.MODE_PRIVATE
            charset = Charsets.UTF_8
            keyRegex = null
        }

        binding.usernameKey.text = getString(R.string.non_crypto_key, PREFS_USERNAME)
        binding.passwordKey.text = getString(R.string.non_crypto_key, PREFS_PASSWORD)
        binding.appKey.text = getString(R.string.non_crypto_key, PREFS_APP_NAME)
        showValues()

        binding.nonCryptoButton.setOnClickListener { saveValues() }
        binding.backButtonStandard.setOnClickListener { finish() }
    }

    private fun showValues() {
        binding.usernameValue.setText(prefs.pull(PREFS_USERNAME, ""))
        binding.passwordValue.setText(prefs.pull(PREFS_PASSWORD, ""))
        binding.appValue.setText(prefs.pull(PREFS_APP_NAME, ""))
    }

    private fun put(key: String, value: String) {
        prefs.push(key, value)
    }

    private fun saveValues() {
        put(PREFS_USERNAME, binding.usernameValue.text.toString())
        put(PREFS_PASSWORD, binding.passwordValue.text.toString())
        put(PREFS_APP_NAME, binding.appValue.text.toString())
        Toast.makeText(this, "Vrednosti shranjene!", Toast.LENGTH_SHORT).show()
    }
}