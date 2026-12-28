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
import um.feri.student.mark.pora_kolokvij_naloga.databinding.ActivityBase64Binding
import um.feri.student.mark.pora_kolokvij_naloga.databinding.ActivityStandardBinding

class Base64Activity : AppCompatActivity() {
    private lateinit var binding: ActivityBase64Binding
    private lateinit var prefsBase64: KsPrefs

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityBase64Binding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        // Inicializacija
        prefsBase64 = KsPrefs(applicationContext, PREFS_BASE64_FILE_NAME) {
            encryptionType = EncryptionType.Base64()
            autoSave = AutoSavePolicy.AUTOMATIC
            commitStrategy = CommitStrategy.APPLY
            mode = Context.MODE_PRIVATE
            charset = Charsets.UTF_8
            keyRegex = null
        }

        binding.usernameKeyBase64.text = getString(R.string.base64_key, PREFS_USERNAME)
        binding.passwordKeyBase64.text = getString(R.string.base64_key, PREFS_PASSWORD)
        binding.appKeyBase64.text = getString(R.string.base64_key, PREFS_APP_NAME)
        showValues()

        binding.buttonBase64.setOnClickListener { saveValues() }
        binding.backButtonBase64.setOnClickListener { finish() }
    }

    private fun showValues() {
        binding.usernameValueBase64.setText(prefsBase64.pull(PREFS_USERNAME, ""))
        binding.passwordValueBase64.setText(prefsBase64.pull(PREFS_PASSWORD, ""))
        binding.appValueBase64.setText(prefsBase64.pull(PREFS_APP_NAME, ""))
    }

    private fun put(key: String, value: String) {
        prefsBase64.push(key, value)
    }

    private fun saveValues() {
        put(PREFS_USERNAME, binding.usernameValueBase64.text.toString())
        put(PREFS_PASSWORD, binding.passwordValueBase64.text.toString())
        put(PREFS_APP_NAME, binding.appValueBase64.text.toString())
        Toast.makeText(
            this,
            "Vrednosti shranjene v formatu Base64!",
            Toast.LENGTH_SHORT
        ).show()
    }
}