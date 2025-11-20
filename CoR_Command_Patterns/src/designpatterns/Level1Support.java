package designpatterns;

public class Level1Support extends SupportHandler {

    @Override
    public void handleRequest(String issue) {
        if(issue.equalsIgnoreCase("Basic")) {
            System.out.println("Level 1 resolved the Basic issue.");
        } else if(next != null) {
            next.handleRequest(issue);
        }
    }
}

