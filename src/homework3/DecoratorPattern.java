package homework3;

interface Coffee {
    double getPrice();
    String getDescription();
}

class SimpleCoffee implements Coffee {

    @Override
    public double getPrice() {
        return 150.0;
    }

    @Override
    public String getDescription() {
        return "Простое кофе";
    }
}

// Базовый декоратор
abstract class CoffeeDecorator implements Coffee {
    protected Coffee coffee;

    public CoffeeDecorator(Coffee coffee) {
        this.coffee = coffee;
    }

    @Override
    public double getPrice() {
        return coffee.getPrice();
    }

    @Override
    public String getDescription() {
        return coffee.getDescription();
    }
}

// Конкретные декораторы
class MilkCoffee extends CoffeeDecorator {
    public MilkCoffee(Coffee coffee) {
        super(coffee);
    }

    @Override
    public double getPrice() {
        return coffee.getPrice() + 50.0;
    }

    @Override
    public String getDescription() {
        return coffee.getDescription() + ", с молоком";
    }
}

class SyrupCoffee extends CoffeeDecorator {
    public SyrupCoffee(Coffee coffee) {
        super(coffee);
    }

    @Override
    public double getPrice() {
        return coffee.getPrice() + 50.0;
    }

    @Override
    public String getDescription() {
        return coffee.getDescription() + ", с сиропом";
    }
}


public class DecoratorPattern {
    public static void main(String[] args) {
        Coffee coffee = new SimpleCoffee();
        System.out.println(coffee.getDescription() + " — " + coffee.getPrice() + "₽");

        coffee = new MilkCoffee(coffee);
        System.out.println(coffee.getDescription() + " — " + coffee.getPrice() + "₽");

        coffee = new SyrupCoffee(coffee);
        System.out.println(coffee.getDescription() + " — " + coffee.getPrice() + "₽");
    }
}
