package um.feri.student.mark.pora_kolokvij_naloga

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import um.feri.student.mark.pora_kolokvij_naloga.databinding.ActivityMainBinding
import um.feri.student.mark.pora_kolokvij_naloga.databinding.ActivityMenuBinding
import kotlin.system.exitProcess

class MenuActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMenuBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMenuBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        binding.openStandard.setOnClickListener { startActivity(Intent(this, StandardActivity::class.java)) }
        binding.openCrypto.setOnClickListener { startActivity(Intent(this, CryptoActivity::class.java)) }
        binding.openQueue.setOnClickListener { startActivity(Intent(this, QueueActivity::class.java)) }
        binding.openBase64.setOnClickListener { startActivity(Intent(this, Base64Activity::class.java)) }
        binding.exitButton.setOnClickListener {
            finishAffinity()
            exitProcess(0)
        }
    }
}