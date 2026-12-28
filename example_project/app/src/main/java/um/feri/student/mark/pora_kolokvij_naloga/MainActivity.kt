package um.feri.student.mark.pora_kolokvij_naloga

import android.app.Application
import android.app.PendingIntent.getActivity
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import um.feri.student.mark.pora_kolokvij_naloga.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var app: AppManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        app = application as AppManager

        /*
        setupStandard()
        setupCrypto()
        setupQueue()
         */
    }

    /*
    fun saveStandard(){
        app.saveStandard(PREFS_USERNAME, binding.usernameValue.text.toString())
        app.saveStandard(PREFS_PASSWORD, binding.passwordValue.text.toString())
        app.saveStandard(PREFS_APP_NAME, binding.appValue.text.toString())

        Toast.makeText(
            applicationContext,
            "Standardne vrednosti shranjene!",
            Toast.LENGTH_SHORT
        ).show();

        binding.usernameKey.text = getString(R.string.non_crypto_key, PREFS_USERNAME)
        binding.passwordKey.text = getString(R.string.non_crypto_key, PREFS_PASSWORD)
        binding.appKey.text = getString(R.string.non_crypto_key, PREFS_APP_NAME)
    }

    fun saveCrypto(){
        app.saveCrypto(PREFS_USERNAME, binding.usernameValueCrypto.text.toString())
        app.saveCrypto(PREFS_PASSWORD, binding.passwordValueCrypto.text.toString())
        app.saveCrypto(PREFS_APP_NAME, binding.appValueCrypto.text.toString())

        Toast.makeText(
            applicationContext,
            "Crypto vrednosti shranjene!",
            Toast.LENGTH_SHORT
        ).show();

        binding.usernameValueCrypto.setText(app.getCrypto(PREFS_USERNAME))
        binding.passwordValueCrypto.setText(app.getCrypto(PREFS_PASSWORD))
        binding.appValueCrypto.setText(app.getCrypto(PREFS_APP_NAME))
    }

    fun putInQueue(){
        app.queuePref(PREFS_USERNAME, binding.usernameValueQueue.text.toString())
        app.queuePref(PREFS_PASSWORD, binding.passwordValueQueue.text.toString())
        app.queuePref(PREFS_APP_NAME, binding.appValueQueue.text.toString())

        Toast.makeText(
            applicationContext,
            "Vrednosti so čakalni vrsti. Rabiš jih še shraniti!!!",
            Toast.LENGTH_LONG
        ).show();
    }

    fun saveQueue(){
        app.saveQueue()

        Toast.makeText(
            applicationContext,
            "Vrednosti shranjene v XML. Čakalna vrsta je zdaj prazna.",
            Toast.LENGTH_LONG
        ).show();

        binding.usernameValueQueue.setText(app.getQueue(PREFS_USERNAME))
        binding.passwordValueQueue.setText(app.getQueue(PREFS_PASSWORD))
        binding.appValueQueue.setText(app.getQueue(PREFS_APP_NAME))
    }

    fun setupStandard(){
        binding.usernameKey.text = getString(R.string.non_crypto_key, PREFS_USERNAME)
        binding.passwordKey.text = getString(R.string.non_crypto_key, PREFS_PASSWORD)
        binding.appKey.text = getString(R.string.non_crypto_key, PREFS_APP_NAME)

        binding.usernameValue.setText(app.getStandard(PREFS_USERNAME))
        binding.passwordValue.setText(app.getStandard(PREFS_PASSWORD))
        binding.appValue.setText(app.getStandard(PREFS_APP_NAME))

        binding.nonCryptoButton.setOnClickListener { saveStandard() }
    }

    fun setupCrypto(){
        binding.usernameKeyCrypto.text = getString(R.string.crypto_key, PREFS_USERNAME)
        binding.passwordKeyCrypto.text = getString(R.string.crypto_key, PREFS_PASSWORD)
        binding.appKeyCrypto.text = getString(R.string.crypto_key, PREFS_APP_NAME)

        binding.usernameValueCrypto.setText(app.getCrypto(PREFS_USERNAME))
        binding.passwordValueCrypto.setText(app.getCrypto(PREFS_PASSWORD))
        binding.appValueCrypto.setText(app.getCrypto(PREFS_APP_NAME))

        binding.cryptoButton.setOnClickListener { saveCrypto() }
    }

    fun setupQueue(){
        binding.usernameKeyQueue.text = getString(R.string.queue_key, PREFS_USERNAME)
        binding.passwordKeyQueue.text = getString(R.string.queue_key, PREFS_PASSWORD)
        binding.appKeyQueue.text = getString(R.string.queue_key, PREFS_APP_NAME)

        binding.usernameValueQueue.setText(app.getQueue(PREFS_USERNAME))
        binding.passwordValueQueue.setText(app.getQueue(PREFS_PASSWORD))
        binding.appValueQueue.setText(app.getQueue(PREFS_APP_NAME))

        binding.queueButton.setOnClickListener { putInQueue() }
        binding.queueSaveButton.setOnClickListener { saveQueue() }
    }

    */
}