# Yecoft V2

> Aplicacion de escritorio moderna en Java 22 para la gestion comercial integral (inventarios, cotizaciones, ventas, vendedores y reportes).

*Nota: Este proyecto se encuentra actualmente en desarrollo. La version 1 se utiliza actualmente en produccion.*

---

## Decision de Arquitectura: ¿Por que SQLite?

Se selecciono **SQLite** en lugar de un motor cliente-servidor mas robusto (como PostgreSQL, MySQL o SQL Server) debido a que el sistema fue creado para un **cliente en especifico** bajo las siguientes premisas:
- **Entorno Aislado y Monousuario:** Operacion local sin concurrencia multiusuario.
- **Hardware Compartido:** Ejecucion en una PC de uso comun (no dedicada exclusivamente a servidor de base de datos), donde instalar y mantener un motor relacional pesado seria innecesario y complejo para el usuario final.
- **Portabilidad:** Toda la informacion reside en un unico archivo de base de datos local, facilitando respaldos y despliegue inmediato.

---

## Caracteristicas Principales

- **Dashboard Comercial:** Graficos estadisticos interactivos y metricas clave de rendimiento (KPIs).
- **Gestion de Inventario:** Control de productos, marcas, costos, precios y stock con importacion masiva via CSV.
- **Cotizaciones y Ventas:** Creacion de cotizaciones, calculo de totales, generacion de documentos PDF (JasperReports) y conversion directa a ventas.
- **Gestion de Vendedores:** Registro y control de vendedores asociados.
- **Reportes Avanzados:** Filtros dinamicos, tablas detalladas y exportacion de datos.

---

## Stack Tecnologico

- **Core:** Java 22, Maven, Lombok
- **Interfaz Grafica (UI):** Java Swing, **FlatLaf** (temas claro/oscuro y acentos personalizados), MigLayout, iconos SVG (`jsvg`) y fuentes personalizadas (`Montserrat`).
- **Persistencia:** Hibernate ORM 6.6 con base de datos **SQLite**.
- **Reportes:** JasperReports / JasperReports-PDF.
- **Graficos:** JavaFX (`javafx-controls`, `javafx-swing`).
- **Arquitectura:** Arquitectura modular por capas (Controllers, Services, DAOs, DTOs) y patron orientado a eventos (`EventBus`).

---

## Estructura del Proyecto

```text
src/main/java/com/yheinder/yecoft/
├── app/          # Contenedores principales (MainFrame, MainForm)
├── controller/   # Controladores de la logica de negocio y vistas
├── dao/          # Objetos de acceso a datos (Hibernate / SQLite)
├── dto/          # Objetos de transferencia de datos
├── event/        # Sistema de eventos asincronos y EventBus
├── model/        # Entidades mapeadas con Hibernate
├── service/      # Capa de servicios comerciales e importacion
├── util/         # Utilidades de UI, PDF y conexion
└── view/         # Paneles, componentes y modales de Swing
```
