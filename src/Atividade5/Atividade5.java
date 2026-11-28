package Atividade5;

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

public class Atividade5 {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        double[] Nota1 = new double[10];
        double[] Nota2 = new double[10];
        double[] Result = new double[10];

        for (int i = 0; i < 10; i++) {
            System.out.print("Digite a nota 1 do aluno " + (i + 1) + ": ");
            Nota1[i] = sc.nextDouble();
            System.out.print("Digite a nota 2 do aluno " + (i + 1) + ": ");
            Nota2[i] = sc.nextDouble();
        }

        for (int i = 0; i < 10; i++) {
            Result[i] = (Nota1[i] + Nota2[i]) / 2;
        }

        System.out.println();
        for (int i = 0; i < 10; i++) {
            String situacao;
            if (Result[i] >= 7) {
                situacao = "aprovado";
            } else {
                situacao = "reprovado";
            }
            System.out.printf("Aluno %d - Média: %.2f - %s%n", (i + 1), Result[i], situacao);
            
            
        }
        
    }
}