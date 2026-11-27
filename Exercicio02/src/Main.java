import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);
        System.out.println("Digite o nome do funcionário: ");
        String nome = sc.nextLine();
        System.out.println("Digite o salário do funcionário: ");
        double salario = sc.nextDouble();
        System.out.println("Digite a taxa de imposto: ");
        double imposto = sc.nextDouble();
        System.out.println("Porcentagem de aumento: ");
        double taxa = sc.nextDouble();
        Funcionario f = new Funcionario(nome, salario, taxa);
        System.out.println("Salário líquido do " + nome + ": " + f.salarioLiquido(imposto));
        System.out.println("Aumento de salário do " + nome + ": " + f.aumentarSalario(taxa));
    }
}