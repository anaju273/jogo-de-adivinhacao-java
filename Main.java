import java.util.Scanner;
import java.util.Random;
public class Main {
    public static void main(String[] args) {
        Scanner entrada = new
                Scanner(System.in);
        Random random = new Random();
        int numeroSecreto = random.nextInt(10)
                + 1;
        int tentativa;

        System.out.println("=== JOGO DE ADIVINHACAO===");
        System.out.println("Tente adivinhar um numero de 1 a 10!");
        System.out.println("Digite seu palpite:");
        tentativa = entrada.nextInt();
        if (tentativa == numeroSecreto) {
            System.out.println("Parabens! Voce acertou!");
        } else {
            System.out.println("Voce errou!");
            System.out.println("O numero era: " + numeroSecreto);
        }
        entrada.close();
    }
}

