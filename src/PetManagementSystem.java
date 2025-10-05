public class PetManagementSystem {
    public static void main(String[] args) {
        // Create pets
        Dog dog = new Dog("Rex", 3, "brown", "Labrador");
        Cat cat = new Cat("Whiskers", 2, "orange", true);

        java.util.ArrayList<String> parrotWords = new java.util.ArrayList<>();
        parrotWords.add("Hello");
        parrotWords.add("Goodbye");
        Parrot parrot = new Parrot("Polly", 1, "green", parrotWords);

        System.out.println("=== CLASS DEMONSTRATION ===\n");

        // Work with the dog
        System.out.println(" DOG:");
        dog.status();
        dog.bark();
        dog.play();
        dog.fetch();
        dog.feed();
        dog.status();
        // Work with the cat
        System.out.println("\n CAT:");
        cat.status();
        cat.meow();
        cat.scratch();
        cat.play();
        cat.sleep();

        // Work with the parrot
        System.out.println("\n PARROT:");
        parrot.status();
        parrot.talk();
        parrot.learnWord("I want food");
        parrot.talk();
        parrot.play();
        parrot.feed();
        parrot.learnWord("Very good very good");


        // Demonstrate polymorphism with interfaces
        System.out.println("\n=== POLYMORPHISM DEMONSTRATION ===\n");
        Pet[] pets = {dog, cat, parrot};

        System.out.println("All pets making sounds:");
        for (Pet pet : pets) {
            pet.makeSound();
            parrot.talk();
        }
    }
}