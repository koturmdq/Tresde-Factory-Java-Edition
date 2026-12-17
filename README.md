<p align="center">
  <img src="src/main/resources/imagenes/logo-tresde.png" alt="Logo Tresde Factory" width="220">
</p>



# Tresde Factory 2.0 — Java Edition

**Sistema integral de gestión para una fábrica de impresión 3D.**

Tresde Factory 2.0 es una aplicación desarrollada en Java para gestionar las operaciones de una fábrica de impresión 3D.

El sistema centraliza la administración de clientes, empleados, productos, pedidos y stock, incorporando diferentes perfiles de usuario y herramientas para organizar los procesos operativos del negocio.

Es la evolución de una primera versión desarrollada en lenguaje C, trasladando su lógica de negocio a Java e incorporando persistencia de datos mediante MySQL y JDBC.

---

## Funcionalidades

### Gestión de usuarios
- Acceso al sistema según el perfil del usuario.
- Menús y funcionalidades diferenciados por rol.
- Administración de clientes y empleados.

### Gestión de clientes
- Administración de clientes minoristas y mayoristas.
- Validación de datos personales y de contacto.
- Aplicación de reglas comerciales según el tipo de cliente.

### Gestión de productos y stock
- Administración del catálogo de productos.
- Control de existencias.
- Actualización de stock según las operaciones realizadas.
- Validación de disponibilidad y stock suficiente.

### Gestión de pedidos
- Registro y administración de pedidos.
- Seguimiento de estados.
- Control de transiciones de estado.
- Validación de operaciones según las reglas del negocio.

### Gestión de empleados
El sistema contempla diferentes áreas de responsabilidad:
- Administración.
- Producción.
- Calidad.

Cada perfil dispone de funcionalidades acordes a sus responsabilidades dentro de la fábrica.

### Interfaz y experiencia de usuario
- Interfaz de consola organizada mediante menús.
- Pantalla de bienvenida visual.
- Identidad gráfica propia de Tresde Factory.
- Mensajes y validaciones para orientar al usuario durante las operaciones.

---

## Tecnologías utilizadas

| Tecnología | Implementación |
|---|---|
| Java | 17 |
| Maven | Gestión del proyecto y dependencias |
| MySQL | Base de datos relacional |
| JDBC | Conexión y persistencia |
| MySQL Connector/J | 8.4.0 |
| Git / GitHub | Control de versiones y trabajo colaborativo |

---

## Arquitectura del proyecto

El código está organizado en paquetes que separan responsabilidades y facilitan el mantenimiento y la evolución del sistema.

```text
src/
└── main/
    ├── java/
    │   └── tresde/
    │       ├── Main.java
    │       ├── dao/
    │       ├── excepciones/
    │       ├── generico/
    │       ├── modelo/
    │       ├── servicio/
    │       ├── ui/
    │       └── util/
    │
    └── resources/
        ├── fuentes/
        └── imagenes/
```

Capturas del sistema

![Pantalla de bienvenida](docs/screenshots/bienvenida.png)

![Menú principal](docs/screenshots/menu-principal.png)

![Menú de administración](docs/screenshots/menu-administracion.png)

### Organización por paquetes

- **dao:** acceso a datos, consultas y comunicación con MySQL mediante JDBC.
- **excepciones:** excepciones personalizadas para gestionar situaciones específicas del sistema.
- **generico:** estructuras y componentes reutilizables.
- **modelo:** entidades, clases de dominio, estados y contratos del negocio.
- **servicio:** lógica de negocio y coordinación de las operaciones del sistema.
- **ui:** menús, pantallas y componentes de interacción con el usuario.
- **util:** herramientas auxiliares, validaciones y recursos de presentación.

---

## Instalación y configuración

### Requisitos previos

- Java Development Kit (JDK) 17.
- MySQL Server.
- Git.
- Maven o un IDE con integración Maven.

### 1. Clonar el repositorio

```bash
git clone https://github.com/koturmdq/Tresde-Factory-Java-Edition.git
```

### 2. Preparar la base de datos

Crear la base de datos `tresde` en MySQL y preparar las tablas necesarias para el funcionamiento del sistema.

**Nota:** la estructura de tablas se administra directamente en MySQL. Este repositorio no incluye actualmente un script SQL de inicialización.

### 3. Configurar las credenciales

Crear un archivo llamado `config.properties` en la raíz del proyecto, al mismo nivel que `pom.xml`.

Completarlo con los datos de la instalación local de MySQL:

```properties
db.url=jdbc:mysql://localhost:3306/tresde?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=America/Argentina/Buenos_Aires
db.user=TU_USUARIO
db.password=TU_CONTRASEÑA
```

**Importante:** `config.properties` está excluido del control de versiones mediante `.gitignore`. Cada desarrollador debe configurar sus propias credenciales localmente.

Nunca publicar credenciales reales en el repositorio.

### 4. Compilar el proyecto

Desde la raíz del proyecto:

```bash
mvn clean package
```

### 5. Ejecutar la aplicación

Ejecutar la clase principal:

```text
tresde.Main
```

También puede iniciarse desde el IDE configurando `Main.java` como punto de entrada.

---

## Autores

**Desarrollo colaborativo**

- **Emmanuel Ali** — [GitHub](https://github.com/koturmdq)
- **Mateo Miguel Sanchez** — [GitHub](https://github.com/matesanchezz)

---

## Contexto académico

Proyecto integrador desarrollado en el marco de la asignatura **Programación II**, correspondiente a la Tecnicatura Universitaria en Programación de la Universidad Tecnológica Nacional — Facultad Regional Mar del Plata.

---

**Tresde Factory 2.0 — Java Edition**

*Gestión inteligente para una fábrica de impresión 3D.*
