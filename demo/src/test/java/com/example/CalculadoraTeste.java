package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class CalculadoraTeste{

    Calculadora calculadora = new Calculadora();
    
    @ParameterizedTest(name = "[{index}] {0} + {1} = {2}")
    @CsvSource({
        "7, 3, 10",
        "-8, -4, -12",
        "0, 0, 0",
        "6, -3, 3"
    })
    void testeSoma(int a, int b, int resultado_esperado){
        int resultado = calculadora.Somar(a, b);
        assertEquals(resultado_esperado, resultado);
    }
}
