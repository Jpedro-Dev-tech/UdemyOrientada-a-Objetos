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
            System.out.println("Funcionario #" + i);
            System.out.print("ID: ");
            int id = input.nextInt();
            System.out.print("Nome: ");
            String nome = input.next();
            System.out.print("Salario: ");
            String salario = input.next();
            Funcionario funcionario = new Funcionario(nome, id, salario);
            list.add(funcionario);
        }
        for (Funcionario funcionario: list) {
            System.out.println("Lista de funcionarios: ");
            System.out.println("ID: " + funcionario + "Nome: " + funcionario + "Salario: " + funcionario);
            System.out.println(funcionario);
        }
    }
}