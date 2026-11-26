public class Retangulo {
    private double largura;
    private double altura;

    public double area() {
      return largura * altura;
    }
    public double perimetro() {
        return 2 * (largura + altura);
    }
    public double diagonal() {
        return Math.hypot(largura, altura);
    }

    public Retangulo(double largura, double altura) {
        this.largura = largura;
        this.altura = altura;
    }
}
