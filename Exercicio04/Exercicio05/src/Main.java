import java.util.Locale;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Locale.setDefault(Locale.US);
        Conta conta;
        System.out.println("Digite o número da conta: ");
        int numero = scanner.nextInt();
        System.out.println("Digite o titular da conta: ");
        scanner.nextLine();
        String titular = scanner.nextLine();
        System.out.println("Haverá depósito inicial (s/n)? ");
        char response = scanner.next().charAt(0);
        if (response == 's') {
            System.out.println("Digite o valor do depósito inicial: ");
            double initialDeposit = scanner.nextDouble();
            conta = new Conta(numero, titular, initialDeposit);
        }
        else {
            conta = new Conta(numero, titular);
        }
        System.out.println();
        System.out.println("Conta: ");
        System.out.println(conta);

        System.out.println();
        System.out.print("Valor do deposito: ");
        double depositoValue = scanner.nextDouble();
        conta.depositar(depositoValue);
        System.out.println("Atualizar dados da conta: ");
        System.out.println(conta);

        System.out.println();
        System.out.print("Valor do deposito: ");
        double valorDeSaque = scanner.nextDouble();
        conta.depositar(valorDeSaque);
        System.out.println("Atualizar dados da conta: ");
        System.out.println(conta);

        scanner.close();
    }
}