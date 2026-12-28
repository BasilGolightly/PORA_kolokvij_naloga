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
import um.feri.student.mark.pora_kolokvij_naloga.databinding.ActivityQueueBinding

class QueueActivity : AppCompatActivity() {
    private lateinit var binding: ActivityQueueBinding
    private lateinit var prefs: KsPrefs

    /*
    companion object {
        private val pending = mutableMapOf<String, String>()
    }
    */

    // čakalna vrsta preživi ponovno ustvarjanje activityja (npr. rotacijo)
    private val pending = mutableMapOf<String, String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityQueueBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        prefs = KsPrefs(applicationContext, PREFS_QUEUE_FILE_NAME) {
            encryptionType = EncryptionType.PlainText()
            autoSave = AutoSavePolicy.AUTOMATIC
            commitStrategy = CommitStrategy.COMMIT
            mode = Context.MODE_PRIVATE
            charset = Charsets.UTF_8
            keyRegex = null
        }

        binding.usernameKeyQueue.text = getString(R.string.queue_key, PREFS_USERNAME)
        binding.passwordKeyQueue.text = getString(R.string.queue_key, PREFS_PASSWORD)
        binding.appKeyQueue.text = getString(R.string.queue_key, PREFS_APP_NAME)
        showValues()

        binding.queueButton.setOnClickListener { saveValues() }
        binding.queueSaveButton.setOnClickListener { saveQueue() }
        binding.backButtonQueue.setOnClickListener { finish() }
    }

    private fun showValues() {
        binding.usernameValueQueue.setText(prefs.pull(PREFS_USERNAME, ""))
        binding.passwordValueQueue.setText(prefs.pull(PREFS_PASSWORD, ""))
        binding.appValueQueue.setText(prefs.pull(PREFS_APP_NAME, ""))
    }

    private fun put(key: String, value: String) {
        pending[key] = value
    }

    private fun saveValues() {
        put(PREFS_USERNAME, binding.usernameValueQueue.text.toString())
        put(PREFS_PASSWORD, binding.passwordValueQueue.text.toString())
        put(PREFS_APP_NAME, binding.appValueQueue.text.toString())
        Toast.makeText(this, "Vrednosti so v čakalni vrsti. Rabiš jih še shraniti!", Toast.LENGTH_SHORT).show()
    }

    private fun saveQueue() {
        // queue() in save() v KsPrefs 2.4.1 ne zapišeta vrednosti, zato uporabimo push()
        pending.forEach { (key, value) -> prefs.push(key, value) }
        pending.clear()
        showValues()
        Toast.makeText(this, "Vrednosti shranjene v XML.", Toast.LENGTH_SHORT).show()
    }
}