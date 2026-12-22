# MSI GAMING ANDROID PRO EXTREME

Base de proyecto Android nativo Kotlin + Jetpack Compose, orientado horizontalmente y preparado para integrar Shizuku sin root. Incluye panel inicial, lectura básica de RAM/almacenamiento/batería y estado de conexión Shizuku; los demás módulos son una estructura inicial y no deben considerarse implementaciones completas.

## Identidad visual
- Portada e icono incluidos en el paquete ZIP distribuido junto con este repositorio.
- La aplicación utiliza una interfaz oscura con acentos rojos inspirada en equipos gaming.

## Compilar
El workflow de GitHub Actions compila el APK Debug y lo publica como artefacto descargable. También se puede abrir en Android Studio con AGP 8.7.3 y compilar con Gradle 8.9.

## Módulos inspirados en MSI Center
Gaming Mode, User Scenario, AI Engine (automatización local por reglas), Hardware Monitoring, MSI Companion, True Color, Mystic Light (solo tema/efectos de interfaz), Game Highlights (integración con captura Android), System Diagnosis, Hardware Diagnosis, Performance Analysis, WiFi Analysis, Smart Priority, Smart Image Finder, Noise Cancellation, Live Update, System Information y General Settings.

## Límites reales de Android
Esto no es MSI Center para Windows. Control de ventiladores, overclock de CPU/GPU, voltajes, BIOS, RGB de placa MSI, GPU switching y actualización de drivers/BIOS Windows requieren hardware y servicios específicos de PC. Shizuku no elimina estas restricciones. Las funciones avanzadas deben implementarse con APIs Android, permisos del usuario y comandos ADB compatibles. La lectura de FPS de cualquier juego y las superposiciones requieren permisos e implementación específica; no se muestran valores inventados.
