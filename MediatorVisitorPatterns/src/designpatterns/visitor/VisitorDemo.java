package designpatterns.visitor;

public class VisitorDemo {
    public static void main(String[] args) {

        ItemElement[] items = new ItemElement[] {
                new Book(500, "ISBN123"),
                new Fruit(100, 2, "Apple"),
                new Fruit(60, 3, "Banana")
        };

        ShoppingCart visitor = new ShoppingCartVisitorImpl();

        int total = 0;
        for (ItemElement item : items) {
            total += item.accept(visitor);  // visitor calculates cost
        }

        System.out.println("Total Cost = " + total);
    }
}

