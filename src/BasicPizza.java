public class BasicPizza implements Pizza {
    @Override
    public String getDescription() {
        return "Basic pizza dough with tomato sauce";
    }

    @Override
    public double getCost() {
        return 5.0;
    }
}