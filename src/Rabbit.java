public class Rabbit extends Animal {

    public Rabbit(String name, int weight) {
        super(name, weight);
    }

    @Override
    public String makeSound() {
        return "hops";
    }
}
