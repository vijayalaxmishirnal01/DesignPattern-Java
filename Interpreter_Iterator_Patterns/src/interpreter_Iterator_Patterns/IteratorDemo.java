package interpreter_Iterator_Patterns;

public class IteratorDemo {
    public static void main(String[] args) {

        NameRepository repo = new NameRepository();
        Iterator it = repo.getIterator();

        System.out.println("\n=== Iterator Pattern Output ===");

        while(it.hasNext()) {
            System.out.println(it.next());
        }
    }
}

