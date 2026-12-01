package entities;

public class Aluguel {
    private String nomes;
    private String email;

    public Aluguel(String nomes, String email) {
        this.nomes = nomes;
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNomes() {
        return nomes;
    }

    public void setNomes(String nomes) {
        this.nomes = nomes;
    }

    @Override
    public String toString() {
        return nomes + ", " + email;
    }
}
