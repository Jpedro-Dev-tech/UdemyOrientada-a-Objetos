package app;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Locale .setDefault(Locale.US);
        int produto;
        System.out.println("Digite o número de produtos: ");
        produto = sc.nextInt();
        for (int i=0; i<produto; i++){
            System.out.println("Comum, usado ou importado (C/U/I) ");
            String opcao = sc.next();
            sc.nextLine();
            System.out.println("Dados do produto: "+(i+1));
            String dados = sc.next();
            sc.nextLine();
            System.out.println("Preço: ");
            Double preco = sc.nextDouble();
            sc.nextLine();
            System.out.println("Taxa alfandegário");
            Double taxa = sc.nextDouble();
        }
    }
}