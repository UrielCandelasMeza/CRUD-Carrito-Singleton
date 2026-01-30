# 🛒 Carrito de Compras - Java Console App

Este es un sistema de gestión de productos basado en consola, desarrollado en **Java** utilizando el sistema de construcción **Gradle**. El proyecto permite realizar operaciones CRUD (Crear, Leer, Actualizar y Eliminar) sobre un catálogo de productos almacenado en memoria.

## 📋 Funcionalidades

El programa ofrece un menú interactivo con las siguientes opciones:

1. **Añadir producto:** Permite capturar nombre, precio y cantidad.
2. **Consultar todos los productos:** Muestra una lista detallada de los productos existentes con su respectivo índice.
3. **Consultar producto por ID:** Recupera la información de un producto específico mediante su índice en la lista.
4. **Editar producto por ID:** Permite sobrescribir los datos de un producto existente.
5. **Eliminar producto por ID:** Remueve un producto del catálogo permanentemente.
6. **Finalizar programa:** Cierra la aplicación de forma segura.

---

## 🛠️ Arquitectura y Patrones de Diseño

El sistema está construido bajo los principios de la **Programación Orientada a Objetos** y utiliza una estructura de capas simple para separar la lógica de negocio de la interfaz de usuario.

### Patrón de Diseño: Singleton

La clase `Configuration` implementa el patrón de diseño **Singleton** (Instancia Única).

* **¿Por qué se usa?** Se garantiza que exista una **única instancia** global que gestione el estado del carrito (`cart`) a lo largo de toda la ejecución. Esto evita inconsistencias de datos y permite que cualquier parte del programa acceda a la misma lista de productos.
* **Implementación:** Utiliza un constructor privado y un método estático `getInstance()` con bloqueo de doble comprobación (*Double-Checked Locking*) y la palabra clave `volatile` para asegurar la seguridad en entornos multihilo (*Thread-Safety*).

### Entidades y Lógica

* **Producto (`org.entities`):** Clase que encapsula los atributos de un producto con validaciones básicas (por ejemplo, evitar cantidades negativas).
* **App (`org.example`):** Clase principal que gestiona el flujo del programa, la entrada de datos por teclado y la interacción con el usuario.

---

## 🚀 Cómo ejecutar el proyecto

Dado que el proyecto utiliza **Gradle**, asegúrate de estar en la raíz del proyecto (donde se encuentra el archivo `gradlew`) y ejecuta los siguientes comandos en tu terminal de Debian:

### 1. Limpiar y compilar

```bash
./gradlew clean build

```

### 2. Ejecutar la aplicación

Para una ejecución limpia y sin mensajes de progreso de Gradle que interfieran con el menú, usa el modo silencioso:

```bash
./gradlew run -q

```

---

## 💻 Requisitos técnicos

* **JDK:** 17 o superior (Recomendado 21).
* **Build System:** Gradle.
* **Sistema Operativo:** Compatible con Linux (Debian), macOS y Windows.
