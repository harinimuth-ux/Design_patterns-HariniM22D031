package decorator;

public class SugarDecorator implements Coffee {
    private final Coffee coffee;

    public SugarDecorator(Coffee coffee){ this.coffee = coffee; }

    @Override
    public double getCost() { return coffee.getCost() + 1.0; }

    @Override
    public String getDescription() { return coffee.getDescription() + ", Sugar"; }
}
