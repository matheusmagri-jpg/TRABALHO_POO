package trabalho_poo;

import java.util.Scanner;

public class TRABALHO_POO {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1 - Atividade 1");
        System.out.println("2 - Atividade 2");
        System.out.println("3 - Atividade 3");
        System.out.println("4 - Atividade 4");
        System.out.println("5 - Atividade 5");
        System.out.println("6 - Atividade 6");
        System.out.println("7 - Atividade 7");
        System.out.println("8 - Atividade 8");
        System.out.println("9 - Atividade 9");
        System.out.println("10 - Atividade 10");
        System.out.println("11 - Jogo da Velha");
        System.out.print("Escolha: ");
        int op = sc.nextInt();

        switch (op) {
            case 1:
                Atividade1.Atividade1.main(args);
                break;
            case 2:
                Atividade2.Atividade2.main(args);
                break;
            case 3:
                Atividade3.Atividade3.main(args);
                break;
            case 4:
                Atividade4.Atividade4.main(args);
                break;
            case 5:
                Atividade5.Atividade5.main(args);
                break;
            case 6:
                Atividade6.Atividade6.main(args);
                break;
            case 7:
                Atividade7.Atividade7.main(args);
                break;
            case 8:
                Atividade8.Atividade8.main(args);
                break;
            case 9:
                Atividade9.Atividade9.main(args);
                break;
            case 10:
                Atividade10.Atividade10.main(args);
                break;
            case 11:
                Desafio.JogoDaVelha.main(args);
                break;
            default:
                System.out.println("Opcao invalida");
        }
    }
}
