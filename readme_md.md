# AuraStore — E-Commerce Móvil Nativo (Android)

Aplicación móvil nativa desarrollada en **Android Studio** con persistencia local en **SQLite**, orientada a la comercialización especializada de productos para adultos y aromas esenciales. Incluye validación obligatoria de mayoría de edad (+18), catálogo interactivo con filtros en tiempo real, motor transaccional con cupones promocionales, cálculo de envío por zona, descuento atómico de inventario, cierre de pedido vía WhatsApp y panel administrativo protegido por PIN.

---

## 📊 Balance de Gestión en JIRA

* **Duración:** 10 semanas (5 Sprints — 05 Oct al 11 Dic 2026)
* **Alcance Total:** 4 Épicas · 20 Historias de Usuario · 66 Story Points (SP)
* **Estado Actual (Cierre Sprint 4):** **16 de 20 HUs completadas (80%)** · **53 de 66 SP entregados (80.3%)**

| Épica | Descripción | HUs Asociadas | Estado |
| :--- | :--- | :--- | :--- |
| **EP-01** | Autenticación, Seguridad y Personalización | HU-01, HU-12, HU-18 (8 SP) | 75% (6/8 SP) |
| **EP-02** | Catálogo de Productos y Búsqueda Avanzada | HU-05, HU-07, HU-08, HU-11, HU-15, HU-19 (17 SP) | 100% (17/17 SP) |
| **EP-03** | Motor Transaccional y Procesamiento de Pedidos | HU-02, HU-03, HU-04, HU-13 (14 SP) | 100% (14/14 SP) |
| **EP-04** | Administración de Inventario y Post-Venta | HU-06, HU-09, HU-10, HU-14, HU-16, HU-17, HU-20 (27 SP) | 59.3% (16/27 SP) |

---

## 🧪 Estrategia y Ejecución de Pruebas

El aseguramiento de calidad de **AuraStore** se divide en tres niveles verificables:

1. **Pruebas Estructurales (Caja Blanca — JUnit 4):**
   * Ubicación: `app/src/test/java/com/example/aurastore/AuraStoreUnitTest.kt`
   * Alcance: 15 pruebas unitarias enfocadas en reglas de negocio puras (validación de mayoría de edad +18, PIN administrativo, filtros en tiempo real, rangos de precio, cálculo de cupones promocionales, tarifas de envío por zona geográfica, alertas de stock crítico y descuento atómico de inventario).
   * Comando de ejecución:
     ```bash
     ./gradlew testDebugUnitTest
     ```

2. **Pruebas Funcionales e Integración SQLite (Caja Negra — AndroidX Test):**
   * Ubicación: `app/src/androidTest/java/com/example/aurastore/AuraStoreFunctionalTest.kt`
   * Alcance: 5 pruebas instrumentadas sobre dispositivo/emulador que verifican el esquema de `DatabaseHelper`, la persistencia real en `AromaDAO` (`venderAroma`, `eliminar`) y el almacenamiento local de preferencias.
   * Comando de ejecución (con emulador activo):
     ```bash
     ./gradlew connectedDebugAndroidTest
     ```

3. **Análisis Estático de Código (SonarCloud):**
   * Inspección continua de confiabilidad, seguridad, mantenibilidad y deuda técnica.
   * 🔗 **Dashboard SonarCloud:** [Ver métricas en SonarCloud](https://sonarcloud.io/project/overview?id=juanch625_AuraStore1)

📄 **Reporte detallado de ejecución:** [Ver Reporte de Pruebas](pruebas/reportes/reporte_pruebas.md)

---

## 🚀 Requisitos y Ejecución Local

1. Clonar el repositorio:
   ```bash
   git clone https://github.com/juanch625/AuraStore1.git
   ```
2. Abrir el proyecto en **Android Studio** (Ladybug o superior) con SDK Android configurado.
3. Sincronizar dependencias con Gradle y ejecutar la aplicación en un emulador (API 26+) o dispositivo físico.