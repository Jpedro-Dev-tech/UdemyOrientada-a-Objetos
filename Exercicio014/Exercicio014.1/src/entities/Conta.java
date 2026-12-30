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

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public Double getSaldo() {
        return saldo;
    }

    public void setSaldo(Double saldo) {
        this.saldo = saldo;
    }

    public Double getLimiteDeSaque() {
        return limiteDeSaque;
    }

    public void setLimiteDeSaque(Double limiteDeSaque) {
        this.limiteDeSaque = limiteDeSaque;
    }

    public void depositar(Double valorDepositado) {
        if (valorDepositado  == null || valorDepositado <= 0) {
            throw new IllegalArgumentException("Insira um valor valido");
        }else{
            saldo += valorDepositado;
        }
    }

    public void sacar(Double valor) {
            validarSaque(valor);
            saldo -= valor;
    }
    public void validarSaque(Double valor) {
        if (valor == null || valor <= 0) {
            throw new IllegalArgumentException("Digite valor valido!");
        }
        if (valor > getSaldo()) {
            throw new IllegalArgumentException("Erro de saque: Saldo insuficiente");
        }
        if (valor > getLimiteDeSaque()) {
            throw new IllegalArgumentException("Erro de saque: A quantia excede o limite de saque");
        }
    }
}
