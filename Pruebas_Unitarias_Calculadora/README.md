# Guía Práctica: Pruebas Unitarias en Aplicaciones Android con Jetpack Compose

## Descripción del Proyecto

Este proyecto es una aplicación Android desarrollada con Jetpack Compose que demuestra cómo implementar y ejecutar pruebas unitarias en aplicaciones modernas de Android.

### Estructura del Proyecto

```
Pruebas_Unitarias_Calculadora/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/ni/edu/uam/calculadora/
│   │   │   │   ├── MainActivity.kt          # Actividad principal con interfaz Compose
│   │   │   │   └── Calculadora.kt           # Lógica de negocio (clase a probar)
│   │   │   └── res/                         # Recursos de la aplicación
│   │   ├── test/
│   │   │   └── java/ni/edu/uam/calculadora/
│   │   │       ├── CalculadoraTest.kt       # Pruebas unitarias
│   │   │       └── ExampleUnitTest.kt       # Ejemplo de prueba
│   │   └── androidTest/                     # Pruebas de instrumentación
│   └── build.gradle.kts                     # Configuración del módulo
└── gradle/
    └── libs.versions.toml                   # Versiones de dependencias
```

---

## Parte I: Creación del Proyecto

### Paso 1: Crear un nuevo proyecto
- Abrir Android Studio
- Seleccionar **New Project**
- Elegir la plantilla **Empty Activity** (Compose)
- Asignar nombre: **Calculadora**
- Seleccionar lenguaje: **Kotlin**
- Finalizar la creación

---

## Parte II: Desarrollo de la Aplicación

### Paso 2: Crear la clase de lógica de negocio

**Archivo**: `app/src/main/java/ni/edu/uam/calculadora/Calculadora.kt`

```kotlin
package ni.edu.uam.calculadora

class Calculadora {

    fun sumar(a: Int, b: Int): Int {
        return a + b
    }
}
```

Esta clase contiene la lógica de negocio que será probada en las pruebas unitarias.

### Paso 3: Diseñar interfaz con Jetpack Compose

**Archivo**: `app/src/main/java/ni/edu/uam/calculadora/MainActivity.kt`

```kotlin
@Composable
fun PantallaCalculadora(modifier: Modifier = Modifier) {
    val calculadora = Calculadora()
    var resultado by remember { mutableStateOf("") }

    Column(modifier = modifier) {
        Button(
            onClick = {
                resultado = calculadora.sumar(5, 3).toString()
            }
        ) {
            Text("Calcular")
        }

        Text(
            text = resultado,
            modifier = Modifier.testTag("resultado")
        )
    }
}
```

La interfaz contiene:
- Un **Button** para realizar la operación de suma
- Un **Text** para mostrar el resultado
- El modificador `testTag("resultado")` permite identificar el elemento en pruebas

---

## Parte III: Creación de Pruebas Unitarias

### Paso 4: Ubicar la carpeta de pruebas

```
app/src/test/java/ni/edu/uam/calculadora/
```

Las pruebas unitarias se ubican en `src/test/` (no requieren dispositivo o emulador)

### Paso 5: Crear la clase de prueba

**Archivo**: `app/src/test/java/ni/edu/uam/calculadora/CalculadoraTest.kt`

### Paso 6: Implementar la prueba unitaria

```kotlin
package ni.edu.uam.calculadora

import org.junit.Assert.assertEquals
import org.junit.Test

class CalculadoraTest {

    @Test
    fun verificarSuma() {
        // Arrange (Preparar)
        val calculadora = Calculadora()

        // Act (Actuar)
        val resultado = calculadora.sumar(5, 3)

        // Assert (Verificar)
        assertEquals(8, resultado)
    }
}
```

**Estructura AAA (Arrange-Act-Assert)**:
1. **Arrange**: Preparar los datos y objetos necesarios
2. **Act**: Ejecutar la acción a probar
3. **Assert**: Verificar que el resultado es el esperado

### Paso 7: Ejecutar la prueba

#### Opción 1: Desde la terminal
```bash
cd C:\Users\arely\Desktop\PruebasUnitarias\Pruebas_Unitarias_Calculadora
.\gradlew testDebugUnitTest
```

#### Opción 2: Desde Android Studio
1. Hacer clic derecho sobre la clase de prueba `CalculadoraTest.kt`
2. Seleccionar **Run 'CalculadoraTest'**
3. Ver los resultados en la ventana de **Run**

#### Resultado esperado:
```
BUILD SUCCESSFUL in XXs
✓ verificarSuma PASSED
```

---

## Dependencias Importantes

El proyecto utiliza las siguientes dependencias:

```toml
[versions]
junit = "4.13.2"                      # Framework de pruebas
coreKtx = "1.13.0"                    # Extensiones de Kotlin para Android
composeBom = "2026.02.01"              # Jetpack Compose
```

Configuradas en `gradle/libs.versions.toml`

---

## Conceptos Clave

### 1. Pruebas Unitarias
Son pruebas que verifican el funcionamiento correcto de units (funciones, métodos, clases) de forma aislada.

### 2. JUnit
Framework utilizado para escribir y ejecutar pruebas en Java/Kotlin. Las anotaciones principales son:
- `@Test`: Indica que un método es una prueba
- `@Before`: Se ejecuta antes de cada prueba
- `@After`: Se ejecuta después de cada prueba

### 3. Assertions
Métodos para verificar resultados:
- `assertEquals(expected, actual)`: Verifica igualdad
- `assertTrue(condition)`: Verifica que sea verdadero
- `assertFalse(condition)`: Verifica que sea falso
- `assertNotNull(value)`: Verifica que no sea nulo

---

## Buenas Prácticas

1. **Un test por comportamiento**: Cada `@Test` debe verificar un aspecto específico
2. **Nombres descriptivos**: Los nombres de las pruebas deben indicar qué se prueba
3. **Pruebas independientes**: Las pruebas no deben depender unas de otras
4. **Cobertura de casos**: Probar casos normales, límite y de error
5. **Mantener limpio**: Usar `setUp()` y `tearDown()` para preparar datos

---

## Ejecución de Pruebas en este Proyecto

Para ejecutar todas las pruebas unitarias del proyecto:

```bash
# Ejecutar todas las pruebas
.\gradlew test

# Ejecutar pruebas de debug
.\gradlew testDebugUnitTest

# Ejecutar pruebas sin cachés
.\gradlew clean test
```

Para ver el reporte de cobertura de código:

```bash
.\gradlew testDebugUnitTest --info
```

---

## Recursos Adicionales

- [Documentación de JUnit 4](https://junit.org/junit4/)
- [Testing en Android](https://developer.android.com/training/testing)
- [Jetpack Compose Testing](https://developer.android.com/develop/ui/compose/testing)
- [Kotlin Testing Guide](https://kotlinlang.org/docs/testing.html)

---

## Autor
Material educativo para enseñanza de pruebas unitarias en Android con Jetpack Compose.

Fecha: Junio 2026

