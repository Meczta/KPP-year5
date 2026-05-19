class Product {
    String name;
    double weight;

    public Product(String name, double weight) {
        this.name = name;
        this.weight = weight;
    }

    public void displayInfo() {
        System.out.println("Виріб: " + name + " | Вага: " + weight + " кг");
    }
}

class Detail extends Product {
    String material;

    public Detail(String name, double weight, String material) {
        super(name, weight);
        this.material = material;
    }

    @Override
    public void displayInfo() {
        System.out.println("Деталь: " + name + " | Вага: " + weight + " кг | Матеріал: " + material);
    }
}

class Assembly extends Product {
    int detailsCount;

    public Assembly(String name, double weight, int detailsCount) {
        super(name, weight);
        this.detailsCount = detailsCount;
    }

    @Override
    public void displayInfo() {
        System.out.println("Вузол: " + name + " | Вага: " + weight + " кг | Кількість деталей: " + detailsCount);
    }
}

class Mechanism extends Assembly {
    String energySource;

    public Mechanism(String name, double weight, int detailsCount, String energySource) {
        super(name, weight, detailsCount);
        this.energySource = energySource;
    }

    @Override
    public void displayInfo() {
        System.out.println("Механізм: " + name + " | Вага: " + weight + " кг | Кількість деталей: " + detailsCount + " | Джерело енергії: " + energySource);
    }
}

public class Lab2 {
    public static void main(String[] args) {
        Product product = new Product("Загальний виріб", 50.0);
        Detail detail = new Detail("Шестерня", 0.5, "Сталь");
        Assembly assembly = new Assembly("Редуктор", 35.0, 15);
        Mechanism mechanism = new Mechanism("Двигун", 150.0, 300, "Бензин");

        product.displayInfo();
        detail.displayInfo();
        assembly.displayInfo();
        mechanism.displayInfo();
    }
}
