import entities.Funcionario;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Locale.setDefault(Locale.US);
        int func;
        List<Funcionario> list = new ArrayList<Funcionario>();

        System.out.print("Quantos funcioanrio serão registrado? ");
        func = input.nextInt();
        for (int i = 0; i <func; i++) {
            System.out.println("Funcionario #" + (i+1));
            System.out.print("ID: ");
            int id = input.nextInt();
            System.out.print("Nome: ");
            String nome = input.next();
            input.nextLine();
            System.out.print("Salario: ");
            double salario = input.nextDouble();
            Funcionario funcionario = new Funcionario(nome, id, salario);
            list.add(funcionario);
        }
        System.out.println("Lista de funcionarios: ");
        for (Funcionario funcionario: list) {
            System.out.println(funcionario.toString());
        }
        System.out.println("Digite o ID do funcionario que terá aumento salarial: ");
        int id = input.nextInt();
        for (Funcionario funcionario: list) {
            if (id == funcionario.getId()) {
                funcionario.setSalario(funcionario.getSalario()*1.1);
                System.out.printf("Salário: R$ %.2f%n", funcionario.getSalario());
            }
        }
        input.close();
    }
}