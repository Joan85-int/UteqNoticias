package ec.edu.uteq.uteqnews

import android.annotation.SuppressLint
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import com.bumptech.glide.Glide
import java.text.SimpleDateFormat
import java.util.Locale

object Binder {

    fun abrir(ctx: Context, url: String) {
        try {
            ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
        } catch (e: Exception) {
            Toast.makeText(ctx, "No se pudo abrir el enlace", Toast.LENGTH_SHORT).show()
        }
    }

    fun fecha(iso: String): String = try {
        val entrada = SimpleDateFormat("yyyy-MM-dd", Locale.US).parse(iso.take(10))
        SimpleDateFormat("dd MMM yyyy", Locale("es", "EC")).format(entrada!!)
    } catch (e: Exception) {
        iso
    }

    fun noticia(v: View, n: Noticia) {
        v.findViewById<TextView>(R.id.tvCategoria).text = n.categoria
        v.findViewById<TextView>(R.id.tvTitular).text = n.titulo
        v.findViewById<TextView>(R.id.tvFechaNoticia).text = fecha(n.fecha)
        val img = v.findViewById<ImageView>(R.id.imgNoticia)
        Glide.with(v.context).load(n.imagenUrl).into(img)
        val click = View.OnClickListener { abrir(v.context, n.enlace) }
        v.setOnClickListener(click)
        v.findViewById<TextView>(R.id.tvLeer).setOnClickListener(click)
    }

    fun video(v: View, vd: VideoYt) {
        v.findViewById<TextView>(R.id.tvTituloVideo).text = vd.titulo
        v.findViewById<TextView>(R.id.tvFechaVideo).text = fecha(vd.fecha)
        val img = v.findViewById<ImageView>(R.id.imgVideo)
        Glide.with(v.context).load(vd.imagenUrl).into(img)
        val click = View.OnClickListener { reproducirVideoInterno(v.context, vd.titulo, vd.enlace) }
        v.setOnClickListener(click)
        img.setOnClickListener(click)
        v.findViewById<TextView>(R.id.tvVer).setOnClickListener(click)
    }

    fun revista(v: View, r: Revista) {
        v.findViewById<TextView>(R.id.tvTitulo).text = r.titulo
        v.findViewById<TextView>(R.id.tvFecha).text = "Año: ${r.anio} · Mes ${r.mes}"
        val img = v.findViewById<ImageView>(R.id.imgPortada)
        Glide.with(v.context).load(r.imagenUrl).into(img)
        val click = View.OnClickListener { abrir(v.context, r.enlace) }
        img.setOnClickListener(click)
        v.findViewById<TextView>(R.id.tvEnlace).setOnClickListener(click)
    }

    private fun extraerIdYoutube(url: String): String? {
        val regex = Regex("(?:youtube\\.com/(?:watch\\?v=|shorts/|embed/)|youtu\\.be/)([a-zA-Z0-9_-]{11})")
        return regex.find(url)?.groupValues?.get(1)
    }

    @SuppressLint("SetJavaScriptEnabled")
    private fun reproducirVideoInterno(ctx: Context, titulo: String, url: String) {
        val videoId = extraerIdYoutube(url)
        val urlFinal = if (videoId != null) {
            "https://m.youtube.com/shorts/$videoId"
        } else {
            url
        }

        val dialog = Dialog(ctx)
        val vista = LayoutInflater.from(ctx).inflate(R.layout.dialog_video, null)
        dialog.setContentView(vista)
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        dialog.window?.setLayout(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        )

        vista.findViewById<TextView>(R.id.tvTituloReproductor).text = titulo
        val webView = vista.findViewById<WebView>(R.id.webViewVideo)

        webView.settings.javaScriptEnabled = true
        webView.settings.domStorageEnabled = true
        webView.settings.mediaPlaybackRequiresUserGesture = false
        webView.isVerticalScrollBarEnabled = false
        webView.webChromeClient = WebChromeClient()

        val cssLimpio = "ytm-mobile-topbar-renderer, header, ytm-pivot-bar-renderer, .reel-player-overlay-actions, ytm-reel-player-overlay-renderer .button-container, ytm-reel-metapanel-renderer, .ytm-reel-player-header-renderer { display: none !important; opacity: 0 !important; } body, html { background: #000 !important; overflow: hidden !important; }"
        val jsInyectar = "javascript:(function(){ var s=document.getElementById('uteq-clean'); if(!s){ s=document.createElement('style'); s.id='uteq-clean'; s.textContent='$cssLimpio'; document.head.appendChild(s); } })()"

        webView.webViewClient = object : WebViewClient() {
            override fun shouldOverrideUrlLoading(view: WebView?, request: WebResourceRequest?): Boolean {
                val destino = request?.url?.toString() ?: return false
                return !(destino.startsWith("http://") || destino.startsWith("https://"))
            }

            override fun onPageCommitVisible(view: WebView?, url: String?) {
                super.onPageCommitVisible(view, url)
                view?.evaluateJavascript(jsInyectar, null)
            }

            override fun onPageFinished(view: WebView?, url: String?) {
                super.onPageFinished(view, url)
                view?.evaluateJavascript(jsInyectar, null)
            }
        }

        webView.loadUrl(urlFinal)

        vista.findViewById<TextView>(R.id.btnCerrarVideo).setOnClickListener {
            webView.destroy()
            dialog.dismiss()
        }
        dialog.setOnDismissListener {
            webView.destroy()
        }

        dialog.show()
    }
}