import entities.Pessoa;

public class Main {
    public static void main(String[] args) {
        Pessoa pessoa1 = new Pessoa();

        pessoa1.setCor("Parda");
        pessoa1.setCpf("111.111.111");
        pessoa1.setNome("Pedro");
        pessoa1.setIdade("16");
        pessoa1.setSexo("M");
        System.out.println("Cor:  " + pessoa1.getCor());
        System.out.println("Cpf:  " + pessoa1.getCpf());
        System.out.println("Nome:  " + pessoa1.getNome());
        System.out.println("Idade:  " + pessoa1.getIdade());
        System.out.println("Sexo:  " + pessoa1.getSexo());

        Pessoa pessoa2 = new Pessoa();
        System.out.println("-----------------");
        pessoa2.setCor("Branco");
        pessoa2.setCpf("222.222.222");
        pessoa2.setNome("Pedro");
        pessoa2.setIdade("17");
        pessoa2.setSexo("M");
        System.out.println("Cor:  " + pessoa2.getCor());
        System.out.println("Cpf:  " + pessoa2.getCpf());
        System.out.println("Nome:  " + pessoa2.getNome());
        System.out.println("Idade:  " + pessoa2.getIdade());
        System.out.println("Sexo:  " + pessoa2.getSexo());

    }
}