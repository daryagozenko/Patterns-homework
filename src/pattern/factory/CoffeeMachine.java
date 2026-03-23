package pattern.factory;

public class CoffeeMachine {
    private CoffeeMachine(){}

    public static void chooseCoffee(CoffeeType coffeeType){
        Coffee coffee;
        coffee = CoffeeFactory.getCoffee(coffeeType);
        coffee.cook();
    }
}
