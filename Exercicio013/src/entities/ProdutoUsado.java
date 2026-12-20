package entities;

import java.util.Date;

public class ProdutoUsado extends  Produto {
    private Date DataDeFabricacao;

    public ProdutoUsado() {

    }

    public ProdutoUsado(Date dataDeFabricacao) {
        DataDeFabricacao = dataDeFabricacao;
    }

    public Date getDataDeFabricacao() {
        return DataDeFabricacao;
    }

    public void setDataDeFabricacao(Date dataDeFabricacao) {
        DataDeFabricacao = dataDeFabricacao;
    }
    public String etiquetaDePreco(String preco) {
        return preco;
    }

    @Override
    public String toString() {
        return "ProdutoUsado{" +
                "DataDeFabricacao=" + DataDeFabricacao +
                '}';
    }
}
