package Atividade1;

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

public class Atividade1 {

  public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] A = new int[10];
        for (int i = 0; i < 10; i++) {
            System.out.print("Digite o valor " + i + " do vetor A: ");
            A[i] = sc.nextInt();
            
        }
        int[] B = new int[10];
        for (int i = 0; i < 10; i++) {
            B[i] = A[i] * i;
        }
        
        
        System.out.println("Vetor A:");
        for (int i = 0; i < 10; i++) {
            System.out.println(A[i]);     
        }
        
        
        System.out.println("Vetor B:");
        for (int i = 0; i < 10; i++) {
            System.out.println(B[i]);
            
            
        }
    }
}