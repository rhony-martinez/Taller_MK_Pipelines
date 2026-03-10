# Taller de Laboratorio de Arquitectura Microkernel y Pipelines

**Departamento de Sistemas 2026**  
**Universidad del Cauca**  
**Laboratorio de Ingeniería de Software II**  
**2026.1**

## OBJETIVO

- Aplicar la Arquitectura Microkernel en el diseño de sistemas software flexibles y extensibles.

## EL PATRÓN MICROKERNEL

### Contexto

En muchos sistemas, existen funcionalidades básicas y estables (por ejemplo: gestión de usuarios, trazabilidad, almacenamiento centralizado) que se deben mantener a lo largo del tiempo. Sin embargo, el sistema también requiere variaciones o extensiones que dependen del contexto particular (reglas de negocio, reportes, validaciones específicas, integraciones futuras).

### Problema

Si se mezcla en un mismo núcleo toda la lógica genérica con las variaciones, aparecen dificultades:

- **Rigidez**: cada vez que cambian las reglas de una modalidad, hay que modificar el núcleo completo.
- **Mantenibilidad baja**: se incrementa el riesgo de dañar funcionalidades comunes al modificar aspectos particulares.
- **Escalabilidad limitada**: resulta difícil extender el sistema a nuevas modalidades, programas o requerimientos sin afectar lo ya existente.

### Solución

El patrón Microkernel propone:

- Diseñar un núcleo mínimo y estable con la funcionalidad esencial y común a todo el sistema.
- Dejar que la lógica variable o extensible se implemente en plugins que interactúan con el núcleo mediante interfaces bien definidas.

De esta manera:

- El núcleo es responsable de las operaciones básicas (procesos, usuarios, trazabilidad).
- Los plugins encapsulan la lógica específica (validación de requisitos por modalidad, reportes especializados, integraciones externas).

---

## DESCRIPCIÓN DEL TALLER

### I. Extendiendo el programa de envío de paquetes a países como Colombia, México.

1. Descargar el proyecto del ejemplo visto en la teoría sobre el programa que envía paquetes a varios países (Colombia, México). Ejecutar el programa.
2. Entender cómo están diseñados: el núcleo, el common y los plugins.
3. Entender la función del PluginManager en el núcleo y la manera cómo carga dinámicamente cualquier plugin registrado en el archivo `plugin.properties`, a partir de la técnica de programación de reflexión.
4. Extienda el programa de tal forma que un nuevo plugin envíe paquetes a Argentina.
5. Capture dos pantallazos que evidencien el correcto funcionamiento del plugin: el primero del código fuente y el segundo de la ejecución del programa.

### II. Creando una versión de Microkernel para el proyecto de curso.

El objetivo de esta parte es construir una aplicación del proyecto de clase, muy simple, de "reportes" que pueda generar diferentes tipos de reportes (ej. HTML, JSON, PDF, etc.) a través de plugins. La aplicación debe estar basada en el ejemplo de envío de paquetes, reutilizando sus componentes de software.

#### Implementación del common

1. Crear el proyecto `common` en Java Maven que contenga la clase muy simple `Appointment` con los atributos básicos que representen el agendamiento de una cita.
2. Crear la interface `IReportPlugin` que defina un método `String generateReport(List<Appointment> data)`. Esta será la API del Microkernel para los plugins.

#### Implementación de los plugins

1. Cree un proyecto `report-html-plugin` para el plugin.
2. Implemente la lógica del plugin.
3. Cree un proyecto `report-json-plugin` para el plugin.
4. Implemente la lógica del plugin.

#### Implementación del core

1. Crear el proyecto `core` en Java Maven.
2. Crear la clase `ReportPluginManager` como una fábrica que utiliza reflexión para crear dinámicamente los plugins.
3. Cree la clase `AppointmentService` que tenga un método `getAll()` que por simplicidad devuelva un `ArrayList` de objetos `Appointment` (no es necesario crear un repositorio de citas).
4. Cree la clase `ReportService` que tenga métodos que generen reportes de citas en formato HTML y otro en formato JSON (se debe invocar a los plugins).
5. Cree una clase `Application` que contenga el `main` de la aplicación.

### III. Incorporando Pipelines en el Microkernel

Para mejorar la organización del flujo de generación de reportes, se debe implementar un pipeline de procesamiento:

