public class PizzaOrderFacade {
    public void orderPizza() {
        System.out.println("Welcome to Pizza Delivery!");

        Pizza pizza = new BasicPizza();
        pizza = new CheeseDecorator(pizza);
        pizza = new PepperoniDecorator(pizza);

        System.out.println("You ordered: " + pizza.getDescription());
        System.out.println("Total cost: $" + pizza.getCost());

        processPayment();
        arrangeDelivery();
        System.out.println("Your pizza is on the way! 🍕");
    }

    private void processPayment() {
        System.out.println("Processing payment...");
    }

    private void arrangeDelivery() {
        System.out.println("Arranging delivery...");
    }
}