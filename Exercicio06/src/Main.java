import entities.Aluguel;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc =  new Scanner(System.in);
        Locale.setDefault(Locale.US);
        Aluguel[] vect = new Aluguel[10];

        System.out.println("Quantos quartos serão alugados? ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("Aluguel" + "#" + (i + 1) + ": ");
            System.out.print("Nome :");
            sc.nextLine();
            String nome = sc.nextLine();
            System.out.print("Email :");
            String email = sc.next();
            System.out.print("Quarto: ");
            int roomNumber = sc.nextInt();

            vect[roomNumber] = new Aluguel(nome, email);
        }
        System.out.println();
        System.out.println("Busy room: ");
        for (int i = 0; i < 10; i++) {
            if (vect[i] != null) {
                System.out.println(i + ": " + vect[i]);
            }
        }
        sc.close();
    }
}