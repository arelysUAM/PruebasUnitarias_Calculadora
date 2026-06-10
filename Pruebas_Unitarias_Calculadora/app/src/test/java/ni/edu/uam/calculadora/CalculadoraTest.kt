package ni.edu.uam.calculadora

import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class CalculadoraTest {

    private lateinit var calculadora: Calculadora

    @Before
    fun setUp() {
        // Se ejecuta antes de cada prueba para preparar los datos
        calculadora = Calculadora()
    }

    @Test
    fun verificarSuma() {
        // Caso: Sumar dos números positivos
        val resultado = calculadora.sumar(5, 3)
        assertEquals(8, resultado)
    }

    @Test
    fun verificarSumaConCero() {
        // Caso: Sumar con cero
        val resultado = calculadora.sumar(5, 0)
        assertEquals(5, resultado)
    }

    @Test
    fun verificarSumaConNumerosNegativos() {
        // Caso: Sumar con números negativos
        val resultado = calculadora.sumar(-5, 3)
        assertEquals(-2, resultado)
    }

    @Test
    fun verificarSumaDeNumerosNegativos() {
        // Caso: Sumar dos números negativos
        val resultado = calculadora.sumar(-5, -3)
        assertEquals(-8, resultado)
    }

    @Test
    fun verificarSumaDeNumeroGrande() {
        // Caso: Sumar números grandes
        val resultado = calculadora.sumar(1000000, 2000000)
        assertEquals(3000000, resultado)
    }

    // ========== PRUEBAS DE RESTA ==========

    @Test
    fun verificarResta() {
        // Caso: Restar dos números positivos
        val resultado = calculadora.restar(10, 3)
        assertEquals(7, resultado)
    }

    @Test
    fun verificarRestaConCero() {
        // Caso: Restar cero
        val resultado = calculadora.restar(5, 0)
        assertEquals(5, resultado)
    }

    @Test
    fun verificarRestaConNumerosNegativos() {
        // Caso: Restar con números negativos (10 - (-3) = 13)
        val resultado = calculadora.restar(10, -3)
        assertEquals(13, resultado)
    }

    @Test
    fun verificarRestaDeNumerosNegativos() {
        // Caso: Restar dos números negativos (-5 - (-3) = -2)
        val resultado = calculadora.restar(-5, -3)
        assertEquals(-2, resultado)
    }

    @Test
    fun verificarRestaDeNumeroGrande() {
        // Caso: Restar números grandes
        val resultado = calculadora.restar(5000000, 2000000)
        assertEquals(3000000, resultado)
    }

    @Test
    fun verificarRestaResultadoNegativo() {
        // Caso: Resta que resulta en número negativo
        val resultado = calculadora.restar(3, 10)
        assertEquals(-7, resultado)
    }

    // ========== PRUEBAS DE MULTIPLICACION ==========

    @Test
    fun verificarMultiplicacion() {
        // Caso: Multiplicar dos números positivos
        val resultado = calculadora.multiplicar(5, 3)
        assertEquals(15, resultado)
    }

    @Test
    fun verificarMultiplicacionConCero() {
        // Caso: Multiplicar por cero
        val resultado = calculadora.multiplicar(5, 0)
        assertEquals(0, resultado)
    }

    @Test
    fun verificarMultiplicacionConNumerosNegativos() {
        // Caso: Multiplicar con números negativos (10 * -3 = -30)
        val resultado = calculadora.multiplicar(10, -3)
        assertEquals(-30, resultado)
    }

    @Test
    fun verificarMultiplicacionDeNumerosNegativos() {
        // Caso: Multiplicar dos números negativos (-5 * -3 = 15)
        val resultado = calculadora.multiplicar(-5, -3)
        assertEquals(15, resultado)
    }

    @Test
    fun verificarMultiplicacionDeNumeroGrande() {
        // Caso: Multiplicar números grandes
        val resultado = calculadora.multiplicar(100000, 200000)
        assertEquals(20000000000L.toInt(), resultado)
    }

    @Test
    fun verificarMultiplicacionPorUno() {
        // Caso: Multiplicar por uno
        val resultado = calculadora.multiplicar(7, 1)
        assertEquals(7, resultado)
    }

    // ========== PRUEBAS DE DIVISION ==========

    @Test
    fun verificarDivision() {
        // Caso: Dividir dos números positivos
        val resultado = calculadora.dividir(10, 2)
        assertEquals(5, resultado)
    }

    @Test
    fun verificarDivisionEntera() {
        // Caso: División entera (truncamiento)
        val resultado = calculadora.dividir(7, 2)
        assertEquals(3, resultado)
    }

    @Test
    fun verificarDivisionConNumerosNegativos() {
        // Caso: Dividir con números negativos (-6 / 3 = -2)
        val resultado = calculadora.dividir(-6, 3)
        assertEquals(-2, resultado)
    }

    @Test(expected = ArithmeticException::class)
    fun verificarDivisionPorCero() {
        // Caso: División por cero -> debe lanzar ArithmeticException
        calculadora.dividir(5, 0)
    }

    @Test
    fun verificarDivisionDeNumeroGrande() {
        // Caso: Dividir números grandes
        val resultado = calculadora.dividir(2000000000, 2)
        assertEquals(1000000000, resultado)
    }

    // ========== PRUEBAS ADICIONALES: NÚMEROS NEGATIVOS ==========

    @Test
    fun verificarSumaResultadoNegativo() {
        // 5 + (-8) = -3
        val resultado = calculadora.sumar(5, -8)
        assertEquals(-3, resultado)
    }

    @Test
    fun verificarRestaMinuendoNegativo() {
        // -3 - 5 = -8
        val resultado = calculadora.restar(-3, 5)
        assertEquals(-8, resultado)
    }

    @Test
    fun verificarMultiplicacionNegativoPositivo() {
        // -7 * 3 = -21
        val resultado = calculadora.multiplicar(-7, 3)
        assertEquals(-21, resultado)
    }

    @Test
    fun verificarDivisionPositivoPorNegativo() {
        // 10 / -2 = -5
        val resultado = calculadora.dividir(10, -2)
        assertEquals(-5, resultado)
    }

    @Test
    fun verificarDivisionNegativoPorNegativo() {
        // -10 / -2 = 5
        val resultado = calculadora.dividir(-10, -2)
        assertEquals(5, resultado)
    }

    @Test
    fun verificarDivisionTruncamientoNegativo() {
        // -7 / 2 = -3 (truncamiento hacia cero)
        val resultado = calculadora.dividir(-7, 2)
        assertEquals(-3, resultado)
    }

}

