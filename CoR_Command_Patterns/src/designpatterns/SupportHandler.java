package designpatterns;

public abstract class SupportHandler {
    protected SupportHandler next;

    public void setNextHandler(SupportHandler next) {
        this.next = next;
    }

    public abstract void handleRequest(String issue);
}
