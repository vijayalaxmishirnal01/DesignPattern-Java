package designpatterns;

public class UndoCommand implements Command {
    private Document doc;

    public UndoCommand(Document doc) {
        this.doc = doc;
    }

    public void execute() {
        doc.undo();
    }
}
