abstract class Animal {
    protected String name;

    public Animal(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

interface Swimmable {
    void swim();
}

interface Flyable {
    void fly();
}

class Duck extends Animal implements Swimmable, Flyable {
    public Duck(String name) {
        super(name);
    }

    @Override
    public void swim() {
        System.out.println(getName() + " đang bơi chèo bằng hai chân có màng.");
    }

    @Override
    public void fly() {
        System.out.println(getName() + " đang vỗ cánh bay lên bầu trời.");
    }
}

class Fish extends Animal implements Swimmable {
    public Fish(String name) {
        super(name);
    }

    @Override
    public void swim() {
        System.out.println(getName() + " đang bơi dưới nước bằng vây.");
    }
}

public class Main {
    public static void main(String[] args) {
        Duck duck = new Duck("Vịt Donald");
        Fish fish = new Fish("Cá Nemo");

        System.out.println("--- KHẢ NĂNG CỦA VỊT ---");
        duck.swim();
        duck.fly();

        System.out.println("\n--- KHẢ NĂNG CỦA CÁ ---");
        fish.swim();
    }
}