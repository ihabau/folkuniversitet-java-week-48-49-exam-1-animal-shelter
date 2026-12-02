public class Main {

    public static void main(String[] args) {
        System.out.println("Animal shelter opens");

        Dog ludde = new Dog("Ludde", 12);
        Cat misse = new Cat("Misse", 4);
        Rabbit sune = new Rabbit("Sune", 2);

        present(ludde);
        present(misse);
        present(sune);

        ludde.setWeight(0);
        System.out.println(ludde.getName() + " still weighs " + ludde.getWeight() + " kg");

        for (int day = 1; day <= 3; day++) {
            System.out.println("Day " + day + ": " + misse.getName() + " gets food and water");
        }

        System.out.println("Animals in the shelter: " + Animal.getAnimalCount());
    }

    public static void present(Animal animal) {
        System.out.println(animal.getName() + " " + animal.makeSound() + " and weighs " + animal.getWeight() + " kg");
    }
}
