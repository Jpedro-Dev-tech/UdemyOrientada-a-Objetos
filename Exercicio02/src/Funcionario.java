public class Funcionario {
    private String nome;
    private double salario;
    private double taxa;

    public Funcionario(String nome, double salario, double taxa) {
        this.nome = nome;
        this.salario = salario;
        this.taxa = taxa;
    }
    public double salarioLiquido(double imposto) {
       return salario = salario - imposto;
       //(salario * (taxa / 100))
    }
    public double aumentarSalario(double taxa) {
        return salario = salario + (salario * (taxa / 100));
    }
}
