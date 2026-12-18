public class Main {
    public static void main(String[] args) {
        Cachorro cachorro = new Cachorro("Rex", "Pastor Alemão", 3, "Grande");
        Cachorro cachorro1 = new Cachorro("Mutante", "Pitbull", 2, "Médio");
        //Upcasting
        Animal animal = cachorro;
        Animal animal1 = cachorro1;
        //Downcasting
        if (animal instanceof Cachorro) {
            Cachorro c = (Cachorro) animal;
            System.out.println(c.getNome());
            System.out.println(c.getRaca());
            System.out.println(c.getIdade());
            System.out.println(c.getPorte());
        }
        System.out.println("--------------------------");
        if (animal1 instanceof Cachorro) {
            System.out.println(((Cachorro) animal1).getNome());
            System.out.println(((Cachorro) animal1).getRaca());
            System.out.println(((Cachorro) animal1).getIdade());
            System.out.println(((Cachorro) animal1).getPorte());
        }
    }
}