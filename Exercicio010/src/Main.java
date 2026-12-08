import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);

        int n, poismaior;
        double  maior;
        System.out.print("Quantos numeros vai digitar: ");
        n = sc.nextInt();

        double[] vect = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Digite um numero: ");
            vect[i] = sc.nextDouble();
            sc.nextLine();
        }
        maior = vect[0];
        poismaior = 0;
        for (int j=0; j<n; j++) {
            maior = Math.max(maior, vect[j]);
            poismaior = (int) Math.max(poismaior, vect[j]);
            poismaior = j;
        }
        System.out.println("MAIOR VALOR: " + maior);
        System.out.println("POSICAO DO MAIOR VALOR: " +  poismaior);
        sc.close();
    }
}