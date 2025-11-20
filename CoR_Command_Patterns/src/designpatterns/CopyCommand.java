package designpatterns;

public class CopyCommand implements Command {
    private Document doc;

    public CopyCommand(Document doc) {
        this.doc = doc;
    }

    public void execute() {
        doc.copy();
    }
}
