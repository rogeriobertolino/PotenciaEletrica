package com.exercicio2.potencia;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class CalcPotenciaTest {

    private final CalcPotencia calculadora = new CalcPotencia();

    @Test
    void deveCalcularPotencia() {
        double potencia = calculadora.calcularPotencia(220, 5);

        assertEquals(1100.0, potencia, 0.000001);
    }

    @Test
    void deveCalcularPotenciaComValoresDecimais() {
        assertEquals(318.75, calculadora.calcularPotencia(127.5, 2.5), 0.000001);
    }

    @Test
    void deveRetornarZeroQuandoNaoHaCorrente() {
        assertEquals(0.0, calculadora.calcularPotencia(220, 0), 0.000001);
    }

    @Test
    void deveRejeitarTensaoNegativa() {
        assertThrows(IllegalArgumentException.class,
                () -> calculadora.calcularPotencia(-220, 5));
    }

    @Test
    void deveRejeitarCorrenteNegativa() {
        assertThrows(IllegalArgumentException.class,
                () -> calculadora.calcularPotencia(220, -5));
    }
}
