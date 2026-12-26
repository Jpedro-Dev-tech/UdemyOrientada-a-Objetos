package entities;

public class Conta {
    private int numero;
    private String titular;
    private Double saldo;
    private Double limiteDeSaque;

    public Conta() {
    }

    public Conta(int numero, String titular, Double saldo, Double limiteDeSaque) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldo;
        this.limiteDeSaque = limiteDeSaque;
    }

    public Double getLimiteDeSaque() {
        return limiteDeSaque;
    }

    public void setLimiteDeSaque(Double limiteDeSaque) {
        this.limiteDeSaque = limiteDeSaque;
    }

    public Double getSaldo() {
        return saldo;
    }

    public void setSaldo(Double saldo) {
        this.saldo = saldo;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public void sacar(Double valor) {
        try {
            if (valor > 0 && valor <= saldo) {
                System.out.println("Saque realizado com sucesso!");
                validarSaque(valor);
                saldo -= valor;
            }
        }
        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
    public void validarSaque(Double valor) {
        if (valor == null || valor <= 0) {
            throw new IllegalArgumentException("Erro de saque: Valor inválido");
        }
        if (valor > getLimiteDeSaque()) {
            throw new IllegalArgumentException("Erro de saque: A quantia excede o limite de saque");
        }
        if (valor > getSaldo()) {
            throw new IllegalArgumentException("Erro de saque: Saldo insuficiente");
        }
    }

    @Override
    public String toString() {
        return "Conta" +
                "numero=" + numero +
                ", titular='" + titular + '\'' +
                ", saldo=" + saldo +
                ", limiteDeSaque=" + limiteDeSaque +
                "Dados";
    }
}
