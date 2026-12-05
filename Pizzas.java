// Abstract Pizza class
abstract class Pizza {
    String name;

    // Prepare pizza
    void prepare() {
        System.out.println("Preparing " + name);
    }

    // Bake pizza
    void bake() {
        System.out.println("Baking " + name);
    }

    // Cut pizza
    void cut() {
        System.out.println("Cutting " + name);
    }

    // Box pizza
    void box() {
        System.out.println("Boxing " + name);
    }

    String getName() {
        return name;
    }
}

// New York Style Cheese Pizza
class NyStyleCheesePizza extends Pizza {
    NyStyleCheesePizza() {
        name = "New York Style Cheese Pizza";
    }
}

// Chicago Style Cheese Pizza
class ChicagoStyleCheesePizza extends Pizza {
    ChicagoStyleCheesePizza() {
        name = "Chicago Style Cheese Pizza";
    }

    // Override cut method
    @Override
    void cut() {
        System.out.println("Cutting " + name + " into square slices");
    }
}

// Abstract PizzaStore class
abstract class PizzaStore {

    // Factory Method
    abstract Pizza createPizza(String type);

    // Order pizza
    Pizza orderPizza(String type) {
        Pizza pizza = createPizza(type);

        if (pizza == null) {
            System.out.println("Sorry, this pizza is not available.");
            return null;
        }

        System.out.println("\nOrdered: " + pizza.getName());

        pizza.prepare();
        pizza.bake();
        pizza.cut();
        pizza.box();

        return pizza;
    }
}

// New York Pizza Store
class NyPizzaStore extends PizzaStore {

    @Override
    Pizza createPizza(String type) {
        if (type.equalsIgnoreCase("cheese")) {
            return new NyStyleCheesePizza();
        }

        return null;
    }
}

// Chicago Pizza Store
class ChicagoPizzaStore extends PizzaStore {

    @Override
    Pizza createPizza(String type) {
        if (type.equalsIgnoreCase("cheese")) {
            return new ChicagoStyleCheesePizza();
        }

        return null;
    }
}

// Main class
public class Pizzas {
    public static void main(String[] args) {

        // Create New York Pizza Store
        PizzaStore nyStore = new NyPizzaStore();

        // Order New York Cheese Pizza
        nyStore.orderPizza("cheese");

        // Create Chicago Pizza Store
        PizzaStore chicagoStore = new ChicagoPizzaStore();

        // Order Chicago Cheese Pizza
        chicagoStore.orderPizza("cheese");
    }
}