public class Conta {

    private int numero;
    private String titular;
    private double saldo;
    private double taxa;
    private double  initialDeposit;

    public Conta(int numero, String titular, double  initialDeposit) {
        this.numero = numero;
        this.titular = titular;
        this.initialDeposit =  initialDeposit;
        saldo = 0.0;
        taxa = 5.0;
    }

    public Conta(int numero, String titular) {
        this.numero = numero;
        this.titular = titular;
    }

    public int getNumero() {
        return numero;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double getTaxa() {
        return taxa;
    }

    public void setTaxa(double taxa) {
        this.taxa = taxa;
    }

    public double getInitialDeposit() {
        return initialDeposit;
    }

    public void setInitialDeposit(double initialDeposit) {
        this.initialDeposit = initialDeposit;
    }

    @Override
    public String toString() {
        return "Conta"
                + numero
                + ", Titular: "
                + titular
                + ", saldo: $" + saldo
                ;
    }

    public double saque(double saque) {
        if (saque > 0 && (saque + taxa <= saldo)) {
            saldo = saldo - (saque + taxa);
            System.out.println("Saque realizado com sucesso!");
            System.out.println("Saldo atualizado: " + saldo);
        } else {
            System.out.println("Saque inválido ou saldo insuficiente.");
        }
        return saldo;
    }
    public double transferencia(Conta destino, double transferencia) {
        if(saldo > 0 && (transferencia <= saldo && (transferencia > 0))) {
            saldo = destino.getSaldo();
            saldo = saldo + transferencia;
            destino.setSaldo(saldo);
            System.out.println("Transferência realizada com sucesso!");
            System.out.println("Saldo da origem: " + saldo);
            System.out.println("Saldo do destino: " + destino);
        } else {
            System.out.println("Saldo insuficiente para transferência.");
        }
        return saldo;
    }
    public double depositar(double valor) {
        if (valor > 0 ) {
            saldo = saldo + valor;
            System.out.println("Deposito realizado com sucesso! ");

        } else {
            System.out.println("Valor de depósito inválido.");
        }
        return saldo;
    }
}
