# 🗺️ Mi Ruta Personal 2

**Módulo:** PMDM - Programación Multimedia y Dispositivos Móviles  
**Curso:** 2025-2026  
**Centro:** [Nombre del IES]  
**Alumno:** Miguel DV  
**Fecha de entrega:** 22 de febrero de 2026

---

## 📋 Índice

1. [Descripción](#-descripción)
2. [Características](#-características)
3. [Funcionalidades Implementadas](#-funcionalidades-implementadas)
4. [Funcionalidades NO Implementadas](#-funcionalidades-no-implementadas-trabajo-futuro)
5. [Vídeo de Demostración](#-vídeo-de-demostración)
6. [Permisos Solicitados](#-permisos-solicitados)
7. [Documentación Técnica](#-documentación-técnica)
8. [Autor](#-autor)

---

## 📱 Descripción

**Mi Ruta Personal 2** es una aplicación Android nativa que permite a los usuarios grabar y gestionar rutas GPS durante actividades al aire libre como senderismo, running, ciclismo o paseos. La aplicación captura automáticamente la posición GPS en tiempo real, calcula métricas importantes y permite marcar puntos de interés durante el recorrido.

La aplicación está dirigida a **deportistas, senderistas, turistas y cualquier persona** que desee registrar sus recorridos de forma precisa y visual. Es ideal para quienes practican actividades al aire libre y desean llevar un registro detallado de sus rutas, con la posibilidad de guardar fotografías de lugares destacados.

Entre sus **funcionalidades principales** se incluyen: visualización de mapa a pantalla completa con la ubicación actual, grabación de rutas con seguimiento GPS en tiempo real cada 10 segundos, pausado y reanudación de grabaciones, cálculo automático de distancia recorrida, tiempo transcurrido y velocidad media, marcado de waypoints (puntos destacados) con descripción y fotografía opcional, visualización de rutas guardadas con polilíneas en el mapa, gestión completa de rutas almacenadas localmente, y exportación de rutas en formato GPX para compartir con otras aplicaciones.

**Tecnologías utilizadas:** Jetpack Compose para la interfaz de usuario moderna y declarativa, Room Database para la persistencia local de datos, OSMDroid para la visualización de mapas OpenStreetMap, Google Play Services Location para la obtención precisa de la ubicación GPS, arquitectura MVVM (Model-View-ViewModel) para separación de responsabilidades, Kotlin Coroutines y Flow para programación asíncrona, Coil para carga eficiente de imágenes, y FileProvider para compartir archivos de forma segura.

---

## ⚡ Características

### 🏗️ Arquitectura
- **Patrón MVVM (Model-View-ViewModel)** con separación clara de responsabilidades
- **Jetpack Compose** para UI declarativa y reactiva
- **Kotlin Coroutines + Flow** para operaciones asíncronas

### 💾 Persistencia de Datos
- **Room Database** con tres entidades relacionadas:
  - `Ruta`: Información general de la ruta (nombre, distancia, duración, velocidad media)
  - `PuntoRuta`: Coordenadas GPS capturadas cada 10 segundos durante la grabación
  - `Waypoint`: Puntos destacados con descripción, coordenadas y fotografía opcional

### 🗺️ Mapas y Ubicación
- **OSMDroid** para visualización de mapas OpenStreetMap (sin necesidad de API key)
- **Google Play Services Location** para obtención precisa de coordenadas GPS
- Mapa a pantalla completa con controles intuitivos
- Visualización de rutas con polilíneas y marcadores diferenciados

### 📸 Captura de Medios
- Integración con cámara del dispositivo para waypoints
- Almacenamiento seguro de fotografías con **FileProvider**
- Visualización de imágenes en diálogos personalizados

### 🔄 Exportación e Intercambio
- **Exportación de rutas en formato GPX** (estándar de GPS Exchange Format)
- Compatible con apps de senderismo como Wikiloc, Komoot, Strava, etc.
- Sistema de compartir mediante Intent para enviar por WhatsApp, email, Drive, etc.

---

## ✅ Funcionalidades Implementadas

### 1. 🗺️ Visualización de Mapa
- ✅ Mapa a pantalla completa centrado en la ubicación actual
- ✅ Icono personalizado de ubicación estilo Google Maps
- ✅ Botón flotante para recentrar el mapa en la posición actual
- ✅ Solicitud automática de permisos de ubicación al iniciar
- ✅ Zoom y desplazamiento táctil fluido

### 2. 🎬 Grabación de Rutas
- ✅ **Iniciar grabación** con botón Play intuitivo
- ✅ **Pausar grabación** manteniendo el progreso
- ✅ **Reanudar grabación** desde el punto donde se pausó
- ✅ **Detener y guardar** con nombre personalizado
- ✅ **Descartar ruta** sin guardar
- ✅ Guardado automático de ubicación **cada 10 segundos** con actualización en tiempo real
- ✅ Nombre de ruta por defecto: `RUTA_DD/MM/YY_HH:MM:SS`

### 3. 📊 Métricas en Tiempo Real
- ✅ **Distancia acumulada** en metros
- ✅ **Tiempo transcurrido** en formato HH:MM:SS con actualización cada segundo
- ✅ **Velocidad media** en km/h
- ✅ Panel flotante con fondo semitransparente durante la grabación

### 4. 📍 Waypoints (Puntos Destacados)
- ✅ Botón flotante "+ Waypoint" visible solo durante la grabación
- ✅ Añadir descripción personalizada
- ✅ **Captura de fotografía** con la cámara del dispositivo
- ✅ Solicitud de permisos de cámara
- ✅ Visualización de waypoints con icono diferenciado en el mapa
- ✅ **Diálogo de visualización** con lista de waypoints, descripción, coordenadas y fotografías

### 5. 💾 Gestión de Rutas Guardadas
- ✅ **Lista de rutas guardadas** en pestaña dedicada
- ✅ Información resumida: nombre, distancia, duración
- ✅ **Selección de ruta** para visualizar en el mapa
- ✅ Polilínea azul para el recorrido
- ✅ Marcadores rojos para waypoints
- ✅ Panel informativo con métricas completas
- ✅ Botón "Waypoints" para ver puntos destacados con fotos

### 6. 🔄 Exportación GPX (AMPLIACIÓN VOLUNTARIA)
- ✅ **Exportar rutas a formato GPX estándar 1.1**
- ✅ Incluir waypoints como `<wpt>` con coordenadas
- ✅ Timestamps ISO 8601 en cada punto
- ✅ **Botón "Compartir"** en la lista de rutas
- ✅ Intent de compartir con tipo MIME `application/gpx+xml`
- ✅ Compatible con WhatsApp, email, Google Drive, Dropbox, etc.
- ✅ FileProvider configurado correctamente

### 7. ⚙️ Ajustes
- ✅ Botón para **borrar todos los datos** (rutas, puntos y waypoints)
- ✅ Confirmación mediante diálogo antes de eliminar

### 8. 🎨 Interfaz de Usuario
- ✅ **Navegación por pestañas**: Mapa | Rutas | Ajustes
- ✅ Iconos Material Design para mejor UX
- ✅ Botones flotantes con iconos Play/Pause/Stop
- ✅ Diseño responsive y moderno con Jetpack Compose
- ✅ Diálogos personalizados con Material 3
- ✅ Botones flotantes visibles solo en la vista de Mapa

---

## ⏳ Funcionalidades NO Implementadas (Trabajo Futuro)

### 1. 🔄 Grabación en Segundo Plano
**Estado:** ⏳ PENDIENTE  
**Descripción:** Actualmente, si se minimiza la aplicación, la grabación se detiene. Para mejorar la experiencia, sería necesario implementar un **Foreground Service** que mantenga la grabación activa incluso cuando la app está en segundo plano.  
**Impacto:** Mejora significativa de la usabilidad para rutas largas.

### 2. 🗺️ Mapas Offline
**Estado:** ⏳ PENDIENTE  
**Descripción:** La app requiere conexión a internet para descargar los tiles del mapa. Aunque OSMDroid tiene caché automático, sería útil implementar **descarga de mapas offline** para zonas específicas.  
**Impacto:** Uso en zonas sin cobertura móvil.

### 3. 📥 Importación de Rutas GPX
**Estado:** ⏳ PENDIENTE  
**Descripción:** Actualmente se pueden exportar rutas, pero no importar archivos GPX externos. Implementar esta funcionalidad permitiría visualizar rutas de otras apps.  
**Impacto:** Interoperabilidad con otras aplicaciones de senderismo.

### 4. 📈 Gráficos de Elevación
**Estado:** ⏳ PENDIENTE  
**Descripción:** Añadir gráficos de elevación (perfil altimétrico) usando datos de altitud del GPS.  
**Impacto:** Información más completa para senderistas.

### 5. 🔐 Sincronización en la Nube
**Estado:** ⏳ PENDIENTE  
**Descripción:** Implementar backup automático de rutas en Firebase Cloud Storage o similar.  
**Impacto:** Protección de datos y sincronización entre dispositivos.

---

## 🎥 Vídeo de Demostración

**Enlace al vídeo:** [YouTube/Drive/GitHub Releases]

> 📹 *Pendiente de subir. El vídeo mostrará el flujo completo: permisos, grabación de ruta, añadir waypoints con foto, pausar/reanudar, guardar ruta, visualizar ruta guardada, ver waypoints y compartir GPX.*

---

## 🔐 Permisos Solicitados

La aplicación solicita los siguientes permisos en `AndroidManifest.xml`:

```xml
<!-- Conectividad -->
<uses-permission android:name="android.permission.INTERNET" />

<!-- Ubicación GPS -->
<uses-permission android:name="android.permission.ACCESS_FINE_LOCATION" />
<uses-permission android:name="android.permission.ACCESS_COARSE_LOCATION" />

<!-- Cámara para waypoints -->
<uses-permission android:name="android.permission.CAMERA" />

<!-- Característica de cámara (opcional) -->
<uses-feature android:name="android.hardware.camera" android:required="false" />
```

### Justificación de Permisos

| Permiso | Uso | Obligatorio |
|---------|-----|-------------|
| `INTERNET` | Descargar tiles de OpenStreetMap | ✅ Sí |
| `ACCESS_FINE_LOCATION` | Obtener coordenadas GPS precisas | ✅ Sí |
| `ACCESS_COARSE_LOCATION` | Ubicación aproximada como fallback | ✅ Sí |
| `CAMERA` | Capturar fotos en waypoints | ⚠️ Opcional |

**Nota:** Todos los permisos peligrosos se solicitan en tiempo de ejecución siguiendo las mejores prácticas de Android.

---

## 📚 Documentación Técnica

### 📋 Arquitectura MVVM

```
┌─────────────────────────────────────────────────────────────┐
│  ARQUITECTURA DEL PROYECTO                                  │
├─────────────────────────────────────────────────────────────┤
│                                                             │
│  VIEW (UI Layer)                                            │
│  ├─ MainActivity.kt                                         │
│  ├─ Screens/                                                │
│  │  ├─ MapScreen.kt                                         │
│  │  ├─ RoutesScreen.kt                                      │
│  │  ├─ SettingsScreen.kt                                    │
│  │  └─ WaypointDialogs.kt                                   │
│  └─ Components/                                             │
│     └─ BottomNavigationBar.kt                               │
│                                                             │
│  VIEWMODEL (Business Logic)                                 │
│  ├─ RutaGrabacionViewModel.kt                               │
│  ├─ UbicacionViewModel.kt                                   │
│  └─ SensorViewModel.kt                                      │
│                                                             │
│  MODEL (Data Layer)                                         │
│  ├─ Entities/                                               │
│  │  ├─ Ruta.kt                                              │
│  │  ├─ PuntoRuta.kt                                         │
│  │  └─ Waypoint.kt                                          │
│  ├─ Database/                                               │
│  │  ├─ AppDatabase.kt                                       │
│  │  └─ DAOs/                                                │
│  └─ Repositories/                                           │
│     ├─ RutaRepository.kt                                    │
│     ├─ PuntoRutaRepository.kt                               │
│     └─ WaypointRepository.kt                                │
│                                                             │
└─────────────────────────────────────────────────────────────┘
```

### 💾 Modelo de Datos (Room)

```kotlin
@Entity(tableName = "ruta")
data class Ruta(
    @PrimaryKey val id: Long = System.currentTimeMillis(),
    val nombre: String,
    val distancia: Double = 0.0,      // metros
    val duracion: Long = 0L,           // milisegundos
    val velocidadMedia: Double = 0.0   // km/h
)

@Entity(foreignKeys = [ForeignKey(entity = Ruta::class, ...)])
data class PuntoRuta(
    @PrimaryKey val id: Long = System.currentTimeMillis(),
    val rutaId: Long,
    val lat: Double,
    val lng: Double,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(foreignKeys = [ForeignKey(entity = Ruta::class, ...)])
data class Waypoint(
    @PrimaryKey val id: Long = System.currentTimeMillis(),
    val rutaId: Long,
    val lat: Double,
    val lng: Double,
    val descripcion: String,
    val fotoPath: String? = null
)
```

### 🛠️ Tecnologías y Librerías

| Tecnología | Versión | Uso |
|------------|---------|-----|
| **Kotlin** | 1.9+ | Lenguaje principal |
| **Jetpack Compose** | BOM 2024+ | UI declarativa |
| **Room** | 2.6+ | Base de datos local |
| **OSMDroid** | 6.1+ | Visualización de mapas |
| **Play Services Location** | Latest | GPS y ubicación |
| **Coil** | 2.5+ | Carga de imágenes |
| **Coroutines + Flow** | 1.7+ | Programación asíncrona |
| **Material 3** | Latest | Diseño moderno |

### 🔧 Decisiones Técnicas

1. **OSMDroid vs Google Maps**: Se eligió OSMDroid por no requerir API key y ser código abierto.
2. **Room vs SharedPreferences**: Room para datos estructurados relacionales con consultas complejas.
3. **Jetpack Compose**: UI moderna, menos código boilerplate, reactive por diseño.
4. **MVVM**: Separación clara entre UI, lógica de negocio y datos.
5. **FileProvider**: Compartir archivos de forma segura en Android 7+.

### 🐛 Dificultades Encontradas

#### 1. ⏱️ Actualización de Temporizador en Tiempo Real
**Problema:** El temporizador saltaba de 0 a 10 segundos sin mostrar los intermedios.  
**Solución:** Implementar un `tickerJob` separado que actualiza cada segundo, independiente del guardado de ubicaciones cada 10 segundos.

#### 2. 🗺️ Rendimiento con Muchos Marcadores
**Problema:** Mostrar un marcador por cada punto de ruta (cada 10s) saturaba el mapa.  
**Solución:** Usar polilíneas para el recorrido y marcadores solo para waypoints.

#### 3. 📁 FileProvider y Compartir GPX
**Problema:** `IllegalArgumentException` al intentar compartir archivos con URIs file://.  
**Solución:** Configurar correctamente `file_provider_paths.xml` y usar `FileProvider.getUriForFile()`.

#### 4. 📸 Permisos de Cámara en Runtime
**Problema:** Crash al intentar abrir cámara sin permisos.  
**Solución:** Implementar `ActivityResultContracts.RequestPermission()` antes de acceder a la cámara.

#### 5. 🔄 Callbacks Duplicados en MapScreen
**Problema:** El botón "Waypoints" no funcionaba en rutas guardadas.  
**Solución:** Separar callbacks: `onAddWaypoint` para grabar y `onViewWaypoints` para visualizar.

### 📦 Instrucciones de Ejecución

#### Requisitos Previos
- **Android Studio** Hedgehog o superior
- **JDK 11** o superior
- **SDK Android 24+** (Android 7.0)
- Dispositivo físico o emulador con GPS

#### Pasos de Instalación

```bash
# 1. Clonar el repositorio
git clone [URL_DEL_REPO]
cd MiRutaPersonal2

# 2. Asegurar que google-services.json está en app/
# (Ya movido, no requiere acción)

# 3. Sincronizar dependencias de Gradle
./gradlew build

# 4. Ejecutar en dispositivo/emulador
./gradlew installDebug

# O desde Android Studio: Run > Run 'app'
```

#### Configuración Adicional
- **Permisos**: La app solicitará permisos de ubicación y cámara automáticamente.
- **GPS**: Activar ubicación en el dispositivo.
- **Internet**: Necesario para descargar tiles de mapa (primera vez).

#### APK de Prueba
```bash
# Generar APK de release
./gradlew assembleRelease

# APK generado en:
app/build/outputs/apk/release/app-release.apk
```

---

## 👨‍💻 Autor

**Miguel DV**  
📧 Email: [tu-email@ejemplo.com]  
🔗 GitHub: [tu-usuario-github]  
🎓 Módulo: PMDM - Programación Multimedia y Dispositivos Móviles  
🏫 Centro: [Nombre del IES]

---

### 📅 Información del Proyecto

**Última actualización:** 22 de febrero de 2026  
**Estado del proyecto:** ✅ Completado - Listo para producción  
**Versión:** 1.0.1  

**Curso académico:** 2025-2026  
**Fecha de entrega:** 22/02/2026

---

### 📄 Licencia

Este proyecto ha sido desarrollado con fines educativos para el módulo PMDM.

---

### 🙏 Agradecimientos

- Documentación oficial de Android Developers
- Comunidad de OSMDroid
- Stack Overflow
│                                                             │
│  📊  Métricas                                               │
│      └─ Distancia recorrida (metros)                       │
│      └─ Tiempo transcurrido                                │
│      └─ Velocidad media (km/h)                             │
│                                                             │
│  💾  Persistencia                                           │
│      └─ Almacenamiento local con Room                      │
│      └─ Visualización de rutas guardadas                   │
│      └─ Polilíneas y marcadores diferenciados              │
│                                                             │
└─────────────────────────────────────────────────────────────┘
```

---

## 🏗️ Arquitectura

### Patrón Arquitectónico: MVVM (Model-View-ViewModel)

```
┌──────────────────────────────────────────────────────────────────┐
│                         ARQUITECTURA MVVM                        │
├──────────────────────────────────────────────────────────────────┤
│                                                                  │
│  ┌────────────────┐      ┌──────────────────┐                  │
│  │                │      │                  │                  │
│  │  MainActivity  │◄─────┤  ViewModels      │                  │
│  │  (UI/Compose)  │      │  - UbicacionVM   │                  │
│  │                │      │  - RutaGrabacionVM│                 │
│  └────────────────┘      │  - SensorVM      │                  │
│         ▲                └──────────────────┘                  │
│         │                         ▲                            │
│         │                         │                            │
│         │                ┌────────┴─────────┐                  │
│         │                │                  │                  │
│         │                │  Repositories    │                  │
│         │                │  - RutaRepo      │                  │
│         │                │  - PuntoRutaRepo │                  │
│         │                │  - WaypointRepo  │                  │
│         │                └──────────────────┘                  │
│         │                         ▲                            │
│         │                         │                            │
│         │                ┌────────┴─────────┐                  │
│         │                │                  │                  │
│         │                │   Room DAOs      │                  │
│         │                │  - RutaDao       │                  │
│         │                │  - PuntoRutaDao  │                  │
│         │                │  - WaypointDao   │                  │
│         │                └──────────────────┘                  │
│         │                         ▲                            │
│         │                         │                            │
│         │                ┌────────┴─────────┐                  │
│         │                │                  │                  │
│         └────────────────┤   AppDatabase    │                  │
│                          │   (Room/SQLite)  │                  │
│                          └──────────────────┘                  │
│                                                                  │
└──────────────────────────────────────────────────────────────────┘
```

### Componentes Principales

#### 1. **Capa de Presentación (UI)**
- `MainActivity.kt`: Activity principal con Jetpack Compose
- Navegación por pestañas: MAPA | RUTAS | AJUSTES
- Componentes reutilizables: `MapaUbicacion`, `WaypointItem`

#### 2. **Capa de ViewModel**
- `RutaGrabacionViewModel`: Gestión de rutas y waypoints
- `UbicacionViewModel`: Obtención de ubicación GPS
- `SensorViewModel`: Gestión de sensores del dispositivo

#### 3. **Capa de Datos**
- **Room Database**: Persistencia local
- **Repositorios**: Abstracción de acceso a datos
- **DAOs**: Operaciones de base de datos

---

## 📊 Modelo de Datos

### Diagrama de Entidades

```
┌─────────────────────────────────────────────────────────────────┐
│                     MODELO DE DATOS ROOM                        │
├─────────────────────────────────────────────────────────────────┤
│                                                                 │
│  ┌──────────────────────────────────────┐                      │
│  │         RUTA (Tabla Principal)       │                      │
│  ├──────────────────────────────────────┤                      │
│  │  id: Long (PK)                       │                      │
│  │  nombre: String                      │                      │
│  │  distancia: Double (metros)          │                      │
│  │  duracion: Long (milisegundos)       │                      │
│  │  velocidadMedia: Double (km/h)       │                      │
│  └──────────────┬───────────────────────┘                      │
│                 │                                              │
│      ┌──────────┴────────────┐                                │
│      │                       │                                │
│      ▼                       ▼                                │
│  ┌─────────────┐      ┌─────────────────┐                    │
│  │ PUNTO_RUTA  │      │   WAYPOINT      │                    │
│  ├─────────────┤      ├─────────────────┤                    │
│  │ id: Long    │      │ id: Long        │                    │
│  │ rutaId: FK  │      │ rutaId: FK      │                    │
│  │ lat: Double │      │ lat: Double     │                    │
│  │ lng: Double │      │ lng: Double     │                    │
│  │ timestamp   │      │ descripcion     │                    │
│  └─────────────┘      │ fotoPath?       │                    │
│                       └─────────────────┘                    │
│                                                                 │
│  Relaciones:                                                    │
│  • PUNTO_RUTA.rutaId → RUTA.id (CASCADE DELETE)               │
│  • WAYPOINT.rutaId → RUTA.id (CASCADE DELETE)                 │
│                                                                 │
└─────────────────────────────────────────────────────────────────┘
```

### Esquema de Base de Datos

**Versión:** 3  
**Motor:** Room (SQLite)  
**Estrategia de migración:** Destructive Migration

---

## ⚙️ Funcionalidades

### 1. Vista MAPA

```
┌─────────────────────────────────────────────────────────────────┐
│                      PANTALLA: MAPA                             │
├─────────────────────────────────────────────────────────────────┤
│                                                                 │
│  ┌─────────────────────────────────────────────────────────┐   │
│  │  [Rutas guardadas]                    ┌───────────────┐ │   │
│  │                                       │  📊 Métricas  │ │   │
│  │                                       │  ━━━━━━━━━━━  │ │   │
│  │                                       │  Distancia    │ │   │
│  │                                       │  Tiempo       │ │   │
│  │         🗺️ OpenStreetMap             │  Velocidad    │ │   │
│  │                                       │               │ │   │
│  │        (Mapa Interactivo)             │  [Detener]    │ │   │
│  │                                       │  [Descartar]  │ │   │
│  │                                       └───────────────┘ │   │
│  │                                                         │   │
│  │  ┌────┐                              ┌────────────────┐│   │
│  │  │ ➕ │                              │ Ruta Info      ││   │
│  │  └────┘                              │ [Waypoints]    ││   │
│  │  Waypoint                            └────────────────┘│   │
│  │                                                         │   │
│  │                                         ┌─────┐         │   │
│  │                                         │  📍 │         │   │
│  │                                         └─────┘         │   │
│  │                                         Recentrar       │   │
│  │                                                         │   │
│  │                                         ┌─────────┐     │   │
│  │                                         │ Iniciar │     │   │
│  │                                         └─────────┘     │   │
│  └─────────────────────────────────────────────────────────┘   │
│                                                                 │
│  Controles:                                                     │
│  • FAB Principal: Iniciar/Pausar/Reanudar grabación           │
│  • FAB Recentrar: Vuelve a ubicación actual                   │
│  • FAB Waypoint: Añade punto de interés (solo grabando)       │
│  • Panel Métricas: Visible durante grabación                   │
│  • Panel Ruta: Visible al seleccionar ruta guardada           │
│                                                                 │
└─────────────────────────────────────────────────────────────────┘
```

**Características:**
- Mapa de OpenStreetMap (OSMDroid)
- Ubicación actual con marcador
- Polilínea azul para rutas guardadas
- Marcadores rojos para waypoints de rutas
- Actualización automática cada 10s durante grabación

### 2. Vista RUTAS

```
┌─────────────────────────────────────────────────────────────────┐
│                    PANTALLA: RUTAS GUARDADAS                    │
├─────────────────────────────────────────────────────────────────┤
│                                                                 │
│  ┌──────────────────────────────────────────────────────────┐  │
│  │  ┌────────────────────────────────────────────────────┐  │  │
│  │  │  RUTA_19/02/26_14:30:25                            │  │  │
│  │  │  Tiempo: 00:45:32                                  │  │  │
│  │  │  Distancia: 5421.3 m                               │  │  │
│  │  └────────────────────────────────────────────────────┘  │  │
│  │                                                          │  │
│  │  ┌────────────────────────────────────────────────────┐  │  │
│  │  │  Ruta Montaña                                      │  │  │
│  │  │  Tiempo: 01:22:15                                  │  │  │
│  │  │  Distancia: 8932.7 m                               │  │  │
│  │  └────────────────────────────────────────────────────┘  │  │
│  │                                                          │  │
│  │  ┌────────────────────────────────────────────────────┐  │  │
│  │  │  RUTA_18/02/26_09:15:03                            │  │  │
│  │  │  Tiempo: 00:28:41                                  │  │  │
│  │  │  Distancia: 3215.8 m                               │  │  │
│  │  └────────────────────────────────────────────────────┘  │  │
│  │                                                          │  │
│  └──────────────────────────────────────────────────────────┘  │
│                                                                 │
│  Funcionalidades:                                               │
│  • Tap en tarjeta → Visualiza ruta en mapa                    │
│  • Lista ordenada por fecha (más recientes primero)           │
│  • Muestra: nombre, tiempo, distancia                         │
│                                                                 │
└─────────────────────────────────────────────────────────────────┘
```

### 3. Vista AJUSTES

```
┌─────────────────────────────────────────────────────────────────┐
│                      PANTALLA: AJUSTES                          │
├─────────────────────────────────────────────────────────────────┤
│                                                                 │
│  Ajustes                                                        │
│                                                                 │
│  ┌───────────────────────────────────┐                         │
│  │  🗑️ Borrar datos de rutas        │                         │
│  └───────────────────────────────────┘                         │
│                                                                 │
│  Funcionalidades:                                               │
│  • Elimina todas las rutas y waypoints                         │
│  • Confirmación mediante diálogo                               │
│  • Acción irreversible                                         │
│                                                                 │
└─────────────────────────────────────────────────────────────────┘
```

---

## 🔧 Flujo de Grabación de Ruta

```
┌─────────────────────────────────────────────────────────────────┐
│              MÁQUINA DE ESTADOS: GRABACIÓN                      │
├─────────────────────────────────────────────────────────────────┤
│                                                                 │
│                    ┌──────────────┐                            │
│         ┌─────────►│  DETENIDA    │◄──────────┐               │
│         │          └──────┬───────┘           │               │
│         │                 │                   │               │
│         │                 │ Iniciar           │ Detener       │
│         │                 ▼                   │ (Guardar/     │
│         │          ┌──────────────┐           │  Descartar)   │
│         │          │   GRABANDO   │───────────┘               │
│         │          └──────┬───────┘                           │
│         │                 │      ▲                            │
│         │                 │      │                            │
│         │          Pausar │      │ Reanudar                  │
│         │                 ▼      │                            │
│         │          ┌──────────────┐                           │
│         └──────────┤   PAUSADA    │                           │
│                    └──────────────┘                           │
│                                                                 │
│  Durante GRABANDO:                                              │
│  • Timer de métricas cada 1s (tiempo real)                    │
│  • Guardado de puntos GPS cada 10s                            │
│  • Cálculo continuo de distancia/velocidad                    │
│  • Posibilidad de añadir waypoints                            │
│                                                                 │
└─────────────────────────────────────────────────────────────────┘
```

---

## 🗄️ Decisiones Técnicas

### Stack Tecnológico

| Componente | Tecnología | Justificación |
|------------|-----------|---------------|
| **UI Framework** | Jetpack Compose | UI declarativa moderna, mejor rendimiento |
| **Arquitectura** | MVVM | Separación de responsabilidades, testabilidad |
| **Base de Datos** | Room (SQLite) | Abstracción type-safe sobre SQLite, reactividad con Flow |
| **Mapas** | OSMDroid | Código abierto, sin límites de API, offline-capable |
| **GPS** | FusedLocationProviderClient | Precisión óptima, batería eficiente |
| **Inyección de Dependencias** | Manual (lazy) | Simplicidad para proyecto académico |
| **Concurrencia** | Kotlin Coroutines + Flow | Asincronía estructurada, reactividad |
| **Imágenes** | FileProvider + Camera API | Seguridad en Android 7+, acceso a cámara |

### Diseño de Datos

#### Decisión 1: Separación de PuntoRuta y Waypoint
**Razón:** Los puntos de ruta se generan automáticamente cada 10s (pueden ser cientos), mientras que los waypoints son eventos manuales destacados. Separarlos permite:
- Optimización de consultas
- Renderizado diferenciado en el mapa
- Gestión independiente de fotos

#### Decisión 2: Foreign Keys con CASCADE DELETE
**Razón:** Al eliminar una ruta, sus puntos y waypoints asociados se eliminan automáticamente, manteniendo la integridad referencial.

#### Decisión 3: Timestamp como ID
**Razón:** Genera IDs únicos sin necesidad de secuencias. El timestamp de creación es útil para ordenar y nombrar rutas.

### Gestión de Estado

#### StateFlow vs LiveData
**Elección:** StateFlow
- Compatible con Compose
- Mejor integración con coroutines
- Mayor flexibilidad de operadores

#### Timer en Tiempo Real
**Implementación:** Dos coroutines paralelas
1. **timerJob**: Guarda puntos GPS cada 10s
2. **tickerJob**: Actualiza métricas cada 1s (tiempo real)

**Razón:** Permite mostrar el cronómetro en tiempo real sin impactar en la frecuencia de guardado GPS.

### Permisos

```
┌─────────────────────────────────────────────────────────────────┐
│                    GESTIÓN DE PERMISOS                          │
├─────────────────────────────────────────────────────────────────┤
│                                                                 │
│  1. ACCESS_FINE_LOCATION (Runtime)                             │
│     └─ Solicitado al iniciar la app                           │
│     └─ Si negado, no se puede usar el mapa                    │
│                                                                 │
│  2. CAMERA (Runtime)                                            │
│     └─ Solicitado al añadir waypoint con foto                 │
│     └─ Opcional, waypoints sin foto permitidos                │
│                                                                 │
│  3. INTERNET (Manifest)                                         │
│     └─ Para descargar tiles del mapa                          │
│                                                                 │
└─────────────────────────────────────────────────────────────────┘
```

---

## 🚧 Dificultades Encontradas

### 1. Iconos de Material No Disponibles
**Problema:** `Icons.Filled.Map`, `Icons.Filled.Route`, `Icons.Filled.MyLocation` no existían en la versión de Material Icons.

**Solución:** Sustituir por iconos disponibles:
- `Map` → `LocationOn`
- `Route` → `AutoMirrored.Filled.List`
- `MyLocation` → `LocationOn`
- `AddLocation` → `Add`

### 2. Tiempo Real del Cronómetro
**Problema:** El temporizador saltaba de 0 a 10 segundos sin mostrar valores intermedios.

**Solución:** Implementar un ticker independiente (`tickerJob`) que actualiza las métricas cada 1 segundo, mientras el `timerJob` sigue guardando puntos GPS cada 10 segundos.

### 3. Persistencia del MapView en Compose
**Problema:** El mapa se recreaba en cada recomposición, perdiendo el estado.

**Solución:** Usar `remember { MapView(context) }` para mantener la instancia y actualizarlo con `LaunchedEffect` reactivo.

### 4. FileProvider para Fotos
**Problema:** `FileUriExposedException` en Android 7+ al compartir URIs de archivos.

**Solución:** Configurar `FileProvider` en el manifest con rutas en `res/xml/file_provider_paths.xml` y usar `FileProvider.getUriForFile()`.

### 5. Acumulación de Puntos en el Mapa
**Problema:** Mostrar cientos de marcadores de puntos de ruta generaba un mapa ilegible y lento.

**Solución:** Renderizar puntos de ruta como polilínea continua en lugar de marcadores individuales. Solo los waypoints se muestran como marcadores.

### 6. Logs Infinitos de Sistema (Resuelto Parcialmente)
**Problema:** Logs de `MiSensorServiceImpl` y `AudioALSA` del sistema saturando Logcat.

**Nota:** Son logs del sistema operativo (MIUI/MediaTek), no de la aplicación. Se pueden filtrar en Logcat con el tag de la app.

---

## 🚀 Mejoras Futuras

### Prioridad Alta
1. **Servicio en Segundo Plano**
   - Continuar grabación si la app se minimiza
   - Notificación persistente con métricas
   - Foreground Service para evitar terminación

2. **Exportación de Rutas**
   - Formato GPX estándar
   - Compartir por email/apps
   - Importar rutas externas

3. **Configuración de Intervalo**
   - Permitir cambiar el intervalo de guardado (5s, 10s, 30s)
   - Preferencias en DataStore o SharedPreferences

### Prioridad Media
4. **Visualización Mejorada**
   - Gráfico de elevación (requiere API externa)
   - Mapa de calor de velocidad
   - Zoom automático a la ruta completa

5. **Gestión de Waypoints**
   - Editar/Eliminar waypoints individuales
   - Galería de fotos de la ruta
   - Ordenar por distancia o timestamp

6. **Sincronización en Nube**
   - Firebase Firestore para backup
   - Compartir rutas entre dispositivos
   - Rutas comunitarias

### Prioridad Baja
7. **Análisis Avanzado**
   - Detección automática de paradas
   - Comparación entre rutas
   - Estadísticas acumuladas (totales, récords)

8. **Gamificación**
   - Logros por distancia/tiempo
   - Niveles de usuario
   - Desafíos semanales

9. **Modo Offline Completo**
   - Descargar tiles de mapa por región
   - Caché de mapas offline
   - Sincronización diferida

---

## 🔬 Tecnologías y Librerías

### Dependencias Principales

```kotlin
// Jetpack Compose
implementation("androidx.compose.ui")
implementation("androidx.compose.material3")
implementation("androidx.activity:activity-compose")
implementation("androidx.lifecycle:lifecycle-viewmodel-compose")

// Room Database
implementation("androidx.room:room-runtime")
implementation("androidx.room:room-ktx")
ksp("androidx.room:room-compiler")

// Mapas
implementation("org.osmdroid:osmdroid-android:6.1.18")

// GPS
implementation("com.google.android.gms:play-services-location")

// Imágenes
implementation("io.coil-kt:coil-compose")

// Material Icons Extended
implementation("androidx.compose.material:material-icons-extended")
```

### Requisitos del Sistema

- **minSdk:** 24 (Android 7.0 Nougat)
- **targetSdk:** 36 (Android 14+)
- **Kotlin:** 1.9+
- **Java:** 11
- **Gradle:** 8.0+

---

## 📦 Instrucciones de Ejecución

### Prerrequisitos

```bash
✓ Android Studio Hedgehog (2023.1.1) o superior
✓ JDK 11 o superior
✓ Android SDK con API 36
✓ Dispositivo Android o emulador con GPS
✓ Conexión a Internet (para tiles del mapa)
```

### Paso 1: Clonar/Abrir el Proyecto

```bash
# Si es un repositorio Git
git clone <url-repositorio>
cd MiRutaPersonal2

# O abrir la carpeta directamente en Android Studio
```

### Paso 2: Sincronizar Dependencias

1. Abrir el proyecto en Android Studio
2. Esperar a que Gradle sincronice automáticamente
3. Si no sincroniza: **File → Sync Project with Gradle Files**

### Paso 3: Configurar Dispositivo

#### Opción A: Dispositivo Físico
1. Habilitar **Opciones de Desarrollador**:
   - Ir a Configuración → Acerca del teléfono
   - Tocar 7 veces en "Número de compilación"
2. Activar **Depuración USB**
3. Conectar el dispositivo por USB
4. Aceptar la autorización en el dispositivo

#### Opción B: Emulador
1. **Tools → Device Manager**
2. Crear AVD con:
   - API Level: 34 o superior
   - ✓ Google APIs (incluye Play Services)
   - ✓ Hardware: GPS habilitado
3. Iniciar el emulador

### Paso 4: Compilar y Ejecutar

#### Desde Android Studio
1. Seleccionar el dispositivo/emulador en el desplegable
2. Click en el botón **Run** (▶️) o `Shift + F10`

#### Desde Terminal/PowerShell

```powershell
# Windows PowerShell
.\gradlew.bat assembleDebug
.\gradlew.bat installDebug

# O directamente
.\gradlew.bat :app:installDebug
```

#### Ejecutar con ADB

```powershell
# Instalar APK generado
adb install app\build\outputs\apk\debug\app-debug.apk

# Iniciar la aplicación
adb shell am start -n com.example.mirutapersonal2/.MainActivity
```

### Paso 5: Conceder Permisos

1. Al abrir la app por primera vez, conceder:
   - ✓ **Ubicación** (obligatorio)
2. Al añadir primer waypoint con foto:
   - ✓ **Cámara** (opcional)

### Paso 6: Uso Básico

```
1. INICIAR RUTA
   └─ Tap en FAB "Iniciar" (esquina inferior derecha)
   └─ El mapa comienza a grabar puntos cada 10s

2. AÑADIR WAYPOINT
   └─ Tap en FAB "➕" (esquina inferior izquierda)
   └─ Escribir descripción
   └─ Opcionalmente, capturar foto
   └─ Guardar

3. DETENER RUTA
   └─ Tap en "Detener" en el panel de métricas
   └─ Escribir nombre (o dejar por defecto)
   └─ Confirmar guardado

4. VER RUTAS GUARDADAS
   └─ Tap en pestaña "RUTAS"
   └─ Seleccionar una ruta
   └─ Volver a "MAPA" para visualizar
```

---

## 📂 Estructura del Proyecto

```
MiRutaPersonal2/
│
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/mirutapersonal2/
│   │   │   │   ├── MainActivity.kt                    # Activity principal
│   │   │   │   │
│   │   │   │   ├── data/
│   │   │   │   │   └── AppDatabase.kt                 # Configuración Room
│   │   │   │   │
│   │   │   │   ├── dao/
│   │   │   │   │   ├── RutaDao.kt                     # CRUD Rutas
│   │   │   │   │   ├── PuntoRutaDao.kt                # CRUD Puntos
│   │   │   │   │   ├── WaypointDao.kt                 # CRUD Waypoints
│   │   │   │   │   └── PuntoInteresDao.kt             # Legacy
│   │   │   │   │
│   │   │   │   ├── model/
│   │   │   │   │   ├── Ruta.kt                        # Entidad Ruta
│   │   │   │   │   ├── PuntoRuta.kt                   # Entidad Punto GPS
│   │   │   │   │   ├── Waypoint.kt                    # Entidad Waypoint
│   │   │   │   │   ├── Ubicacion.kt                   # Data class
│   │   │   │   │   └── PuntoInteres.kt                # Legacy
│   │   │   │   │
│   │   │   │   ├── repository/
│   │   │   │   │   ├── RutaRepository.kt              # Repo Rutas
│   │   │   │   │   ├── PuntoRutaRepository.kt         # Repo Puntos
│   │   │   │   │   ├── WaypointRepository.kt          # Repo Waypoints
│   │   │   │   │   └── PuntoInteresRepository.kt      # Legacy
│   │   │   │   │
│   │   │   │   └── ui/
│   │   │   │       ├── theme/                         # Material Theme
│   │   │   │       └── viewmodel/
│   │   │   │           ├── RutaGrabacionViewModel.kt  # Lógica rutas
│   │   │   │           ├── UbicacionViewModel.kt      # Lógica GPS
│   │   │   │           ├── SensorViewModel.kt         # Sensores
│   │   │   │           └── MapaComposable.kt          # Composable mapa
│   │   │   │
│   │   │   ├── res/
│   │   │   │   └── xml/
│   │   │   │       └── file_provider_paths.xml        # Rutas FileProvider
│   │   │   │
│   │   │   └── AndroidManifest.xml                    # Permisos + Provider
│   │   │
│   │   └── test/                                       # Tests unitarios
│   │
│   └── build.gradle.kts                                # Dependencias
│
├── gradle/
│   └── libs.versions.toml                              # Catálogo versiones
│
└── build.gradle.kts                                    # Config global
```

---

## 🎨 Sistema de Diseño

### Paleta de Colores

```
Modo Claro:
  Primary:   #6200EE (Morado Material)
  Secondary: #03DAC6 (Turquesa)
  Error:     #B00020 (Rojo)
  
Modo Oscuro:
  Primary:   #BB86FC
  Secondary: #03DAC6
  Error:     #CF6679
```

### Tipografía

**Familia:** Inter (System Default con Material 3)

```
Display:  24sp / Regular
Headline: 22sp / Medium
Title:    16sp / Medium
Body:     14sp / Regular
Label:    12sp / Medium
```

### Espaciado

```
Pequeño:  8dp
Estándar: 12dp
Grande:   16dp
XL:       24dp
```

---

## 🧪 Testing

### Ejecutar Tests Unitarios

```powershell
# PowerShell
.\gradlew.bat :app:testDebugUnitTest

# Ver reporte
.\gradlew.bat :app:testDebugUnitTest --console=plain
```

### Ejecutar Tests de Instrumentación

```powershell
.\gradlew.bat :app:connectedAndroidTest
```

---

## 🐛 Debugging

### Filtrar Logs de la App

```bash
# Filtrar solo logs de MiRutaPersonal2
adb logcat -s MiRutaPersonal2

# Filtrar por paquete
adb logcat | findstr "com.example.mirutapersonal2"

# Limpiar logcat
adb logcat -c
```

### Inspeccionar Base de Datos

1. **Device File Explorer** en Android Studio
2. Navegar a: `/data/data/com.example.mirutapersonal2/databases/`
3. Descargar `ruta_personal_db`
4. Abrir con DB Browser for SQLite

---

## 📐 Métricas del Proyecto

```
┌─────────────────────────────────────────────────────────────────┐
│                    ESTADÍSTICAS DEL CÓDIGO                      │
├─────────────────────────────────────────────────────────────────┤
│                                                                 │
│  Archivos Kotlin:          24 archivos                         │
│  Líneas de Código:         ~2,500 líneas                       │
│                                                                 │
│  Modelos de Datos:         5 entidades                         │
│  DAOs:                     4 interfaces                        │
│  Repositorios:             4 clases                            │
│  ViewModels:               3 clases                            │
│                                                                 │
│  Dependencias Externas:    12 librerías                        │
│  Nivel API Mínimo:         24 (Android 7.0)                    │
│  Versión Room:             3                                   │
│                                                                 │
└─────────────────────────────────────────────────────────────────┘
```

---

## 🔐 Seguridad y Privacidad

### Datos Almacenados Localmente
- ✓ Coordenadas GPS de rutas
- ✓ Fotografías de waypoints
- ✓ Métricas calculadas

### Sin Conexión Externa
- ✗ No se envían datos a servidores externos
- ✗ No hay seguimiento de usuarios
- ✗ No se requiere registro/login

### Permisos Justificados
- **LOCATION:** Esencial para grabar rutas GPS
- **CAMERA:** Opcional para waypoints con foto
- **INTERNET:** Solo para descargar tiles del mapa

---

## 📞 Soporte y Contacto

Para reportar bugs o sugerir mejoras:
- Proyecto académico: 2DAM - PMDM
- Fecha: Febrero 2026

---

## 📄 Licencia

Proyecto educativo - Uso académico

---

**Documentación generada:** 19/02/2026  
**Versión de la app:** 1.0  
**Build:** Debug

---

*Esta documentación sigue las guías del sistema de diseño Geist con tipografía Inter.*

