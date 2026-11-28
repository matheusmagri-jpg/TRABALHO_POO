package Desafio;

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

public class JogoDaVelha {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[][] tab = new char[3][3];
        char peca = 'X';
        int jogador = 1;
        int jogadas = 0;
        boolean ganhou = false;

        
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                tab[i][j] = ' ';
            }
        }

        
        
        System.out.println("Jogador 1 = X");
        System.out.println("Jogador 2 = O");

        while (!ganhou && jogadas < 9) {
            System.out.println();
            System.out.println("   1   2   3");
            for (int i = 0; i < 3; i++) {
                System.out.println((i + 1) + "  " + tab[i][0] + " | " + tab[i][1] + " | " + tab[i][2]);
                if (i < 2) {
                    System.out.println("  ---+---+---");
                }
            }
            
            
            System.out.println("Vez do jogador " + jogador + " (" + peca + ")");
            System.out.print("Linha (1 a 3): ");
            
            
            
            int linha = sc.nextInt() - 1;
            System.out.print("Coluna (1 a 3): ");
            int coluna = sc.nextInt() - 1;

            if (linha < 0 || linha > 2 || coluna < 0 || coluna > 2) {
                
                System.out.println("Posicao invalida, tente de novo.");
                
            } else if (tab[linha][coluna] != ' ') {
                
                System.out.println("Essa posicao ja esta ocupada, tente de novo.");
                
            } else {
                
                tab[linha][coluna] = peca;
                jogadas++;

                
                for (int i = 0; i < 3; i++) {
                    if (tab[i][0] == peca && tab[i][1] == peca && tab[i][2] == peca) {
                        ganhou = true;
                    }
                    if (tab[0][i] == peca && tab[1][i] == peca && tab[2][i] == peca) {
                        ganhou = true;
                    }
                }
                if (tab[0][0] == peca && tab[1][1] == peca && tab[2][2] == peca) {
                    ganhou = true;
                }
                if (tab[0][2] == peca && tab[1][1] == peca && tab[2][0] == peca) {
                    ganhou = true;
                }

                if (!ganhou) {
                    if (jogador == 1) {
                        jogador = 2;
                        peca = 'O';
                    } else {
                        jogador = 1;
                        peca = 'X';
                    }
                    }
                   
                  }
                }

        
        System.out.println();
        System.out.println("   1   2   3");
        for (int i = 0; i < 3; i++) {
            System.out.println((i + 1) + "  " + tab[i][0] + " | " + tab[i][1] + " | " + tab[i][2]);
            if (i < 2) {
                System.out.println("  ---+---+---");
            }
        }
        

        if (ganhou) {
            System.out.println("O jogador " + jogador + " (" + peca + ") venceu!");
        } else {
            System.out.println("Deu velha! Ninguem venceu.");
        }
        
        
    }
}
