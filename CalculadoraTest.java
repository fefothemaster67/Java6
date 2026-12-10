package com.exemplo;

// Importações corretas do JUnit 5
import org.Calculadora;
import org.DivisaoPorZeroException;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class CalculadoraTest {

    @BeforeEach
    void setUp() {
        // Inicializações antes de cada teste, se necessário
    }

    @Test
    @DisplayName("Divisão por zero deve lançar exceção")
    void testDivisaoPorZero() {
        assertThrows(DivisaoPorZeroException.class,
                () -> Calculadora.dividir(1, 0));
    }

    @ParameterizedTest
    @MethodSource("geradorDeTestes")
    @DisplayName("Teste de soma com MethodSource")
    void testSomaComParametros(int a, int b, int esperado) {
        assertEquals(esperado, Calculadora.somar(a, b));
    }

    private static Stream<Arguments> geradorDeTestes() {
        return Stream.of(
                Arguments.of(1, 1, 2),    // Caso positivo
                Arguments.of(-1, -1, -2), // Caso negativo
                Arguments.of(0, 5, 5)     // Caso com zero
        );
    }

    @Test
    @DisplayName("Teste tradicional de soma")
    void testCalculadora() {
        assertEquals(3, Calculadora.somar(1, 2));   // Caso positivo
        assertEquals(-1, Calculadora.somar(1, -2)); // Caso negativo
        assertEquals(0, Calculadora.somar(0, 0));   // Caso zero
    }

    @ParameterizedTest
    @CsvSource({"1, 2, 3", "1, -2, -1", "0, 0, 0"})
    @DisplayName("Teste de soma parametrizado com CSV")
    void testSomaParametrizada(int a, int b, int esperado) {
        assertAll(
                () -> assertEquals(esperado, Calculadora.somar(a, b)),
                () -> assertTrue(a + b == esperado)
        );
    }
}