package designpatterns;

public class CoRDemo {
    public static void main(String[] args) {

        SupportHandler l1 = new Level1Support();
        SupportHandler l2 = new Level2Support();

        l1.setNextHandler(l2);  // Creating chain

        System.out.println("=== Chain of Responsibility Output ===");
        l1.handleRequest("Intermediate");
    }
}