1. Crear la interfaz `PipelineStage` con el método `String process(List<Appointment> Appointments, String input)`.
2. Crear la clase `ReportPipeline` que permita encadenar múltiples etapas (`addStage`) y ejecutar el flujo completo (`execute`).
3. Implementar las siguientes etapas:
   - **ValidationStage**: Valida que la lista de citas no esté vacía.
   - **CedulaFormatter**: Ajusta la cédula para añadir puntuación (la cédula 1002985158 se convierte en 1.002.985.158).
   - **TransformCamelCaseNameStage**: Transforma que el nombre del paciente salga en camelCase (iniciales en mayúsculas).
   - **TransformCamelCaseDoctorStage**: Transforma que el nombre del doctor salga en camelCase (iniciales en mayúsculas).
   - **TransformDateStage**: Transforma la fecha de agendamiento en formato `dd-mmm-aaaa`, ejemplo, `23-mar-2006`.
   - **PluginStage**: invoca el plugin correspondiente para generar el reporte.

Capture un pantallazo donde se evidencie la correcta ejecución de la aplicación.

Una posible salida al ejecutar la aplicación puede ser la siguiente:

**Reporte en formato HTML:**

```html
<!DOCTYPE html>
<html lang="es">
<head>
<title>Reporte de Citas</title>
</head>
<body>
<h1>Reporte de Citas Agendadas</h1>
<table>
<thead>
<tr>
<th>ID</th>
<th>Fecha de agendamiento</th>
<th>Nombre del solicitante</th>
<th>Identificacion</th>
<th>Doctor encargado</th>
</tr>
</thead>
<tbody>
<tr>
<td>001</td>
<td>2026-03-05</td>
<td>María López</td>
<td>CC 1023456789</td>
<td>Dr. Juan Pérez</td>
</tr>
<tr>
<td>002</td>
<td>2026-03-06</td>
<td>Carlos Ramírez</td>
<td>CC 9876543210</td>
<td>Dra. Ana Torres</td>
</tr>
<tr>
<td>003</td>
<td>2026-03-07</td>
<td>Laura Gómez</td>
<td>CC 1122334455</td>
<td>Dr. Andrés Castillo</td>
</tr>
<tr>
<td>004</td>
<td>2026-03-08</td>
<td>Pedro Martínez</td>
<td>CC 5566778899</td>
<td>Dra. Sofía Herrera</td>
</tr>
<tr>
<td>005</td>
<td>2026-03-09</td>
<td>Juliana Ríos</td>
<td>CC 2233445566</td>
<td>Dr. Felipe Morales</td>
</tr>
</tbody>
</table>
</body>
</html>
```

**Reporte en formato JSON:**

```json
[
  {
    "ID": "001",
    "Fecha de agendamiento": "2026-03-05",
    "Nombre del solicitante": "María López",
    "Identificacion": "CC 1023456789",
    "Doctor encargado": "Dr. Juan Pérez"
  },
  {
    "ID": "002",
    "Fecha de agendamiento": "2026-03-06",
    "Nombre del solicitante": "Carlos Ramírez",
    "Identificacion": "CC 9876543210",
    "Doctor encargado": "Dra. Ana Torres"
  },
  {
    "ID": "003",
    "Fecha de agendamiento": "2026-03-07",
    "Nombre del solicitante": "Laura Gómez",
    "Identificacion": "CC 1122334455",
    "Doctor encargado": "Dr. Andrés Castillo"
  },
  {
    "ID": "004",
    "Fecha de agendamiento": "2026-03-08",
    "Nombre del solicitante": "Pedro Martínez",
    "Identificacion": "CC 5566778899",
    "Doctor encargado": "Dra. Sofía Herrera"
  },
  {
    "ID": "005",
    "Fecha de agendamiento": "2026-03-09",
    "Nombre del solicitante": "Juliana Ríos",
    "Identificacion": "CC 2233445566",
    "Doctor encargado": "Dr. Felipe Morales"
  }
]
```

---

## QUE SE DEBE ENTREGAR

Trabajar en los equipos definidos y entregar un documento PDF con las URL de los repositorios de las aplicaciones y los pantallazos solicitados. El trabajo se debe enviar en la tarea dispuesta por el docente.

---

## RAMAS DEL REPOSITORIO

Este repositorio contiene las siguientes ramas para organizar el desarrollo de cada ejercicio:

