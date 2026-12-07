import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);

        int n, poismaior;
        double  maior;
        System.out.println("Quantos numeros vai digitar: ");
        n = sc.nextInt();

        int[] vect = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Digite um numero: ");
            vect[i] = sc.nextInt();
            sc.nextLine();
        }
        maior = 0;
        poismaior = 0;
        for (int j=0; j<n; j++) {
            maior = Math.max(maior, vect[j]);
            poismaior = Math.max(poismaior, vect[j]);
        }
        System.out.println("MAIOR VALOR: " + maior);
        System.out.println("POSICAO DO MAIOR VALOR: ");
    }
}