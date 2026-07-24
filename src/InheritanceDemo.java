// Базовый класс
class Animal {
    protected String name;

    public Animal(String name) {
        this.name = name;
    }

    public String makeSound() {
        return "Издает звук";
    }

    public String getInfo() {
        return "Это животное по имени " + name + ".";
    }
}

// Производный класс Dog (наследует Animal)
class Dog extends Animal {
    private final String breed;

    public Dog(String name, String breed) {
        super(name);  // Вызов конструктора базового класса
        this.breed = breed;
    }

    @Override  // Переопределение метода базового класса
    public String makeSound() {
        return "Гав-гав!";
    }

    public String getBreed() {
        return "Порода: " + breed + ".";
    }

    @Override
    public String getInfo() {
        return super.getInfo() + " Это собака породы " + breed + ".";
    }
}

// Производный класс Cat (наследует Animal)
class Cat extends Animal {
    public Cat(String name) {
        super(name);
    }

    @Override
    public String makeSound() {
        return "Мяу-мяу!";
    }

    @Override
    public String getInfo() {
        return super.getInfo() + " Это кошка.";
    }
}

// Тестовая программа
public class InheritanceDemo {
    public static void main(String[] args) {
        Animal animal = new Animal("Безымянный");
        Dog dog = new Dog("Рекс", "Немецкая овчарка");
        Cat cat = new Cat("Мурка");

        System.out.println("=== Базовый класс ===");
        System.out.println(animal.getInfo());
        System.out.println("Звук: " + animal.makeSound());

        System.out.println("\n=== Производный класс (Dog) ===");
        System.out.println(dog.getInfo());
        System.out.println("Звук: " + dog.makeSound());
        System.out.println(dog.getBreed());

        System.out.println("\n=== Производный класс (Cat) ===");
        System.out.println(cat.getInfo());
        System.out.println("Звук: " + cat.makeSound());

        // Демонстрация полиморфизма
        System.out.println("\n=== Полиморфизм ===");
        Animal[] animals = {dog, cat};
        for (Animal a : animals) {
            System.out.println(a.getInfo() + " Звук: " + a.makeSound());
        }
    }
}
