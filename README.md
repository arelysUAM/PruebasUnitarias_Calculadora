# Calculadora - Pruebas Unitarias con Jetpack Compose

## Descripción

Este proyecto consiste en una aplicación Android sencilla desarrollada con **Kotlin** y **Jetpack Compose**, cuyo objetivo es demostrar la implementación de pruebas unitarias y pruebas básicas de interfaz.

La aplicación permite realizar operaciones matemáticas básicas mediante una clase de lógica llamada `Calculadora`.

## Objetivo

Implementar y ejecutar pruebas automatizadas para validar el correcto funcionamiento de la lógica de negocio y de algunos componentes visuales de una aplicación Android.

## Tecnologías utilizadas

* Kotlin
* Android Studio
* Jetpack Compose
* JUnit
* Compose UI Testing
* Gradle

## Estructura principal del proyecto

```text
app/
 └── src/
     ├── main/
     │   └── java/ni/edu/uam/calculadora/
     │       ├── MainActivity.kt
     │       └── Calculadora.kt
     ├── test/
     │   └── java/ni/edu/uam/calculadora/
     │       └── CalculadoraTest.kt
     └── androidTest/
         └── java/ni/edu/uam/calculadora/
             └── PantallaCalculadoraTest.kt
```

## Funcionalidades implementadas

* Suma de dos números.
* Resta de dos números.
* Multiplicación de dos números.
* División de dos números.
* Validación de operaciones con números negativos.
* Prueba fallida intencionalmente para análisis.
* Prueba básica de interfaz con Jetpack Compose.

## Pruebas unitarias

Las pruebas unitarias se encuentran en la carpeta:

```text
app/src/test/
```

Estas pruebas validan directamente los métodos de la clase `Calculadora`.

Casos probados:

* Verificar suma.
* Verificar resta.
* Verificar multiplicación.
* Verificar división.
* Verificar operaciones con números negativos.
* Validar una prueba diseñada para fallar intencionalmente.

## Pruebas de interfaz

Las pruebas de interfaz se encuentran en la carpeta:

```text
app/src/androidTest/
```

Estas pruebas validan la interacción con componentes visuales de Jetpack Compose, como botones y textos mostrados en pantalla.

Material elaborado como práctica académica para el aprendizaje de pruebas unitarias e interfaz en aplicaciones Android con Jetpack Compose.
