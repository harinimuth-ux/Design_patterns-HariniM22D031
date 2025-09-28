package decorator;

public class MilkDecorator implements Coffee {
    private final Coffee coffee;

    public MilkDecorator(Coffee coffee){ this.coffee = coffee; }

    @Override
    public double getCost() { return coffee.getCost() + 2.0; }

    @Override
    public String getDescription() { return coffee.getDescription() + ", Milk"; }
}
