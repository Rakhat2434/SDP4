class Parrot extends Pet {
    private java.util.ArrayList<String> vocabulary;

    public Parrot(String name, int age, String color, java.util.ArrayList<String> vocabulary) {
        super(name, age, color);
        this.vocabulary = vocabulary;
    }

    public void talk() {
        if (!this.vocabulary.isEmpty()) {
            java.util.Random random = new java.util.Random();
            String word = this.vocabulary.get(random.nextInt(this.vocabulary.size()));
            System.out.println(this.name + " says: '" + word + "' ");
        } else {
            System.out.println(this.name + " can't talk yet");
        }
    }

    @Override
    public void makeSound() {
        this.talk();
    }

    public void learnWord(String word) {
        this.vocabulary.add(word);
        System.out.println(this.name + " learned a new word: '" + word + "'!");
    }

    public java.util.ArrayList<String> getVocabulary() {
        return this.vocabulary;
    }
}