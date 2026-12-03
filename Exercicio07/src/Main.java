import entities.Carros;

public class Main {
    public static void main(String[] args) {
        Carros carro1 = new Carros();
        Carros carro2 = new Carros();

        carro1.setMarca("Ford");
        carro1.setModelo("Ranger V6");
        carro1.setAnoFabricacao("2026");
        carro1.setCor("Vermelho");
        carro1.setPreco("300.000,00");

        carro2.setCor("Preto");
        carro2.setMarca("Toyota");
        carro2.setAnoFabricacao("2026");
        carro2.setModelo("Hilux");
        carro2.setPreco("250.000,00");

        System.out.println("Cor: " + carro1.getCor());
        System.out.println("AnoFabricacao: " + carro1.getAnoFabricacao());
        System.out.println("Preco: " + carro1.getPreco());
        System.out.println("Marca: " + carro1.getMarca());
        System.out.println("Modelo: " + carro1.getModelo());
        System.out.println("------------------------------");
        System.out.println("AnoFabricacao: " + carro2.getAnoFabricacao());
        System.out.println("Cor: " + carro2.getCor());
        System.out.println("Preco: " + carro2.getPreco());
        System.out.println("Marca: " + carro2.getMarca());
        System.out.println("Modelo: " + carro2.getModelo());
    }
}