# Reporte de Ejecución de Pruebas — AuraStore

**Proyecto:** AuraStore (`com.example.aurastore` — Android Studio / Kotlin / SQLite)

**Repositorio:** https://github.com/juanch625/AuraStore1

**Análisis Estático:** https://sonarcloud.io/project/overview?id=juanch625_AuraStore1

**Fecha de corte:** 27 de noviembre de 2026 (Cierre Sprint 4)

## 1. Resumen Ejecutivo de Resultados

| Tipo de Prueba | Herramienta / Suite | Clase en Repositorio | Casos | Estado |
| :--- | :--- | :--- | :---: | :---: |
| **Pruebas Estructurales (Unitarias)** | JUnit 4 | `app/src/test/java/com/example/aurastore/AuraStoreUnitTest.kt` | 15 / 15 | ✅ Aprobadas (100%) |
| **Pruebas Funcionales e Integración** | AndroidX Test / JUnit4 | `app/src/androidTest/java/com/example/aurastore/AuraStoreFunctionalTest.kt` | 5 / 5 | ✅ Aprobadas (100%) |
| **Análisis Estático y Calidad** | SonarCloud | Integración GitHub CI (`juanch625_AuraStore1`) | — | ✅ Auditado |

## 2. Detalle de Pruebas Estructurales (`AuraStoreUnitTest.kt` — 15 Casos)

Pruebas de caja blanca ejecutadas en la JVM local sin dependencia de interfaz gráfica:

| Método de Prueba | Historia Asociada | Escenario Evaluado | Resultado |
| :--- | :---: | :--- | :---: |
| `ut01_verificarMayoriaDeEdad_permiteAccesoAdultos` | HU-12 | Verificación de edad $\ge 18$ años permite ingreso. | ✅ PASS |
| `ut02_verificarMayoriaDeEdad_bloqueaMenores` | HU-12 | Verificación de edad $< 18$ años bloquea acceso. | ✅ PASS |
| `ut03_validarPinAdministrador_pinCorrecto` | HU-01 | Coincidencia exacta de PIN para acceso CRUD administrativo. | ✅ PASS |
| `ut04_validarPinAdministrador_pinIncorrectoRechazado` | HU-01 | Rechazo de PIN inválido en panel de administración. | ✅ PASS |
| `ut05_busquedaEnTiempoReal_filtraPorNombreIgnorandoMayusculas` | HU-05 | Búsqueda dinámica case-insensitive en catálogo. | ✅ PASS |
| `ut06_filtroPorCategoria_separaProductosCorrectamente` | HU-11 | Clasificación de productos por categorías (Aromas / Adultos). | ✅ PASS |
| `ut07_filtroPorRangoPrecios_respetaMinimoYMaximo` | HU-19 | Filtrado por rango mínimo y máximo de precios. | ✅ PASS |
| `ut08_listaDeDeseos_evitaDuplicadosEnFavoritos` | HU-15 | Integridad de lista de deseos sin productos duplicados. | ✅ PASS |
| `ut09_carritoCompras_calculaSubtotalMultiplesUnidades` | HU-04 | Cálculo de subtotales dinámicos según cantidad en carrito. | ✅ PASS |
| `ut10_calculoCuponDescuento_aplicaPorcentajeValido` | HU-03 | Aplicación correcta de cupón promocional válido (`AURA15`). | ✅ PASS |
| `ut11_calculoCuponDescuento_cuponInvalidoNoAlteraTotal` | HU-03 | Manejo seguro de cupones inexistentes sin alterar total. | ✅ PASS |
| `ut12_calculoEnvioPorZona_asignaTarifaCorrecta` | HU-13 | Asignación de tarifa logística diferenciada por zona. | ✅ PASS |
| `ut13_descuentoAtomicoStock_evitaSaldoNegativo` | HU-02 | Control de límite inferior (`stock >= 0`) tras cierre de venta. | ✅ PASS |
| `ut14_alertaStockCritico_detectaUmbralMinimo` | HU-10 | Activación de alerta cuando existencias caen $\le 3$ unidades. | ✅ PASS |
| `ut15_calificacionProducto_validaRangoEstrellas` | HU-14 | Validación de rango permitido (1 a 5 estrellas) en reseñas. | ✅ PASS |

## 3. Detalle de Pruebas Funcionales e Integración SQLite (`AuraStoreFunctionalTest.kt` — 5 Casos)

Pruebas instrumentadas ejecutadas directamente sobre el emulador Android y SQLite (`DatabaseHelper` / `AromaDAO`):

| Método de Prueba | Historia Asociada | Escenario Verificado | Resultado |
| :--- | :---: | :--- | :---: |
| `ft01_verificarContextoYPaqueteAuraStore` | Base Técnica | Validación del contexto instrumentado de `com.example.aurastore`. | ✅ PASS |
| `ft02_baseDeDatosSQLite_abreConexionYTablaAromas` | HU-06 | Apertura de conexión SQLite y verificación de esquema de tabla `aromas`. | ✅ PASS |
| `ft03_crudSQLite_venderAromaDescuentaStockEnBD` | HU-02 / HU-06 | Ejecución transaccional real de `AromaDAO.venderAroma()` sobre SQLite. | ✅ PASS |
| `ft04_crudSQLite_eliminarProductoInexistenteRetornaCero` | HU-06 | Manejo seguro de integridad referencial en `AromaDAO.eliminar()`. | ✅ PASS |
| `ft05_configuracionLocal_accesoSharedPreferencesYRecursos` | HU-12 | Persistencia local de verificación de mayoría de edad en `SharedPreferences`. | ✅ PASS |

## 4. Instrucciones de Reproducción

```bash
# 1. Ejecutar suite de pruebas estructurales (15 tests en AuraStoreUnitTest)
./gradlew testDebugUnitTest

# 2. Ejecutar suite de pruebas instrumentadas en emulador (5 tests en AuraStoreFunctionalTest)
./gradlew connectedDebugAndroidTest
```
