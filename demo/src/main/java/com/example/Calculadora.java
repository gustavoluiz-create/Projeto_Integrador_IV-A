package com.example;

public class Calculadora
{

    public int Somar(int a, int b){
        return a + b;
    }

    public int Subtrair(int a, int b){
        return a - b;
    }

    public int Multiplicar(int a, int b){
        return a * b;
    }

    public double Dividir(double a, double b){
        if (b == 0) {
            throw new ArithmeticException("Divisão por zero");
        }
        return a / b;
    }
}
