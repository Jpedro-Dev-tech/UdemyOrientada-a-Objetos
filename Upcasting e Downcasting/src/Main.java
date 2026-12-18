import java.text.ParseException;

public class Main {
    public static void main(String[] args) throws ParseException {
        //Referencia - https://pt.stackoverflow.com/questions/131091/o-que-é-upcasting-e-downcasting-na-linguagem-java
        class Animal {
            public void fazBarulho() {
                System.out.println("silêncio");
            }
        }
        class Dog extends Animal {
            public void fazBarulho() {
                System.out.println("au au");
            }
        }
        class Cat extends Animal {
            public void fazBarulho() {
                System.out.println("miau");
            }
        }
        class Ideone {
            public void main(String[] args) {
                Dog dog = new Dog();
                Animal animal = new Animal();
                Animal animal2 = new Dog();
                Animal animal3 = new Cat();
                dog.fazBarulho();
                animal.fazBarulho();
                animal2.fazBarulho(); //concretamente é um cachorro
                animal3.fazBarulho(); //concretamente é um gato
                System.out.println("-- Castings agora --");
                ((Animal)dog).fazBarulho(); //upcasting
                ((Dog)animal2).fazBarulho(); //downcasting, funciona
                ((Dog)animal3).fazBarulho(); //downcasting, dá erro porque um gato não é um cachorro
                ((Dog)animal).fazBarulho(); //downcasting, dá erro aqui
            }
        }
    }
}