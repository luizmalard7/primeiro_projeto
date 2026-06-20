package dobackaofront;

import java.util.Scanner;
import java.util.Random;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rd = new Random();


        int numeroSecreto = rd.nextInt(100) + 1;
        int tentativas = 0;
        int chute = 0;

        System.out.println("=== Jogo: Adivinhe o Numero ===");
        System.out.println("Pensei em um numero de 1 a 100...");
        System.out.println("Tenta adivinhar!\n");


        while (chute != numeroSecreto) {

            System.out.print("Seu palpite: ");
            chute = sc.nextInt();
            tentativas++;

            if (chute < numeroSecreto) {
                System.out.println("Ta baixo, chuta maior!\n");
            } else if (chute > numeroSecreto) {
                System.out.println("Ta alto, chuta menor!\n");
            } else {
                System.out.println("Acertou!! Era o " + numeroSecreto + " mesmo!");
            }
        }

        System.out.println("Voce tentou " + tentativas + " vez(es).\n");


        if (tentativas <= 5) {
            System.out.println("Resultado: incrivel, voce e bom nisso!");
        } else if (tentativas <= 10) {
            System.out.println("Resultado: nada mal, ta pegando o jeito!");
        } else {
            System.out.println("Resultado: demorou mas conseguiu haha");
        }

        sc.close();
    }
}