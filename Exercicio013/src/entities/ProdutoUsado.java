package entities;

import java.util.Date;

public class ProdutoUsado extends  Produto {
    private Date dataDeFabricacao;

    public ProdutoUsado() {

    }

    public ProdutoUsado(Date dataDeFabricacao, String  nome, Double preco) {
        super(nome, preco);
        this.dataDeFabricacao = dataDeFabricacao;
    }

    public Date getDataDeFabricacao() {
        return dataDeFabricacao;
    }

    public void setDataDeFabricacao(Date dataDeFabricacao) {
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
