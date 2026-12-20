package entities;

public class ProdutoImportado extends  Produto {
    private Double TaxaAduaneira;

    public ProdutoImportado() {
    }

    public ProdutoImportado(Double taxaAduaneira) {
        TaxaAduaneira = taxaAduaneira;
    }

    public Double getTaxaAduaneira() {
        return TaxaAduaneira;
    }

    public void setTaxaAduaneira(Double taxaAduaneira) {
        TaxaAduaneira = taxaAduaneira;
    }

    public String etiquetaDePreco(String preco) {
        return preco;
    }

    public Double precoTotal(Double preco) {
        return preco * TaxaAduaneira;
    }

    @Override
    public String toString() {
        return "ProdutoImportado{" +
                "TaxaAduaneira=" + TaxaAduaneira +
                '}';
    }
}
