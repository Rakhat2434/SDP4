class Dog extends Pet {
    private String breed;

    public Dog(String name, int age, String color, String breed) {
        super(name, age, color);
        this.breed = breed;
    }

    public void bark() {
        System.out.println(this.name + " barks: Woof-woof! ");
    }

    @Override
    public void makeSound() {
        this.bark();
    }

    public void fetch() {
        if (this.energy < 15) {
            System.out.println(this.name + " is too tired to fetch the ball");
        } else {
            this.happiness += 15;
            this.energy -= 15;
            System.out.println(this.name + " fetched the ball! Good dog! ");
        }
    }

    public String getBreed() {
        return this.breed;
    }
}