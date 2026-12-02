package ec.edu.uteq.uteqnews

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Noticia(
    val id: Long,
    val categoria: String = "",
    val titulo: String = "",
    @SerialName("imagen") val imagenUrl: String = "",
    @SerialName("fecha_publicacion") val fecha: String = "",
    @SerialName("url") val enlace: String = ""
)

@Serializable
data class VideoYt(
    val id: Long,
    val titulo: String = "",
    @SerialName("imagen") val imagenUrl: String = "",
    @SerialName("fecha_publicacion") val fecha: String = "",
    @SerialName("url") val enlace: String = ""
)

@Serializable
data class Revista(
    val id: Long,
    val titulo: String = "",
    val anio: Int = 0,
    val mes: Int = 0,
    @SerialName("imagen") val imagenUrl: String = "",
    @SerialName("url") val enlace: String = ""
)

sealed class FeedItem {
    data class Seccion(val titulo: String, val destino: Class<*>) : FeedItem()
    data class NoticiaItem(val n: Noticia) : FeedItem()
    data class VideoItem(val v: VideoYt) : FeedItem()
    data class RevistaItem(val r: Revista) : FeedItem()
}