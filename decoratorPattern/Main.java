package decoratorPattern;

public class Main {

    public static void main (String[] args) {

        BlackCoffee coffeeOrder = new BlackCoffee();

        Milk coffeeWithMilk = new Milk();
        coffeeWithMilk.setCoffee(coffeeOrder);

        CaramelSyrup coffeeWithSyrup = new CaramelSyrup();
        coffeeWithSyrup.setCoffee(coffeeWithMilk);

        System.out.println(coffeeWithSyrup.getDescription());
        System.out.println(coffeeWithSyrup.getCost());

        
    }

}