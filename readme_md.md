# AuraStore · E-Commerce Móvil Nativo (Android)

Aplicación móvil nativa desarrollada en **Android Studio (Kotlin)** con persistencia local en **SQLite**, orientada a la comercialización especializada de productos para adultos y aromas esenciales (Ingeniería de Software II, 2026-2).

Este repositorio consolida el desarrollo acumulado de los **Sprints 1 al 4** (16 de 20 Historias de Usuario finalizadas — **80.3% de los Story Points**), incluyendo sus suites de pruebas estructurales (JUnit 4), pruebas instrumentadas/funcionales (AndroidX Test) y análisis estático continuo mediante **SonarCloud**.

**Autor:** Juan [Tu Apellido] (`juanch625`)

---

##  Trazabilidad de Historias de Usuario (Jira vs. Código)

### Sprints 1 a 4 — Funcionalidades Entregadas y Verificadas (16 HUs · 53 SP)

| Historia | Jira | Épica | Componente / Clase Kotlin | Pantalla (`Activity`) | Estado |
| :--- | :---: | :---: | :--- | :--- | :---: |
| **HU-01** Autenticación Segura y Acceso por PIN Admin | `AURA-1` | EP-01 | `ConfiguracionBD.kt` | `InicioMenuActivity` / `InventarioActivity` | ✅ Done (3 SP) |
| **HU-12** Perfil de Usuario y Verificación de Edad (+18) | `AURA-12` | EP-01 | `SharedPreferences` / Validación edad | `VerificacionEdadActivity` | ✅ Done (3 SP) |
| **HU-05** Búsqueda y Filtrado Avanzado en Tiempo Real | `AURA-5` | EP-02 | `AromaAdapter.kt` | `MainActivity` | ✅ Done (3 SP) |
| **HU-07** Detalle Visual de Producto y Vista Ampliada | `AURA-7` | EP-02 | `Aroma.kt` | `DetalleProductoActivity` | ✅ Done (2 SP) |
| **HU-08** Gestión y Carga de Imágenes desde Galería | `AURA-8` | EP-02 | `AromaDAO.kt` (URI / Recursos) | `InventarioActivity` | ✅ Done (3 SP) |
| **HU-11** Clasificación Dinámica por Categorías y Marcas | `AURA-11` | EP-02 | `AromaDAO.kt` / `AromaAdapter.kt` | `MainActivity` | ✅ Done (3 SP) |
| **HU-15** Gestor de Favoritos y Lista de Deseos | `AURA-15` | EP-02 | `Aroma.kt` / Estado local | `MainActivity` / `DetalleProductoActivity` | ✅ Done (3 SP) |
| **HU-19** Filtro por Rango de Precios y Ordenamiento | `AURA-19` | EP-02 | `AromaAdapter.kt` | `MainActivity` | ✅ Done (3 SP) |
| **HU-04** Gestión Dinámica del Carrito de Compras | `AURA-4` | EP-03 | `CarritoManager.kt` / `CarritoAdapter.kt` | `FinalizarVentaActivity` | ✅ Done (3 SP) |
| **HU-03** Aplicación de Cupones de Descuento Promocionales | `AURA-3` | EP-03 | `CarritoManager.kt` | `FinalizarVentaActivity` | ✅ Done (3 SP) |
| **HU-13** Cálculo Automático de Costos de Envío por Zona | `AURA-13` | EP-03 | `CarritoManager.kt` | `FinalizarVentaActivity` | ✅ Done (3 SP) |
| **HU-02** Procesamiento de Venta, Descuento Stock y WhatsApp | `AURA-2` | EP-03 | `AromaDAO.venderAroma()` / `Intent` | `FinalizarVentaActivity` | ✅ Done (5 SP) |
| **HU-06** Control de Inventario y Permisos CRUD en SQLite | `AURA-6` | EP-04 | `AromaDAO.kt` / `DatabaseHelper.kt` | `InventarioActivity` | ✅ Done (5 SP) |
| **HU-10** Control de Stock Bajo y Alertas de Inventario Crítico | `AURA-10` | EP-04 | `AromaDAO.kt` | `InventarioActivity` | ✅ Done (3 SP) |
| **HU-14** Sistema de Calificación y Valoración de Productos | `AURA-14` | EP-04 | `Aroma.kt` | `DetalleProductoActivity` | ✅ Done (3 SP) |
| **HU-09** Historial de Compras y Comprobante Digital | `AURA-9` | EP-04 | `CarritoManager.kt` / Resumen pedido | `FinalizarVentaActivity` | ✅ Done (5 SP) |

