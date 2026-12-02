package ec.edu.uteq.uteqnews

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView

class NoticiaAdapter(private val items: List<Noticia>) : BaseAdapter() {
    override fun getCount() = items.size
    override fun getItem(position: Int) = items[position]
    override fun getItemId(position: Int) = items[position].id
    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val v = convertView ?: LayoutInflater.from(parent.context)
            .inflate(R.layout.item_noticia, parent, false)
        Binder.noticia(v, items[position])
        return v
    }
}

class VideoAdapter(private val items: List<VideoYt>) : BaseAdapter() {
    override fun getCount() = items.size
    override fun getItem(position: Int) = items[position]
    override fun getItemId(position: Int) = items[position].id
    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val v = convertView ?: LayoutInflater.from(parent.context)
            .inflate(R.layout.item_video, parent, false)
        Binder.video(v, items[position])
        return v
    }
}

class RevistaAdapter(private val items: List<Revista>) : BaseAdapter() {
    override fun getCount() = items.size
    override fun getItem(position: Int) = items[position]
    override fun getItemId(position: Int) = items[position].id
    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val v = convertView ?: LayoutInflater.from(parent.context)
            .inflate(R.layout.item_revista, parent, false)
        Binder.revista(v, items[position])
        return v
    }
}

/** Adaptador con varios tipos de fila: secciones, noticias, videos y revistas. */
class FeedAdapter(private val items: List<FeedItem>) : BaseAdapter() {

    override fun getCount() = items.size
    override fun getItem(position: Int) = items[position]
    override fun getItemId(position: Int) = position.toLong()
    override fun getViewTypeCount() = 4
    override fun getItemViewType(position: Int) = when (items[position]) {
        is FeedItem.Seccion -> 0
        is FeedItem.NoticiaItem -> 1
        is FeedItem.VideoItem -> 2
        is FeedItem.RevistaItem -> 3
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val inflater = LayoutInflater.from(parent.context)
        return when (val item = items[position]) {
            is FeedItem.Seccion -> {
                val v = convertView ?: inflater.inflate(R.layout.item_seccion, parent, false)
                v.findViewById<TextView>(R.id.tvSeccion).text = item.titulo
                v.findViewById<TextView>(R.id.tvVerTodo).setOnClickListener {
                    v.context.startActivity(Intent(v.context, item.destino))
                }
                v
            }
            is FeedItem.NoticiaItem -> {
                val v = convertView ?: inflater.inflate(R.layout.item_noticia, parent, false)
                Binder.noticia(v, item.n)
                v
            }
            is FeedItem.VideoItem -> {
                val v = convertView ?: inflater.inflate(R.layout.item_video, parent, false)
                Binder.video(v, item.v)
                v
            }
            is FeedItem.RevistaItem -> {
                val v = convertView ?: inflater.inflate(R.layout.item_revista, parent, false)
                Binder.revista(v, item.r)
                v
            }
        }
    }
}
