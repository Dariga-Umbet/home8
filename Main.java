public class Main {

    public static void main(String[] args) {

        System.out.println("===== DECORATOR PATTERN =====");

        Beverage order1 = new Espresso();
        order1 = new Milk(order1);
        order1 = new Sugar(order1);

        System.out.println(order1.getDescription());
        System.out.println("Cost: $" + order1.cost());

        Beverage order2 = new Latte();
        order2 = new Caramel(order2);
        order2 = new WhippedCream(order2);

        System.out.println(order2.getDescription());
        System.out.println("Cost: $" + order2.cost());


        System.out.println("\n===== ADAPTER PATTERN =====");

        IPaymentProcessor paypal = new PayPalPaymentProcessor();
        paypal.processPayment(100);

        StripePaymentService stripeService = new StripePaymentService();
        IPaymentProcessor stripe = new StripePaymentAdapter(stripeService);
        stripe.processPayment(200);

        SquarePaymentService squareService = new SquarePaymentService();
        IPaymentProcessor square = new SquarePaymentAdapter(squareService);
        square.processPayment(300);
    }
}


///////////////////// DECORATOR PATTERN /////////////////////

abstract class Beverage {
    public abstract String getDescription();
    public abstract double cost();
}

class Espresso extends Beverage {

    public String getDescription() {
        return "Espresso";
    }

    public double cost() {
        return 2.0;
    }
}

class Tea extends Beverage {

    public String getDescription() {
        return "Tea";
    }

    public double cost() {
        return 1.5;
    }
}

class Latte extends Beverage {

    public String getDescription() {
        return "Latte";
    }

    public double cost() {
        return 3.0;
    }
}

class Mocha extends Beverage {

    public String getDescription() {
        return "Mocha";
    }

    public double cost() {
        return 3.5;
    }
}

abstract class BeverageDecorator extends Beverage {

    protected Beverage beverage;

    public BeverageDecorator(Beverage beverage) {
        this.beverage = beverage;
    }
}

class Milk extends BeverageDecorator {

    public Milk(Beverage beverage) {
        super(beverage);
    }

    public String getDescription() {
        return beverage.getDescription() + ", Milk";
    }

    public double cost() {
        return beverage.cost() + 0.5;
    }
}

class Sugar extends BeverageDecorator {

    public Sugar(Beverage beverage) {
        super(beverage);
    }

    public String getDescription() {
        return beverage.getDescription() + ", Sugar";
    }

    public double cost() {
        return beverage.cost() + 0.2;
    }
}

class WhippedCream extends BeverageDecorator {

    public WhippedCream(Beverage beverage) {
        super(beverage);
    }

    public String getDescription() {
        return beverage.getDescription() + ", Whipped Cream";
    }

    public double cost() {
        return beverage.cost() + 0.7;
    }
}

class Caramel extends BeverageDecorator {

    public Caramel(Beverage beverage) {
        super(beverage);
    }

    public String getDescription() {
        return beverage.getDescription() + ", Caramel";
    }

    public double cost() {
        return beverage.cost() + 0.6;
    }
}



///////////////////// ADAPTER PATTERN /////////////////////

interface IPaymentProcessor {
    void processPayment(double amount);
}

class PayPalPaymentProcessor implements IPaymentProcessor {

    public void processPayment(double amount) {
        System.out.println("Payment processed via PayPal: $" + amount);
    }
}

class StripePaymentService {

    public void makeTransaction(double totalAmount) {
        System.out.println("Stripe transaction completed: $" + totalAmount);
    }
}

class StripePaymentAdapter implements IPaymentProcessor {

    private StripePaymentService stripe;

    public StripePaymentAdapter(StripePaymentService stripe) {
        this.stripe = stripe;
    }

    public void processPayment(double amount) {
        stripe.makeTransaction(amount);
    }
}

class SquarePaymentService {

    public void pay(double money) {
        System.out.println("Square payment completed: $" + money);
    }
}

class SquarePaymentAdapter implements IPaymentProcessor {

    private SquarePaymentService square;

    public SquarePaymentAdapter(SquarePaymentService square) {
        this.square = square;
    }

    public void processPayment(double amount) {
        square.pay(amount);
    }
}