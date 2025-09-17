/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.numeros;

/**
 *
 * @author Diogenes
 */
public class Numeros {

    public static void main(String[] args) {
        
        // Calculamos a quantidade de números entre 100 e 125 (inclusive)
        int quantidade = 125 - 100 + 1;
        
        // Exibimos o resultado
        System.out.println("Quantidade de números entre 100 e 125 (inclusive): " + quantidade);
        
        // Podemos também listar todos os números para verificação
        System.out.println("Números no intervalo:");
        for (int numero = 100; numero <= 125; numero++) {
            System.out.print(numero + " ");
        }
    }
}
    

