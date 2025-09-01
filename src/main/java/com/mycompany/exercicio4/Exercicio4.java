

package com.mycompany.exercicio4;


public class Exercicio4 {

    public static void main(String[] args) {
     String frase = "Esta é uma frase de exemplo para exercício.";

        imprimirTamanho(frase);
        imprimirMaiusculas(frase);
        imprimirMinusculas(frase);
        imprimirSubstring(frase);
    }

    // 1. Determina e imprime o tamanho da frase
    public static void imprimirTamanho(String texto) {
        int tamanho = texto.length();
        System.out.println("Tamanho da frase: " + tamanho);
    }

    // 2. Converte para maiúsculas
    public static void imprimirMaiusculas(String texto) {
        String maiusculas = texto.toUpperCase();
        System.out.println("Frase em maiúsculas: " + maiusculas);
    }

    // 3. Converte para minúsculas
    public static void imprimirMinusculas(String texto) {
        String minusculas = texto.toLowerCase();
        System.out.println("Frase em minúsculas: " + minusculas);
    }

    // 4. Extrai a substring "frase de exemplo"
    public static void imprimirSubstring(String texto) {
        int inicio = texto.indexOf("frase de exemplo");
        int fim = inicio + "frase de exemplo".length();
        String sub = texto.substring(inicio, fim);
        System.out.println("Substring extraída: " + sub);

       
        
    }
}
