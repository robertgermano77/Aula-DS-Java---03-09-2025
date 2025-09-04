package Calculo;

public class Calculadora {
    double valor1;
    double valor2;
    double resultado;

    public void somar(){

    resultado = valor1 + valor2;
    System.out.println("O valor da soma é: " + resultado);

    }

    public void subtrair(){
        resultado = valor1 - valor2;
        System.out.println("O valor da subtração é: " + resultado);
    }

    public void multiplicar(){
        resultado = valor1 * valor2;
        System.out.println("O valor da multiplicação é: " + resultado);

    }

    public void dividir(){
        resultado = valor1 / valor2;
        System.out.println("O valor da divisão é: " + resultado);

    }

    public void areaQuadrado() {
        resultado = valor1 * valor1;
        System.out.println("A área do quadrado é: " + resultado);
    }
    
    public void areaRetangulo() {
        resultado = valor1 * valor2;
        System.out.println("A área do retângulo é: " + resultado);
    }
    
    public void areaTriangulo() {
        resultado = (valor1 * valor2) / 2;
        System.out.println("A área do triângulo é: " + resultado);
    }
    
    public void volumeCubo() {
        resultado = valor1 * valor1 * valor1;
        System.out.println("O volume do cubo é: " + resultado);
    }
    
    public void volumeCone() {
        resultado = (3.1416 * valor1 * valor1 * valor2) / 3;
        System.out.println("O volume do cone é: " + resultado);
    }

    public double getResultado() {
        return resultado;
    }

    public double getValor1() {
        return valor1;
    }

    public double getValor2() {
        return valor2;
    }
    

    
    }