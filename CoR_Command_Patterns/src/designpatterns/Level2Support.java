package designpatterns;

public class Level2Support extends SupportHandler {

    @Override
    public void handleRequest(String issue) {
        if(issue.equalsIgnoreCase("Intermediate")) {
            System.out.println("Level 2 resolved the Intermediate issue.");
        } else if(next != null) {
            next.handleRequest(issue);
        }
    }
}
