package Atividade2;

import java.util.Scanner;
//import java.util.ArrayList; // Lista dinâmica que cresce automaticamente
//import java.util.HashMap; // Mapa chave→valor, acesso rápido por chave
//import java.util.Map; // Interface base para mapas como HashMap e TreeMap
//import java.util.Date; // Representa uma data e hora específicas
//import java.text.SimpleDateFormat; // Formata e analisa datas no formato desejado
//import java.util.Random; // Gera números pseudoaleatórios
//import java.util.Arrays; // Utilitários para trabalhar com arrays (ordenar, buscar, comparar)
//import java.util.Collections; // Operações prontas para coleções (ordenar, embaralhar, máximo/mínimo)
//import java.math.BigDecimal; // Números decimais com precisão exata (evita erros de ponto flutuante)
//import java.io.IOException; // Exceção para erros de entrada e saída (leitura/escrita de arquivos)

public class Atividade2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] A = new int[10];
        
        int[] B = new int[10];
        
        int[] C = new int[10];
        

        System.out.println("Digite os 10 valores do vetor A:");
        for (int i = 0; i < 10; i++) {
            A[i] = sc.nextInt();
        }

        
        
        System.out.println("Digite os 10 valores do vetor B:");
        for (int i = 0; i < 10; i++) {
            B[i] = sc.nextInt();
        }

        
        
        for (int i = 0; i < 10; i++) {
            C[i] = A[i] + B[i];
        }

        
        System.out.println("Vetor A:");
        for (int i = 0; i < 10; i++) {
            System.out.println(A[i]);
        }

        
        System.out.println("Vetor B:");
        for (int i = 0; i < 10; i++) {
            System.out.println(B[i]);
        }

        
        System.out.println("Vetor C:");
        for (int i = 0; i < 10; i++) {
            System.out.println(C[i]);
            
            
            
        }
    }
}
