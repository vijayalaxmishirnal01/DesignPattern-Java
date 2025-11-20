package designpatterns;

public class PasteCommand implements Command {
    private Document doc;

    public PasteCommand(Document doc) {
        this.doc = doc;
    }

    public void execute() {
        doc.paste();
    }
}

