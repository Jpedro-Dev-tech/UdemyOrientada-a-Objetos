package app;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Locale .setDefault(Locale.US);
        DateTimeFormatter data = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        int produto;
        System.out.println("Digite o número de produtos: ");
        produto = sc.nextInt();
        for (int i=0; i<produto; i++){
            System.out.println("Comum, usado ou importado (C/U/I) ");
            String opcao = sc.next();
            System.out.println("Dados do produto: "+(i+1));
            String dados = sc.next();
            System.out.println("Preço: ");
            double preco = sc.nextDouble();
            sc.nextLine();
            System.out.println("Taxa alfandegário: ");
            double taxa = sc.nextDouble();
            sc.nextLine();
            System.out.println("Data de fabricação (dd/MM/yyyy):");
            LocalDate dataFabricacao = LocalDate.parse(sc.nextLine(), data);

            if (opcao.equals("I")) {
                System.out.println("Digite a taxa alfandegária: ");
                taxa = sc.nextDouble();
            }else{
                System.out.println("Zero de imposto");
            }
        }
    }
}