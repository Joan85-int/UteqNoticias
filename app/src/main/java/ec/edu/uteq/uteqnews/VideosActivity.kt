package ec.edu.uteq.uteqnews

import android.graphics.Color
import android.os.Bundle
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class VideosActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.parseColor("#041F09")
        setContentView(R.layout.activity_lista)

        findViewById<TextView>(R.id.tvTituloLista).text = "Resúmenes Semanales"
        val lista = findViewById<ListView>(R.id.lvLista)

        lifecycleScope.launch {
            try {
                lista.adapter = VideoAdapter(Repo.videos())
            } catch (e: Exception) {
                Toast.makeText(this@VideosActivity, "Error al cargar videos", Toast.LENGTH_SHORT).show()
            }
        }
    }
}