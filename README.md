#  RecuerdaMed - Guía de Inicio y Desarrollo

¡**RecuerdaMed**! Este documento proporciona la guía técnica básica para clonar, configurar, compilar y continuar el desarrollo de la aplicación móvil Android.

---

## 1. Descripción del Proyecto

**RecuerdaMed** es una aplicación móvil nativa para Android diseñada para ayudar a los usuarios a gestionar el control y recordatorio de sus medicamentos diarios, registros fotográficos de recetas y seguimiento de adherencia al tratamiento.

---

## 2. Requisitos Previos

Para ejecutar y trabajar en este proyecto se requiere:

* **Android Studio:** Ladybug (2024.2.1) o superior.
* **JDK:** Java Development Kit 17 (configurado en la compilación de Gradle).
* **SDK de Android:** 
  * `compileSdk`: 36 (o compatible)
  * `minSdk`: 26 (Android 8.0 Oreo)
* **Git:** Para el control de versiones.

---

## 3. Clonar y Configurar el Repositorio

### Paso 1: Clonar el proyecto
Abre tu terminal e ingresa el siguiente comando:

```bash
git clone https://github.com/hbuitgu/recuerdamed.git
cd recuerdamed
```

### Paso 2: Abrir en Android Studio
1. Abre **Android Studio**.
2. Selecciona **File > Open...** (o *Open an existing project*).
3. Navega hasta la carpeta del proyecto clonado y haz clic en **OK**.

### Paso 3: Sincronización de Gradle
Android Studio descargará automáticamente las dependencias definidas en `build.gradle` y `settings.gradle`. Si no se inicia automáticamente:
* Haz clic en el botón **Sync Project with Gradle Files** 

---

## 4. Estructura del Código Fuente

El código fuente está organizado en los siguientes paquetes principales dentro de `app/src/main/java/com/example/recuerdamed/`:

```text
com.example.recuerdamed/
├── data/
│   ├── AppDatabase.java       # Base de datos local persistente con Room
│   ├── Medication.java         # Entidad de datos para Medicamentos
│   └── User.java               # Entidad de datos para Usuarios
├── receiver/
│   └── AlarmReceiver.java      # Receptor de alarmas para notificaciones de recordatorio
├── WelcomeActivity.java        # Pantalla inicial de bienvenida
├── LoginActivity.java          # Pantalla de inicio de sesión
├── RegisterActivity.java       # Pantalla de registro de usuario/cuidadores
├── MainActivity.java           # Pantalla principal (listado de dosis del día)
├── AddMedSelectorActivity.java # Selección de método para agregar medicamento
├── AddMedicationActivity.java  # Formulario de registro y captura fotográfica
├── HistoryActivity.java        # Historial de tomas y adherencia
├── ProfileActivity.java        # Perfil del usuario
├── ReminderAlertActivity.java # Pantalla de alerta al sonar la alarma
└── MedicationAdapter.java      # Adaptador RecyclerView para renderizar medicamentos
```

### Recurso de Interfaz (`app/src/main/res/`):
* `layout/`: Archivos XML de diseño de pantallas (`activity_main.xml`, `activity_add_medication.xml`, etc.).
* `drawable/`: Estilos vectoriales, formas (`bg_header_gradient.xml`), bordes e iconos.
* `values/`: Colores del tema (`colors.xml`), cadenas de texto (`strings.xml`) y temas (`themes.xml`).

---

## 5. Dependencias Principales

La aplicación utiliza las siguientes bibliotecas del ecosistema Android:

* **AndroidX Appcompat & Material Components:** Interfaz visual basada en *Material Design*.
* **Room Database (`androidx.room:room-runtime`):** Almacenamiento y consulta en base de datos local SQLite.
* **CameraX (`androidx.camera`):** Integración y captura directa de fotos desde la cámara.
* **Glide (`com.github.bumptech.glide`):** Carga y procesamiento eficiente de imágenes.

---

## 6. Compilación y Ejecución

### Desde Android Studio:
1. Conecta un dispositivo físico mediante Depuración USB o crea un **Android Virtual Device (AVD)** con API 26 o superior.
2. Presiona el botón verde **Run 'app'** 

### Desde la Consola (Gradle Wrapper):
```bash
# En Windows:
gradlew assembleDebug

# En macOS/Linux:
./gradlew assembleDebug
```
El archivo APK generado se ubicará en: `app/build/outputs/apk/debug/app-debug.apk`.
