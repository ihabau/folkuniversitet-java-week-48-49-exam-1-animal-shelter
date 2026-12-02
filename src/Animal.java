public abstract class Animal {

    private static final int MIN_WEIGHT = 1;
    private static int animalCount = 0;

    private final String name;
    private int weight;

    public Animal(String name, int weight) {
        this.name = name;
        this.weight = weight;
        animalCount++;
    }

    public String getName() {
        return name;
    }

    public int getWeight() {
        return weight;
    }

    public static int getAnimalCount() {
        return animalCount;
    }

    public void setWeight(int newWeight) {
        if (newWeight < MIN_WEIGHT) {
            System.out.println("Cannot set weight to " + newWeight + " kg. Weight is still " + weight + " kg.");
        } else {
            weight = newWeight;
        }
    }

    public abstract String makeSound();
}
