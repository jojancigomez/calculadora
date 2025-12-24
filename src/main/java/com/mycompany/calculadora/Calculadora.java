/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculadora;


public class Calculadora {

    public static void main(String[] args) {
        CalculadoraBasica calculadoraUno=new CalculadoraBasica();
        double resp=calculadoraUno.sumar(6.5,8.5);
        System.out.println("resp");
        CalculadoraCientifica calCien =new CalculadoraCientifica();
        calCien.dimension = 6.8;
        calCien.numeroFunciones =8;
        calculadoraUno.imprimirDatos(calCien);
    }
    
}
