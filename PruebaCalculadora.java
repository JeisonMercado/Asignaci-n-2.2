/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pruebacalculadora;

/**
 *
 * @author jeiso
 */
public class PruebaCalculadora {

    public static void main(String[] args) {
        Calculadora calc = new Calculadora();
        
        
        System.out.println("Suma (2 params): " + calc.sumar(5, 3));
            System.out.println("Resta (2 params): " + calc.restar(10, 4));
            System.out.println("Multiplicacion (2 params): " + calc.multiplicar(6, 7));
            System.out.println("Division (2 params): " + calc.dividir(20, 4));
        
        System.out.println("Suma (3 params): " + calc.sumar(5, 3, 2));
             System.out.println("Resta (3 params): " + calc.restar(10, 4, 2));
             System.out.println("Multiplicacion (3 params): " + calc.multiplicar(2, 3, 4));
        
        System.out.println("Suma (4 params): " + calc.sumar(1, 2, 3, 4));
             System.out.println("Resta (4 params): " + calc.restar(20, 5, 3, 2));
             System.out.println("Multiplicacion (4 params): " + calc.multiplicar(2, 2, 2, 2));
        
    }
}
