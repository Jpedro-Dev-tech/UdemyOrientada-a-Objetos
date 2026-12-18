public class Cachorro extends Animal {

    private String porte;

    public Cachorro() {
    }

    public Cachorro(String nome, String raca, int idade, String porte) {
        super(nome, raca, idade);
        this.porte = porte;
    }

    public String getPorte() {
        return porte;
    }

    public void setPorte(String porte) {
        this.porte = porte;
    }
    @Override
    public String toString() {
        return "Cachorro{" +
                "porte='" + porte + '\'' +
                "} " + super.toString();
    }
}