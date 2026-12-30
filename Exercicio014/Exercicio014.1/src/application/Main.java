package application;
import entities.Conta;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Informe os dados da conta");
        System.out.print("Numero: ");
        int numero = sc.nextInt();
        System.out.print("Titular: ");
        sc.nextLine();
        String titular = sc.nextLine();
        System.out.print("Saldo inicial: ");
        double saldo = sc.nextDouble();
        System.out.print("Limite de saque: ");
        double limiteDeSaque = sc.nextDouble();

        Conta conta = new Conta(numero, titular, saldo,limiteDeSaque);

        System.out.println();
        System.out.print("Informe a quantia para saque: ");
        double quantia = sc.nextDouble();
        try {
            conta.sacar(quantia);
            System.out.printf("Novo saldo: %.2f%n", conta.getSaldo());
        }
        catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }
}