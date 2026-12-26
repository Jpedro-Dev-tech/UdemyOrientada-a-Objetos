import java.util.Scanner;
/*
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1 = 10;
        int n2 = 0;
        int resultado = 0;
        try {
            resultado = n1 / n2;
            System.out.println("Resultado: " + resultado);
        }
        catch (ArithmeticException e) {
            System.out.println("Não é possível dividir por zero!");
        }
        finally {
            System.out.println("Operação finalizada!");
        }
    }
}*/
public class Main {
    public static void main(String[] args) {

    }
    Scanner input = new Scanner(System.in);
    public static void validarIdade(int idade) {
        if (idade < 18) {
            throw new IllegalArgumentException(
                    "A idade deve ser maior ou igual a 18"
            );
        }

        System.out.println("Idade válida!");
    }
}