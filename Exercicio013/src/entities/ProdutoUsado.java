package entities;

import java.time.LocalDate;
import java.util.Date;

public class ProdutoUsado extends  Produto {
    private LocalDate dataDeFabricacao;

    public ProdutoUsado(String nome, double preco, LocalDate date) {
        super(nome, preco);
        this.dataDeFabricacao = date;
    }

    public ProdutoUsado() {

    }

    public LocalDate getDataDeFabricacao() {
        return dataDeFabricacao;
    }

    public void setDataDeFabricacao(LocalDate dataDeFabricacao) {
        this.dataDeFabricacao = dataDeFabricacao;
    }
    @Override
    public String etiquetaDePreco() {
       return "Nome " + getNome()
               + "Preço " + getPreco()
               + "Data de Fabricação " +  getDataDeFabricacao();
    }

    @Override
    public String toString() {
        return "ProdutoUsado{"
                + " Nome=" + getNome()
                + ", Preco=" + getPreco()
                + "DataDeFabricacao=" + dataDeFabricacao +
                '}';
    }
}
