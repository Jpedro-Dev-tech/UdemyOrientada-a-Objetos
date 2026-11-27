import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CurrencyConverter converter = new CurrencyConverter();
        Locale.setDefault(Locale.US);

        System.out.print("Qual é a cotação do dólar? ");
        double cotacao = scanner.nextDouble();

        System.out.print("Quantos dólares você vai comprar? ");
        double dolares = scanner.nextDouble();

        double total = CurrencyConverter.totalEmReais(cotacao, dolares);
        System.out.printf("Valor a ser pago em reais = R$ %.2f%n", total);

    }
}