package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class CalculadoraTeste{

    private Calculadora calculadora;

    @BeforeEach
    void setup(){
        calculadora = new Calculadora();
    }
    
    
    @ParameterizedTest(name = "[{index}] {0} + {1} = {2}")
    @CsvSource({
        "7, 3, 10",
        "-8, -4, -12",
        "0, 0, 0",
        "6, -3, 3"
    })
    void testeSoma(int a, int b, int resultado_esperado){
        int resultado = calculadora.somar(a, b);
        assertEquals(resultado_esperado, resultado);
    }

    @ParameterizedTest(name = "[{index}] {0} - {1} = {2}")
    @CsvSource({
        "40, 13, 27",
        "-12, -6, -6",
        "0, 0, 0",
        "-10, 15, -25"
    })
    void testeSubtracao(int a, int b, int resultado_esperado){
        int resultado = calculadora.subtrair(a, b);
        assertEquals(resultado_esperado, resultado);
    }

    @ParameterizedTest(name = "[{index}] {0} x {1} = {2}")
    @CsvSource({
        "7, 8, 56",
        "-5, -4, 20",
        "6, 0, 0",
        "8, -9, -72",
})
    void testeMultiplicacao(int a, int b, int resultado_esperado){
        int resultado = calculadora.multiplicar(a, b);
        assertEquals(resultado_esperado, resultado);
    }

    @ParameterizedTest(name = "[{index}] {0} : {1} = {2}")
    @CsvSource({
        "50, 5, 10",
        "-72, -8, 9",
        "7, 4, 1.75",
    })
    void testeDivisao(double a, double b, double resultado_esperado){
        double resultado = calculadora.dividir(a, b);
        assertEquals(resultado_esperado, resultado, 0.001);
    }
    @ParameterizedTest
    @CsvSource({
        "10, 0",
        "-5, 0"
    })
    void testeDivisaoPorZero(double a, double b) {
        assertThrows(ArithmeticException.class,
             () -> calculadora.dividir(a, b));
}
}