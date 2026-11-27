import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CurrencyConverter converter = new CurrencyConverter(3.10, 0.06, 200.00);
        Locale.setDefault(Locale.US);

        System.out.println("What is the dollar price?");
        double dolar = scanner.nextDouble();
        System.out.println("How many dollars will be bought?");
        double reais = scanner.nextDouble();
        System.out.printf("Amount to be paid in reais = %.2f reais", converter.cotacaoDolar(dolar));
    }
}