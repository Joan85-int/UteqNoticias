package ec.edu.uteq.uteqnews

import android.graphics.Color
import android.os.Bundle
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class NoticiasActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.parseColor("#041F09")
        setContentView(R.layout.activity_lista)

        findViewById<TextView>(R.id.tvTituloLista).text = "Noticias UTEQ"
        val lista = findViewById<ListView>(R.id.lvLista)

        lifecycleScope.launch {
            try {
                lista.adapter = NoticiaAdapter(Repo.noticias())
            } catch (e: Exception) {
                Toast.makeText(this@NoticiasActivity, "Error al cargar noticias", Toast.LENGTH_SHORT).show()
            }
        }
    }
}