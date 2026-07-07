class Animal {

    String name;
    String sound;

    Animal(String name, String sound) {

        this.name = name;
        this.sound = sound;
    }

    void makeSound() {

        System.out.println(sound);
    }
}

// Dog subclass
class Dog extends Animal {

    String breed;

    Dog(String name,
        String sound,
        String breed) {

        this.name = name;
        this.sound = sound;

        this.breed = breed;
    }

    void makeSound() {

        System.out.println(name
                + " says Bow Bow");
    }
}

// Cat subclass
class Cat extends Animal {

    String color;

    Cat(String name,
        String sound,
        String color) {

        this.name = name;
        this.sound = sound;

        this.color = color;
    }

    void makeSound() {

        System.out.println(name
                + " says Meow");
    }
}

// Cow subclass
class Cow extends Animal {

    boolean givesMilk;

    Cow(String name,
        String sound,
        boolean givesMilk) {

        this.name = name;
        this.sound = sound;

        this.givesMilk = givesMilk;
    }

    void makeSound() {

        System.out.println(name
                + " says Moo");
    }
}

public class AnimalInheritance {

    public static void main(String[] args) {

        Dog d =
                new Dog("Tommy",
                        "Bow",
                        "Labrador");

        Cat c =
                new Cat("Kitty",
                        "Meow",
                        "White");

        Cow cw =
                new Cow("Lakshmi",
                        "Moo",
                        true);

        d.makeSound();

        c.makeSound();

        cw.makeSound();
    }
}