### Sprint 5 — Backlog Planificado (30 Nov – 11 Dic 2026 · 4 HUs · 13 SP)

| Historia | Jira | Épica | Alcance Técnico Proyectado | Esfuerzo |
| :--- | :---: | :---: | :--- | :---: |
| **HU-16** Notificaciones Locales y Carrito Abandonado | `AURA-16` | EP-04 | `WorkManager` / `NotificationCompat` para recordatorios | 3 SP |
| **HU-17** Exportación y Copia de Seguridad de Inventario | `AURA-17` | EP-04 | Serialización JSON/CSV de tablas SQLite en almacenamiento local | 3 SP |
| **HU-18** Personalización de Interfaz y Modo Oscuro | `AURA-18` | EP-01 | Soporte dinámico `values-night` y `AppCompatDelegate` | 2 SP |
| **HU-20** Panel de Métricas y Estadísticas de Ventas | `AURA-20` | EP-04 | Dashboard administrativo con KPIs de rotación y ventas totales | 5 SP |

---

##  Arquitectura del Sistema

La aplicación sigue una arquitectura modular en capas sobre Android SDK, separando la lógica de acceso a datos de las pantallas (`Activities`) y adaptadores:

```text
app/src/main/java/com/example/aurastore/
├── modelo/        Aroma.kt                    # Entidad de dominio (id, nombre, precio, stock, categoría, calificación)
├── datos/         DatabaseHelper.kt           # Esquema SQLite (DDL tabla 'aromas', versiones y migraciones)
│                  AromaDAO.kt                 # Operaciones CRUD y transacciones atómicas (venderAroma, eliminar, actualizar)
│                  ConfiguracionBD.kt          # Parámetros de configuración y credenciales administrativas
├── negocio/       CarritoManager.kt           # Gestión en memoria del carrito, cupones, envío por zona y totales
├── presentacion/  VerificacionEdadActivity.kt # Filtro obligatorio de acceso (+18)
│                  InicioMenuActivity.kt       # Navegación principal (Catálogo vs. Acceso Admin)
│                  MainActivity.kt             # Catálogo interactivo, búsqueda en tiempo real y filtros
│                  DetalleProductoActivity.kt  # Vista ampliada, valoración por estrellas y favoritos
│                  FinalizarVentaActivity.kt   # Resumen de compra, cupones, envío y redirección a WhatsApp
│                  InventarioActivity.kt       # Gestión CRUD administrativa protegida por PIN
└── adaptadores/   AromaAdapter.kt             # Renderizado y filtrado dinámico de tarjetas en RecyclerView
                   CarritoAdapter.kt           # Control de cantidades y subtotales por ítem en el carrito
```

---

##  Cómo Ejecutarlo

1. **Requisitos:** Android Studio (Ladybug o superior), JDK 17+, Android SDK (API 26 mínimo / API 35 objetivo).
2. **Clonar el repositorio:**
   ```bash
   git clone https://github.com/juanch625/AuraStore1.git
   ```
3. **Abrir y sincronizar:** Abrir la carpeta raíz en Android Studio y esperar a que Gradle sincronice dependencias.
4. **Ejecutar:** Seleccionar un emulador (ej. *Pixel 9 API 35*) o dispositivo físico con depuración USB y presionar **Run (`Shift + F10`)**.
   * La base de datos SQLite se inicializa automáticamente al primer arranque mediante `DatabaseHelper.onCreate()`.

