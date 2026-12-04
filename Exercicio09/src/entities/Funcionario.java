package entities;

public class Funcionario {
    private String nome;
    private int id;
    private String salario;

    public Funcionario(String nome, int id, String salario) {
        this.nome = nome;
        this.id = id;
        this.salario = salario;
    }
    public Funcionario() {
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getSalario() {
        return salario;
    }

    public void setSalario(String salario) {
        this.salario = salario;
    }

    @Override
    public String toString() {
        return "Funcionario{" +
                "nome='" + nome + '\'' +
                ", id='" + id + '\'' +
                ", salario='" + salario + '\'' +
                '}';
    }
}
