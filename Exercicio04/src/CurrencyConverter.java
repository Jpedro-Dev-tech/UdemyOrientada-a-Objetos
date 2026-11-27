public class CurrencyConverter {
    private double dolar;
    private double iof;
    private double reais;
    private double valorConvertido;
    private double totalComIof;

    public double cotacaoDolar(double dolar) {
        return valorConvertido = reais / dolar;
    }
    public double imposto(double iof) {
        return totalComIof = reais + (reais * iof);
    }
    public double calcularCompra() {
        return totalComIof = valorConvertido + (valorConvertido * iof);
    }

    public CurrencyConverter(double dolar, double iof, double reais) {
        this.dolar = dolar;
        this.iof = iof;
        this.reais = reais;
    }
}