---

##  Control de Roles y Acceso (Cliente vs. Administrador)

AuraStore separa las capacidades del usuario comprador y del administrador de tienda mediante validación de edad y PIN de seguridad:

| Rol | Mecanismo de Acceso | Operaciones Permitidas |
| :--- | :--- | :--- |
| **Comprador (+18)** | Confirmación explícita en `VerificacionEdadActivity` (`edad >= 18`) | Explorar catálogo, buscar y filtrar productos, gestionar carrito, aplicar cupones, calcular envío y generar orden por WhatsApp. |
| **Menor de Edad (<18)** | Bloqueo preventivo en `VerificacionEdadActivity` | Acceso denegado al catálogo y cierre seguro de sesión. |
| **Administrador** | Validación de **PIN de Seguridad** (`ConfiguracionBD`) | Acceso completo a `InventarioActivity`: crear productos, cargar imágenes desde galería, actualizar stock/categorías y eliminar registros en SQLite. |

---

##  Pruebas y Análisis Estático

```bash
./gradlew testDebugUnitTest          # 15 pruebas estructurales (JUnit 4)
./gradlew connectedDebugAndroidTest  # 5 pruebas instrumentadas / integración SQLite
```

* **`app/src/test/java/com/example/aurastore/AuraStoreUnitTest.kt` (Caja Blanca — 15 casos):** Evalúa cada regla de negocio de forma aislada en la JVM (`ut01` a `ut15`), cubriendo caminos válidos y valores límite sin depender de Android Framework ni SQLite.
* **`app/src/androidTest/java/com/example/aurastore/AuraStoreFunctionalTest.kt` (Caja Negra / Integración — 5 casos):** Ejecuta pruebas instrumentadas sobre el emulador verificando la apertura real de `DatabaseHelper`, el esquema de la tabla `aromas`, las transacciones de `AromaDAO` (`venderAroma`, `eliminar`) y la persistencia en `SharedPreferences`.
* **Análisis Estático (SonarCloud):** Integrado en [sonarcloud.io/project/overview?id=juanch625_AuraStore1](https://sonarcloud.io/project/overview?id=juanch625_AuraStore1) para auditar *Reliability*, *Security*, *Maintainability* y *Code Smells*.
* 📄 **Reporte detallado de casos:** [pruebas/reportes/reporte_pruebas.md](pruebas/reportes/reporte_pruebas.md)

---

##  Decisiones de Diseño y Reglas de Negocio

* **Restricción de Mayoría de Edad (`RN01` — HU-12):** Al iniciar la aplicación, `VerificacionEdadActivity` intercepta la navegación. Solo usuarios con confirmación de edad $\ge 18$ años acceden al catálogo.
* **Descuento Atómico de Inventario (`RN02` — HU-02):** Al confirmar una compra, `AromaDAO.venderAroma()` actualiza el inventario restando las unidades vendidas con protección de límite inferior (`stock = max(0, stockActual - cantidad)`), evitando saldos negativos en SQLite.
* **Cálculo de Cupones y Envío por Zona (`RN03` — HU-03, HU-13):** Los descuentos promocionales se aplican sobre el subtotal de productos antes de sumar la tarifa logística diferenciada por zona geográfica de entrega.
* **Cierre Transaccional vía WhatsApp (`RN04` — HU-02):** Para agilizar la conversión comercial sin pasarela bancaria compleja, el pedido confirmado construye un `Intent` estructurado con el desglose de productos, cupón aplicado, costo de envío y total a pagar.
* **Alerta de Inventario Crítico (`RN05` — HU-10):** Todo producto cuya existencia en SQLite descienda a un umbral $\le 3$ unidades dispara un indicador visual de alerta para reposición prioritaria por parte del administrador.
* **Integridad en Eliminación CRUD (`RN06` — HU-06):** `AromaDAO.eliminar(id)` valida la existencia del identificador antes de ejecutar `db.delete()`, retornando `0` filas afectadas ante registros inexistentes sin lanzar excepciones no controladas.
