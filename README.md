# 🐙 RadioKraken - Simulador de Audio

[![Java](https://img.shields.io/badge/language-Java-blue.svg)](https://www.java.com)
[![Licencia](https://img.shields.io/badge/licencia-MIT-green)](LICENSE)
[![Versión](https://img.shields.io/badge/version-1.0.0-informational)](https://github.com/TU_USUARIO/RadioKraken)

**RadioKraken** es un proyecto simple desarrollado en Java que simula la interacción con diferentes tipos de audio, como canciones y podcasts. El programa demuestra los principios básicos de la **Programación Orientada a Objetos (POO)**, incluyendo la creación de clases, objetos y la interacción entre ellos.

---

## 📜 Tabla de Contenidos

- [Características Principales](#-características-principales)
- [Estructura del Proyecto](#-estructura-del-proyecto)
- [Cómo Empezar](#-cómo-empezar)
- [Modo de Uso](#-modo-de-uso)
- [Licencia](#-licencia)

---

## ✨ Características Principales

* **Modelado de Audio:** Utiliza clases para representar diferentes tipos de contenido de audio (`Cancion`, `Podcast`).
* **Simulación de Interacciones:** Simula acciones comunes como dar "like" y reproducir contenido para calcular su popularidad.
* **Sistema de Favoritos:** Incluye una clase `MisFavoritos` que permite agrupar y gestionar una colección de audios preferidos.
* **Código Limpio:** El proyecto está estructurado de manera clara, ideal para fines educativos y para entender conceptos de POO.

---

## 📂 Estructura del Proyecto

El proyecto está organizado en los siguientes paquetes y clases principales:

* **`com.krakendevcl.radiokraken.principal`**
    * `Principal.java`: La clase principal que contiene el método `main` para ejecutar la simulación.
* **`com.krakendevcl.radiokraken.modelos`**
    * `Cancion.java`: Modela una canción con atributos como título y cantante.
    * `Podcast.java`: Modela un podcast con atributos como título y presentador.
    * `MisFavoritos.java`: Gestiona una lista de audios favoritos.

---

## 🚀 Cómo Empezar

Para ejecutar este proyecto localmente, solo necesitas tener el **JDK (Java Development Kit)** instalado en tu sistema.

**Pasos:**

1.  **Clona el repositorio:**
    ```sh
    git clone [https://github.com/TU_USUARIO/RadioKraken.git](https://github.com/TU_USUARIO/RadioKraken.git)
    ```
2.  **Navega al directorio del proyecto:**
    ```sh
    cd RadioKraken/src
    ```
3.  **Compila los archivos Java:**
    ```sh
    javac com/krakendevcl/radiokraken/principal/Principal.java com/krakendevcl/radiokraken/modelos/*.java
    ```
4.  **Ejecuta la clase principal:**
    ```sh
    java com.krakendevcl.radiokraken.principal.Principal
    ```
---

## 🖥️ Modo de Uso

El programa se ejecuta a través de la línea de comandos. La clase `Principal` crea instancias de `Cancion` y `Podcast`, simula un número de reproducciones y "likes" para cada uno, y finalmente los agrega a una lista de favoritos.

La salida en la consola mostrará el total de reproducciones y "likes" de la canción de ejemplo.

---

## 📝 Licencia

Este proyecto es de código abierto y está distribuido bajo la **Licencia MIT**. Esto significa que eres libre de usar, copiar, modificar, fusionar, publicar, distribuir y vender copias del software.

Para más detalles, consulta el archivo `LICENSE` en el repositorio.
