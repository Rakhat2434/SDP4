abstract class Pet implements Feedable, Playable, Sleepable, Communicative {
    protected String name;
    protected int age;
    protected String color;
    protected int hunger;
    protected int happiness;
    protected int energy;

    public Pet(String name, int age, String color) {
        this.name = name;
        this.age = age;
        this.color = color;
        this.hunger = 50;
        this.happiness = 50;
        this.energy = 100;
    }

    @Override
    public void feed() {
        this.hunger = Math.max(0, this.hunger - 30);
        this.happiness += 10;
        System.out.println(this.name + " has eaten and is satisfied! ");
    }

    @Override
    public void play() {
        if (this.energy < 20) {
            System.out.println(this.name + " is too tired to play ");
        } else {
            this.happiness += 20;
            this.energy -= 20;
            this.hunger += 10;
            System.out.println(this.name + " is playing and having fun! ");
        }
    }

    @Override
    public void sleep() {
        this.energy = 100;
        this.hunger += 15;
        System.out.println(this.name + " has slept well and is full of energy! 💤");
    }

    public void status() {
        System.out.println("\n--- Pet Status ---");
        System.out.println("Name: " + this.name);
        System.out.println("Age: " + this.age + " years");
        System.out.println("Color: " + this.color);
        System.out.println("Hunger: " + this.hunger + "/100");
        System.out.println("Happiness: " + this.happiness + "/100");
        System.out.println("Energy: " + this.energy + "/100");
        System.out.println("------------------\n");
    }

    @Override
    public abstract void makeSound();
}
