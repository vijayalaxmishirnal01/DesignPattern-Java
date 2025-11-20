package designpatterns;

public class Document {
    public void copy() {
        System.out.println("Document Copied");
    }

    public void paste() {
        System.out.println("Document Pasted");
    }

    public void undo() {
        System.out.println("Last action undone");
    }
}

