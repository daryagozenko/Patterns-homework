package pattern.factory;

public class CoffeeFactory {
    public static Coffee getCoffee(CoffeeType coffeeType){
        Coffee coffee;
        if(coffeeType.equals(CoffeeType.ESPRESSO)){
            coffee = new Espresso();
        }
        else if(coffeeType.equals(CoffeeType.AMERICANO)){
            coffee = new Americano();
        }
        else throw new IllegalArgumentException("Некорректный тип кофе");
        return coffee;
    }
}
