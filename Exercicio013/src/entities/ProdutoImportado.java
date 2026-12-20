package entities;

public class ProdutoImportado extends  Produto {
    private Double taxaAduaneira;
    public ProdutoImportado() {
    }

    public ProdutoImportado(Double taxaAduaneira, String nome, Double preco) {
        super();
        this.taxaAduaneira = taxaAduaneira;
    }

    public Double getTaxaAduaneira() {
        return taxaAduaneira;
    }

    public void setTaxaAduaneira(Double taxaAduaneira) {
        this.taxaAduaneira = taxaAduaneira;
    }
    @Override
    public String etiquetaDePreco() {
        return "Nome" + getNome()
                + "Preco" + getPreco()
                + "Taxa alfandegária" + getTaxaAduaneira();
    }

    public Double precoTotal(Double preco) {
        return preco + taxaAduaneira;
    }

    @Override
    public String toString() {
        return "ProdutoImportado{" +
                "TaxaAduaneira=" + taxaAduaneira +
                '}';
    }
}
