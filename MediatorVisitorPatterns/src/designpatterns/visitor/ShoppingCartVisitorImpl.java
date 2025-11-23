package designpatterns.visitor;

public class ShoppingCartVisitorImpl implements ShoppingCart {

    @Override
    public int visit(Book book) {
        System.out.println("Book ISBN: " + book.getIsbnNumber());
        return book.getPrice();
    }

    @Override
    public int visit(Fruit fruit) {
        int cost = fruit.getPricePerKg() * fruit.getWeight();
        System.out.println(fruit.getName() + " Fruit Cost = " + cost);
        return cost;
    }
}

