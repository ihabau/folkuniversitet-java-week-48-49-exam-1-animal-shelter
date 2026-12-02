public class Main {

    public static void main(String[] args) {
        System.out.println("Animal shelter opens");

        Dog buddy = new Dog("Buddy", 12);
        Cat misty = new Cat("Misty", 4);
        Rabbit sunny = new Rabbit("Sunny", 2);

        present(buddy);
        present(misty);
        present(sunny);

        buddy.setWeight(0);
        System.out.println(buddy.getName() + " still weighs " + buddy.getWeight() + " kg");

        for (int day = 1; day <= 3; day++) {
            System.out.println("Day " + day + ": " + misty.getName() + " gets food and water");
        }

        System.out.println("Animals in the shelter: " + Animal.getAnimalCount());
    }

    public static void present(Animal animal) {
        System.out.println(animal.getName() + " " + animal.makeSound() + " and weighs " + animal.getWeight() + " kg");
    }
}
