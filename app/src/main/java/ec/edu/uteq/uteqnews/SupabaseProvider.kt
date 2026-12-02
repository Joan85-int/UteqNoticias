package ec.edu.uteq.uteqnews

import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Order
import io.github.jan.supabase.serializer.KotlinXSerializer
import kotlinx.serialization.json.Json

object SupabaseProvider {
    val client = createSupabaseClient(
        supabaseUrl = "https://gjpgkqyqdantvztsieij.supabase.co",
        supabaseKey = "sb_publishable_OeryGfUYqhGnL38TVWxm4A_kRcjMnSE"
    ) {
        defaultSerializer = KotlinXSerializer(Json {
            ignoreUnknownKeys = true
            coerceInputValues = true
        })
        install(Postgrest)
    }
}

object Repo {
    suspend fun noticias(): List<Noticia> =
        SupabaseProvider.client.from("noticias").select {
            order("fecha_publicacion", Order.DESCENDING)
            limit(10)
        }.decodeList<Noticia>()

    suspend fun videos(): List<VideoYt> =
        SupabaseProvider.client.from("videos_youtube").select {
            order("fecha_publicacion", Order.DESCENDING)
            limit(10)
        }.decodeList<VideoYt>()

    suspend fun revistas(): List<Revista> =
        SupabaseProvider.client.from("revistas").select {
            order("anio", Order.DESCENDING)
            order("mes", Order.DESCENDING)
            order("id", Order.ASCENDING)
            limit(10)
        }.decodeList<Revista>()
}