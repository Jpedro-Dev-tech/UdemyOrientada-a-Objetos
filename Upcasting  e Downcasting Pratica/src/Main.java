public class Main {
    public static void main(String[] args) {
        Cachorro cachorro = new Cachorro("Rex", "Pastor Alemão", 3, "Grande");
        //Upcasting
        Animal animal = cachorro;
        //Downcasting
        if (animal instanceof Cachorro) {
            Cachorro c = (Cachorro) animal;
            System.out.println(c.getNome());
            System.out.println(c.getRaca());
            System.out.println(c.getIdade());
            System.out.println(c.getPorte());
        }
    }
}