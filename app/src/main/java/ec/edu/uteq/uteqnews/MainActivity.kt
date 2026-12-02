package ec.edu.uteq.uteqnews

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.card.MaterialCardView
import java.util.Calendar

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.parseColor("#041F09")
        setContentView(R.layout.activity_main)

        val hora = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        val saludo = when {
            hora < 12 -> "Buenos días, Comunidad UTEQ"
            hora < 19 -> "Buenas tardes, Comunidad UTEQ"
            else -> "Buenas noches, Comunidad UTEQ"
        }
        findViewById<TextView>(R.id.tvSaludo).text = saludo

        findViewById<MaterialCardView>(R.id.cardNoticias).setOnClickListener {
            startActivity(Intent(this, NoticiasActivity::class.java))
        }

        findViewById<MaterialCardView>(R.id.cardVideos).setOnClickListener {
            startActivity(Intent(this, VideosActivity::class.java))
        }

        findViewById<MaterialCardView>(R.id.cardRevistas).setOnClickListener {
            startActivity(Intent(this, RevistasActivity::class.java))
        }
    }
}