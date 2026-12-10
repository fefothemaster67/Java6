package org;

public class Calculadora {

    // Método de soma utilizado nos testes
    public static int somar(int a, int b) {
        return a + b;
    }

    // Método de divisão que lança a exceção se o divisor for zero
    public static int dividir(int a, int b) {
        if (b == 0) {
            throw new DivisaoPorZeroException("Não é permitido dividir por zero!");
        }
        return a / b;
    }
}