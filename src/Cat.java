class Cat extends Pet {
    private boolean isFluffy;

    public Cat(String name, int age, String color, boolean isFluffy) {
        super(name, age, color);
        this.isFluffy = isFluffy;
    }

    public void meow() {
        System.out.println(this.name + " meows: Meow! ");
    }

    @Override
    public void makeSound() {
        this.meow();
    }

    public void scratch() {
        this.happiness += 10;
        System.out.println(this.name + " is scratching the scratching post ");
    }

    public boolean isFluffy() {
        return this.isFluffy;
    }
}
