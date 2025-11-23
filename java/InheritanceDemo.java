// Base class
class Animal {
    void eat() {
        System.out.println("Animal eats food.");
    }
}

// Intermediate class - Multilevel Inheritance
class Mammal extends Animal {
    void walk() {
        System.out.println("Mammal walks on land.");
    }
}

// Subclass 1 - Multilevel (Dog -> Mammal -> Animal)
class Dog extends Mammal {
    void bark() {
        System.out.println("Dog barks.");
    }
}

// Subclass 2 - Hierarchical (Cat and Dog both extend Mammal)
class Cat extends Mammal {
    void meow() {
        System.out.println("Cat meows.");
    }
}

public class InheritanceDemo {
    public static void main(String[] args) {
        System.out.println("Demonstrating Multilevel Inheritance:");
        Dog dog = new Dog();
        dog.eat();    // From Animal
        dog.walk();   // From Mammal
        dog.bark();   // From Dog

        System.out.println("\nDemonstrating Hierarchical Inheritance:");
        Cat cat = new Cat();
        cat.eat();    // From Animal
        cat.walk();   // From Mammal
        cat.meow();   // From Cat
    }
}