| Rama | Descripción |
|------|-------------|
| **main** | Rama principal. Contiene la guía del taller y la documentación general. |
| **ejercicioI** | Contiene la solución para la Parte I: Extensión del programa de envío de paquetes agregando un nuevo plugin para Argentina. |
| **ejercicioII** | Contiene la solución para la Parte II: Implementación de una versión Microkernel para reportes (HTML y JSON). |
| **ejercicioIII** | Contiene la solución para la Parte III: Incorporación de Pipelines en el Microkernel con múltiples etapas de procesamiento. |

### Cómo trabajar con las ramas

Para cambiar a una rama específica y revisar la solución de un ejercicio:

```bash
git checkout ejercicioI      # Para revisar la solución del ejercicio I
git checkout ejercicioII     # Para revisar la solución del ejercicio II
git checkout ejercicioIII    # Para revisar la solución del ejercicio III
git checkout main            # Para volver a la rama principal
```

Cada rama contiene la implementación completa con el código fuente, pom.xml con las dependencias necesarias, y evidencia de la ejecución del programa (pantallazos).

---

## RÚBRICA DE EVALUACIÓN

| Criterio | Desempeño | Nota |
|----------|-----------|------|
| Completa los dos ejercicios de codificación con éxito, implementando el núcleo y los plugins funcionales, acorde al ejemplo dado en clase y a los pasos del taller. El código es modular, limpio y sigue buenas prácticas. El sistema es extensible y se podría añadir un nuevo plugin fácilmente y/o agregar nuevas etapas del pipeline. | Excelente | 5.0 |
| Completa los dos ejercicios de codificación con pequeñas fallas. | Bueno | 4.0 |
| Completa los dos ejercicios de codificación con fallas importantes. | Satisfactorio | 3.0 |
| No completa los dos ejercicios, hay fallas considerables de diseño y codificación. | Insatisfactorio | 2.0 ó 1.0 |

---
## Cómo ejecutar el código
1. **Clona el repositorio**:
```
   git clone [URL_DEL_REPOSITORIO]
   cd Taller_MK_Pipelines
   ```

2. **Explora las ramas**:
   ```bash
   git branch -r  # Ver ramas remotas
   git checkout ejercicio-1  # Cambia a la rama del ejercicio 1
   ```

3. **Ejecuta el código**:
   - Sigue las instrucciones específicas en el README de cada rama.
   - Revisa los comentarios en el código para entender la implementación.

## Estructura del Proyecto

La estructura del repositorio varía según la rama. En la **rama main** encontrarás:

- `README.md`: Este archivo con la documentación general del taller.
- `.git/`: Directorio de control de versiones Git.

### Estructura por rama:

#### **ejercicioI** - Extensión de envío de paquetes
```
ejercicioI/
├── core/                      # Núcleo con PluginManager
├── common/                    # Interfaces y clases compartidas
├── plugin-colombia/           # Plugin para Colombia
├── plugin-mexico/             # Plugin para México
├── plugin-argentina/          # Plugin nuevo para Argentina
├── pom.xml                   # POM padre del proyecto
└── README.md                 # Documentación específica
```

#### **ejercicioII** - Microkernel para reportes
```
artiFactId/
├── common/                    # Clase Appointment e IReportPlugin
├── core/                      # ReportPluginManager, AppointmentService, ReportService
├── report-html-plugin/        # Generador de reportes HTML
├── report-json-plugin/        # Generador de reportes JSON
├── pom.xml                   # POM padre del proyecto
└── README.md                 # Documentación específica
```

#### **ejercicioIII** - Pipelines en Microkernel
```
ejercicioIII/
├── common/                    # Clases y interfaces compartidas
├── core/                      # Núcleo con pipeline y servicios
├── report-html-plugin/        # Generador de reportes HTML
├── report-json-plugin/        # Generador de reportes JSON
├── stages/                    # Etapas del pipeline
│   ├── ValidationStage
│   ├── CedulaFormatter
│   ├── TransformCamelCaseNameStage
│   ├── TransformCamelCaseDoctorStage
│   ├── TransformDateStage
│   └── PluginStage
├── pom.xml                   # POM padre del proyecto
└── README.md                 # Documentación específica
```

---

**Autor**: Dorado Carlos, Martínez Rhony, Moscoso Juan, Quintero Andrés  
**Fecha**: 10 de marzo de 2026  