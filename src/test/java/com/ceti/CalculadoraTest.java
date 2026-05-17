package com.ceti;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculadoraTest {

    private final Calculadora calc = new Calculadora();

    @Test
    void testSumar() {
        assertEquals(5, calc.sumar(2, 3), "2 + 3 debe ser 5");
    }

    @Test
    void testRestar() {
        assertEquals(1, calc.restar(4, 3), "4 - 3 debe ser 1");
    }

    @Test
    void testMultiplicar() {
        assertEquals(6, calc.multiplicar(2, 3), "2 * 3 debe ser 6");
    }

    @Test
    void testDividir() {
        assertEquals(2.5, calc.dividir(5, 2), "5 / 2 debe ser 2.5");
    }

    @Test
    void testDividirPorCero() {
        assertThrows(ArithmeticException.class, () -> calc.dividir(5, 0),
                "Dividir por cero debe lanzar ArithmeticException");
    }
}
