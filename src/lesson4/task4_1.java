package lesson4;

public class task4_1 {
    public static void main(String[] args) {
        Dog dogBobik = new Dog("Бобик");
        Dog dogSharik = new Dog("Шарик");

        Cat catBarsik = new Cat("Барсик");
        Cat catMurzik = new Cat("Мурзик");
        Cat catPushok = new Cat("Пушок");

        dogBobik.run(150);
        dogBobik.swim(5);
        dogBobik.run(600);
        dogBobik.swim(15);

        catBarsik.run(150);
        catBarsik.run(250);
        catBarsik.swim(10);

        System.out.println();

        System.out.println("Создано животных: " + Animal.getCount());
        System.out.println("Создано собак: " + Dog.getCount());
        System.out.println("Создано котов: " + Cat.getCount());

        System.out.println();

        Cat[] cats = {catBarsik, catMurzik, catPushok};

        Bowl bowl = new Bowl(20);

        bowl.addFood(10);

        for (Cat cat : cats) {
            cat.eat(bowl, 10);
        }

        System.out.println();

        for (Cat cat : cats) {
            cat.info();
        }

        System.out.println();

        bowl.info();
    }
}

class Animal {
    protected String name;

    private static int count = 0;

    public Animal(String name) {
        this.name = name;
        count++;
    }

    public static int getCount() {
        return count;
    }

    public void run(int distance) {
        System.out.println(name + " пробежал " + distance + " м.");
    }

    public void swim(int distance) {
        System.out.println(name + " проплыл " + distance + " м.");
    }
}

class Dog extends Animal {
    private static int count = 0;

    public Dog(String name) {
        super(name);
        count++;
    }

    public static int getCount() {
        return count;
    }

    @Override
    public void run(int distance) {
        if (distance <= 500) {
            System.out.println(name + " пробежал " + distance + " м.");
        } else {
            System.out.println(name + " не может пробежать " + distance + " м.");
        }
    }

    @Override
    public void swim(int distance) {
        if (distance <= 10) {
            System.out.println(name + " проплыл " + distance + " м.");
        } else {
            System.out.println(name + " не может проплыть " + distance + " м.");
        }
    }
}

class Cat extends Animal {
    private static int count = 0;

    private boolean satiety;

    public Cat(String name) {
        super(name);
        count++;
        satiety = false;
    }

    public static int getCount() {
        return count;
    }

    @Override
    public void run(int distance) {
        if (distance <= 200) {
            System.out.println(name + " пробежал " + distance + " м.");
        } else {
            System.out.println(name + " не может пробежать " + distance + " м.");
        }
    }

    @Override
    public void swim(int distance) {
        System.out.println(name + " не умеет плавать.");
    }

    public void eat(Bowl bowl, int appetite) {
        if (bowl.getFood() >= appetite) {
            bowl.decreaseFood(appetite);
            satiety = true;
            System.out.println(name + " покушал.");
        } else {
            System.out.println(name + " не стал есть. Недостаточно еды.");
        }
    }

    public void info() {
        System.out.println(name + ": " + (satiety ? "сыт" : "голоден"));
    }
}

class Bowl {
    private int food;

    public Bowl(int food) {
        this.food = Math.max(food, 0);
    }

    public int getFood() {
        return food;
    }

    public void decreaseFood(int amount) {
        if (amount > 0 && food >= amount) {
            food -= amount;
        }
    }

    public void addFood(int amount) {
        if (amount > 0) {
            food += amount;
        }
    }

    public void info() {
        System.out.println("В миске осталось еды: " + food);
    }
}