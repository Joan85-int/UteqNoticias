package ec.edu.uteq.uteqnews

import android.graphics.Color
import android.os.Bundle
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class RevistasActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.parseColor("#041F09")
        setContentView(R.layout.activity_lista)

        findViewById<TextView>(R.id.tvTituloLista).text = "Revista Mensual UTEQ"
        val lista = findViewById<ListView>(R.id.lvLista)

        lifecycleScope.launch {
            try {
                lista.adapter = RevistaAdapter(Repo.revistas())
            } catch (e: Exception) {
                Toast.makeText(this@RevistasActivity, "Error al cargar revistas", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
