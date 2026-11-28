package Atividade9;

import java.util.Random;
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

public class Atividade9 {

    public static void main(String[] args) {
       
            Random rand = new Random();
            
        int[][] M = new int[4][4];
        
        int maior = -1;
        int linhaMaior = 0;
        int colMaior = 0;

        System.out.println("Matriz gerada:");
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                M[i][j] = rand.nextInt(10);
                System.out.print(M[i][j] + "\t");

                if (M[i][j] > maior) {
                    maior = M[i][j];
                    linhaMaior = i;
                    colMaior = j;
                }
            }
            
            
            System.out.println();
        }

        System.out.println("Maior numero: " + maior);
        System.out.println("Posicao: linha " + linhaMaior + ", coluna " + colMaior);
    }
}