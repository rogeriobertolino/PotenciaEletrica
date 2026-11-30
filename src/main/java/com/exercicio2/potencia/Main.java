package com.exercicio2.potencia;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("=== Calculadora de Potencia Eletrica ===");

            System.out.print("Digite a tensao em Volts (V): ");
            double tensao = lerNumero(scanner);

            System.out.print("Digite a corrente em Amperes (A): ");
            double corrente = lerNumero(scanner);

            CalcPotencia calculadora = new CalcPotencia();
            double potencia = calculadora.calcularPotencia(tensao, corrente);

            System.out.printf("Potencia: %.2f W%n", potencia);
        } catch (IllegalArgumentException e) {
            System.out.println(
                    "Entrada invalida. Informe numeros maiores ou iguais a zero.");
        }
    }

    private static double lerNumero(Scanner scanner) {
        return Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
    }
}
