# 🎓 UTEQ — Portal Digital Institucional (Android)

Aplicación móvil nativa para Android desarrollada en **Kotlin**, diseñada para mantener informada a la comunidad universitaria de la **Universidad Técnica Estatal de Quevedo (UTEQ)** mediante un diseño moderno tipo *Bento Grid*, reproducción multimedia integrada y consulta directa de publicaciones institucionales.

---

## ✨ Características Principales

* **🏠 Dashboard Moderno (Estilo Bento Grid):**
  * Cabecera curva institucional con saludo dinámico según la hora del día (*Buenos días / Buenas tardes / Buenas noches*).
  * Navegación asimétrica con acceso rápido a noticias, resúmenes audiovisuales y revistas mensuales.
* **📰 Noticias UTEQ:**
  * Listado de las últimas 10 noticias institucionales con diseño editorial horizontal, etiquetas de categoría y lectura directa.
* **🎬 Resúmenes Semanales (Reproductor Interno):**
  * Tarjetas multimedia en modo oscuro (*Dark Mode*).
  * Reproducción integrada dentro de la propia aplicación mediante `WebView` optimizado (sin redirecciones externas a la app de YouTube ni elementos distractores).
* **📚 Revista Mensual UTEQ:**
  * Catálogo editorial con portadas verticales y acceso directo a las ediciones en formato PDF.

---

## 🛠️ Tecnologías y Arquitectura

* **Lenguaje:** Kotlin
* **Interfaz de Usuario:** XML, Material Design 3 (`MaterialCardView`), `RecyclerView`
* **Backend & Base de Datos:** Supabase (PostgreSQL + REST API)
* **Serialización:** `kotlinx.serialization`
* **Carga de Imágenes:** Glide
* **Reproducción Multimedia:** Android `WebView` con inyección CSS/JS personalizada

---

## 📂 Estructura del Proyecto

```text
app/src/main/java/ec/edu/uteq/uteqnews/
├── MainActivity.kt         # Pantalla principal con diseño Bento Grid y saludo dinámico
├── NoticiasActivity.kt     # Sección de noticias institucionales
├── VideosActivity.kt       # Sección de resúmenes semanales en video
├── RevistasActivity.kt     # Sección de revistas mensuales en PDF
├── Adapters.kt             # Adaptadores para los listados RecyclerView
├── Binder.kt               # Vinculación de vistas y reproductor interno de video
├── Models.kt               # Modelos de datos serializables (Noticia, VideoYt, Revista)
└── SupabaseProvider.kt     # Conexión y consultas a la base de datos en Supabase