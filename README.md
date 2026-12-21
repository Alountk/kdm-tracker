# kdm-tracker

**Gestor de campaña y asentamiento para Kingdom Death: Monster. App Android que funciona sin conexión.**

[Español](README.md) · [English](README.en.md)

[![CI](https://github.com/Alountk/kdm-tracker/actions/workflows/ci.yml/badge.svg)](https://github.com/Alountk/kdm-tracker/actions/workflows/ci.yml)
[![Release](https://img.shields.io/github/v/release/Alountk/kdm-tracker)](https://github.com/Alountk/kdm-tracker/releases/latest)
[![Licencia: MIT](https://img.shields.io/badge/licencia-MIT-blue.svg)](LICENSE)

<table>
  <tr>
    <td><img src="docs/img/app-settlement.png" width="220" alt="Fase de asentamiento"></td>
    <td><img src="docs/img/app-survivors.png" width="220" alt="Ficha de superviviente"></td>
    <td><img src="docs/img/app-hunt.png" width="220" alt="Tablero de caza"></td>
    <td><img src="docs/img/app-showdown.png" width="220" alt="Preparación del enfrentamiento"></td>
  </tr>
  <tr align="center">
    <td>Asentamiento</td>
    <td>Supervivientes</td>
    <td>Caza</td>
    <td>Enfrentamiento</td>
  </tr>
</table>

## Qué es

Una app para llevar una campaña de Kingdom Death: Monster en el móvil y seguir el **año linterna**
completo: la fase de asentamiento (sus 11 pasos), la ficha de cada superviviente, la caza sobre su
tablero y el enfrentamiento con el monstruo.

- **Sin conexión primero.** Todo se guarda en el dispositivo; no necesitas servidor para jugar.
- **Sincronización opcional.** Con un servidor propio puedes compartir una campaña con otros
  jugadores mediante un código de invitación.
- **Las reglas son datos.** El contenido del juego vive en paquetes de contenido, no en el código,
  de modo que se pueden añadir ediciones y expansiones sin tocar el motor de reglas.

## Estado

**v0.4.0** publicada (con mejoras continuas en `main`). Incluye la edición 1.5/1.6 base, los 100
eventos d100 de la tabla de caza, el piloto completo de la expansión **Gorm** (`NQ1`), banners
ilustrados por sección y animaciones con soporte de accesibilidad (`LocalReducedMotion`). Lo que
falta y el orden previsto están en el [roadmap](docs/roadmap.md) y en el
[changelog](CHANGELOG.md).

## Instalar

Descarga el APK de la [última release](https://github.com/Alountk/kdm-tracker/releases/latest) e
instálalo en un Android 7.0 o superior (hay que permitir la instalación desde orígenes
desconocidos). No hace falta cuenta ni servidor.

## Desarrollar

```bash
git clone https://github.com/Alountk/kdm-tracker.git && cd kdm-tracker
./gradlew :app-android:assembleDebug     # APK en app-android/build/outputs/apk/debug/
./gradlew spotlessCheck :core:jvmTest :data:jvmTest :server:test :app-android:testDebugUnitTest
```

Necesitas JDK 21 y el **Android SDK, incluso para las tareas que no son de Android**. Cómo
instalarlo, arrancar el servidor, Docker y publicar una release: [guía de desarrollo](docs/development.md).

## Cómo está hecho

| Módulo | Qué contiene |
| --- | --- |
| `core` | Dominio y reglas en Kotlin puro (multiplataforma): año linterna, contenido, motor de sincronización |
| `data` | Persistencia local con SQLDelight (SQLite) |
| `app-android` | App Compose Multiplatform + Material 3 |
| `server` | Servidor Spring Boot: hub de sincronización y panel web |

Las reglas de capas y la convención de comentarios están en [ARCHITECTURE.md](docs/ARCHITECTURE.md).

## Evolución

<table>
  <tr align="center">
    <td colspan="4"><img src="docs/img/evolution-1-web.png" width="420" alt="Primer panel web"><br>3 oct · panel web</td>
  </tr>
  <tr align="center" valign="top">
    <td><img src="docs/img/evolution-2-skeleton.png" width="170" alt="Primera app Android con Material por defecto"><br>5 oct · primera app</td>
    <td><img src="docs/img/evolution-3-material.png" width="170" alt="Paso 1 del asentamiento con datos reales"><br>9 oct · paso 1 funcional</td>
    <td><img src="docs/img/evolution-4-shell.png" width="170" alt="Mismo paso con el tema Atramentum y las pestañas"><br>10 oct · tema Atramentum</td>
    <td><img src="docs/img/evolution-5-now.png" width="170" alt="El mismo paso en la versión actual"><br>hoy</td>
  </tr>
</table>

| Fecha | Hito |
| --- | --- |
| 3 oct 2026 | Primer gestor de asentamientos: panel web con supervivientes, recursos, innovaciones y registro |
| 5 oct 2026 | Esqueleto de la app Android sobre el motor de reglas de `core` |
| 6 oct 2026 | Hub de sincronización: autenticación, cambios incrementales y migración de datos |
| 7 oct 2026 | Cartas de la edición 1.5 convertidas en paquetes de contenido |
| 9 oct 2026 | Fase de enfrentamiento: preparación, mazo de IA y desenlace |
| 10 oct 2026 | Tema visual «Atramentum» y estructura de la app con cuatro pestañas |
| 18 oct 2026 | Ficha de superviviente paginada y pantalla de caza |
| 23 oct 2026 | Pasos del tablero de caza y tirada por casilla |
| 27 oct 2026 | Integración continua y primera release firmada (`v0.3.0`) |
| 17 dic 2026 | Tests completos de flujo de juego, expansión piloto **Gorm** y checksums en release (`v0.4.0`) |
| 21 dic 2026 | Tabla de Caza d100 (100 eventos), bajas nominales, banners Stitch por sección y microinteracciones |

## Flujos de la app e interacción con expansiones

El motor de reglas en `core` orquesta el bucle completo del **Año Linterna** con cambio automático
de pestaña al cambiar de fase, mientras que los `ContentPack` inyectan datos y reglas de
expansiones por **nodo de monstruo** (`NQ1`–`NQ4`, `NN1`–`NN3`, `Co`, `Fi`). Más detalle en
[expansions-study.md](docs/expansions-study.md).

```mermaid
flowchart LR
    Home["Inicio / Crear campaña"] -->|"Prólogo (Año 0)"| Showdown0["Enfrentamiento: León Blanco"]
    Showdown0 -->|"Victoria / Derrota + bajas"| Settlement["Asentamiento (Pasos 1–11)"]
    Settlement -->|"Paso 8: Partir"| Hunt["Tablero de Caza (0–12 + d100)"]
    Hunt -->|"Presa alcanzada"| Showdown["Enfrentamiento"]
    Showdown -->|"Victoria / Derrota"| Settlement
    Settlement -.->|"Paso 4–6 / Hitos"| Survivors["Supervivientes (Ficha + Equipo 3x3)"]
```

```mermaid
flowchart TD
    Pack["ContentPack (Core + Expansiones)"] --> Composer["ContentCatalogComposer"]
    Composer -->|"Reemplazo por nodo (NQ1..4, NN1..3)"| Timeline["Línea temporal y Canteras/Némesis"]
    Composer -->|"Localizaciones, recetas e innovaciones"| Dev["Asentamiento: Paso 7 Desarrollo"]
    Composer -->|"Tablero propio (MONSTER_E)"| Board["Caza: Tablero de 13 casillas"]
    Composer -->|"Mazos IA / HL + recompensas"| Fight["Enfrentamiento: Victoria y clima/eventos"]
```

## Documentación

Los documentos técnicos están en inglés salvo los indicados.

| Documento | Contenido |
| --- | --- |
| [Changelog](CHANGELOG.md) | Historial de versiones y cambios recientes |
| [Handoff](docs/handoff.md) | Guía rápida de estado actual, comandos y siguientes pasos |
| [Estudio de expansiones](docs/expansions-study.md) | Nodos oficiales e interacción de expansiones con los flujos de la app |
| [Guía de desarrollo](docs/development.md) | Requisitos, arranque, tests, variables de entorno y releases |
| [Estructura del proyecto](docs/project-structure.md) | Árbol del repositorio |
| [Arquitectura](docs/ARCHITECTURE.md) | Capas y convención de comentarios |
| [Persistencia y sincronización](docs/sync.md) | Base local, motor de sincronización y campañas compartidas |
| [Servidor](docs/server.md) | API del hub, modelo de conflictos y migración |
| [Paquetes de contenido](docs/content-packs.md) | Contenido como datos y cómo se importa de las cartas |
| [Pasos del asentamiento](docs/settlement-steps.md) | Cómo se implementan los pasos de la fase de asentamiento |
| [Roadmap](docs/roadmap.md) · [Backlog](docs/backlog.md) | Lo que falta |

## Aviso y licencia

Proyecto personal de aficionado, sin relación con Kingdom Death ni con Poots Games. Kingdom Death:
Monster y su contenido pertenecen a sus propietarios.

Código bajo licencia MIT: consulta [LICENSE](LICENSE).
