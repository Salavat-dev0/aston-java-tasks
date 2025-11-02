package homework3;

// Интерфейс стратегии
interface PaymentStrategy {
    void pay(int amount);
}

// Конкретные стратегии
class creditCardPayment implements PaymentStrategy {
    private final String creditCardNumber;

    public creditCardPayment(String creditCardNumber) {
        this.creditCardNumber = creditCardNumber;
    }

    @Override
    public void pay(int amount) {
        System.out.println("Оплата " + amount + "₽ на номер кредитной карты: " + creditCardNumber);
        // Оплата 1000 долларов на номер кредитной карты 1234-5678-9012-3456
    }

}

class PayPalPayment implements PaymentStrategy {
    private final String email;

    public PayPalPayment(String email) {
        this.email = email;
    }

    @Override
    public void pay(int amount) {
        System.out.println("Оплата " + amount + "₽ на email: " + email);
    }

}

// Контекст
class ShoppingCart {
    private PaymentStrategy paymentStrategy;

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void checkout(int amount) {
        paymentStrategy.pay(amount);
    }
}

// Использование
public class StrategyPattern {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();

        cart.setPaymentStrategy(new creditCardPayment("1234-5678-9012-3456"));
        cart.checkout(1000);

        cart.setPaymentStrategy(new PayPalPayment("user@exmaple.com"));
        cart.checkout(2000);
    }
}
