# Animal Shelter

A Java console program that keeps track of animals in an animal shelter. Every animal has a name and a weight. Dogs, cats and rabbits make different sounds, so they are described in different ways.

## Classes

- `Animal` – abstract superclass with name, weight, the weight rule and the animal counter.
- `Dog`, `Cat` and `Rabbit` – subclasses that extend `Animal` and override `makeSound()`.
- `Main` – creates the animals, prints them, tests the rule and runs the `for` loop.

## Class diagram

```mermaid
classDiagram
    class Animal {
        <<abstract>>
        -String name
        -int weight
        -int animalCount
        +Animal(name, weight)
        +getName() String
        +getWeight() int
        +setWeight(int) void
        +makeSound() String
        +getAnimalCount() int
    }
    class Dog {
        +Dog(name, weight)
        +makeSound() String
    }
    class Cat {
        +Cat(name, weight)
        +makeSound() String
    }
    class Rabbit {
        +Rabbit(name, weight)
        +makeSound() String
    }
    Animal <|-- Dog
    Animal <|-- Cat
    Animal <|-- Rabbit
```

## 1. How to run the program

Open the project in IntelliJ and run `main` in `Main.java` with the green arrow. The Run window shows:

```text
Animal shelter opens
Buddy barks and weighs 12 kg
Misty purrs and weighs 4 kg
Sunny hops and weighs 2 kg
Cannot set weight to 0 kg. Weight is still 12 kg.
Buddy still weighs 12 kg
Day 1: Misty gets food and water
Day 2: Misty gets food and water
Day 3: Misty gets food and water
Animals in the shelter: 3
```

## 2. Troubleshooting

When I first wrote the rule in `setWeight`, I used `if (newWeight < 0)`. That allowed the weight to be set to 0, even though the rule says the weight must be greater than 0. I changed the condition to `if (newWeight < MIN_WEIGHT)`, where `MIN_WEIGHT` is 1. After that, 0 and negative values are stopped and the old weight stays the same.

## 3. Tools and resources

I used the course study guide, especially the pages about inheritance, abstract classes and polymorphism. I also looked at my earlier Java projects from Lexicon to remember how an abstract class and its subclasses are usually structured. I used IntelliJ to run the program and read error messages.

## 4. New kind

I added the class `Rabbit` and two lines in `Main`:

```java
Rabbit sunny = new Rabbit("Sunny", 2);
present(sunny);
```

The method `present(Animal animal)` was not changed. It takes the superclass `Animal`, and a rabbit is an animal. Therefore, `Rabbit`'s own `makeSound()` runs without `Main` needing to ask which kind of animal it is. No new `if` and no `instanceof` were needed.
