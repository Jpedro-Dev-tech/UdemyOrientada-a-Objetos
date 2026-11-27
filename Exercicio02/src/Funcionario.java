public class Funcionario {
    private String nome;
    private double salario;
    private double taxa;

    public Funcionario(String nome, double salario, double taxa) {
        this.nome = nome;
        this.salario = salario;
        this.taxa = taxa;
    }

    public double salarioLiquido() {
       return salario = salario - taxa;
    }
    public double aumentarSalario() {
        return salario = salario * (taxa /100);
    }
}
