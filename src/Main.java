public class Main {
    public static void main(String[] args) {
        PizzaOrderFacade order = new PizzaOrderFacade();
        order.orderPizza();

        Pizza pizza = new BasicPizza();
        System.out.println(pizza.getDescription());
        System.out.println(pizza.getCost());

        pizza = new CheeseDecorator(pizza);
        System.out.println(pizza.getDescription());
        System.out.println(pizza.getCost());

        pizza = new PepperoniDecorator(pizza);
        System.out.println(pizza.getDescription());
        System.out.println(pizza.getCost());

    }
}