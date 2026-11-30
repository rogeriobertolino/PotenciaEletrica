package com.exercicio2.potencia;

public class CalcPotencia {

    // P = V x I (Watts = Volts x Amperes)
    public double calcularPotencia(double tensao, double corrente) {
        if (!Double.isFinite(tensao) || !Double.isFinite(corrente)
                || tensao < 0 || corrente < 0) {
            throw new IllegalArgumentException(
                    "Tensao e corrente nao podem ser negativas.");
        }

        return tensao * corrente;
    }
}
