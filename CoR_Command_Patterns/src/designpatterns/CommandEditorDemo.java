package designpatterns;

public class CommandEditorDemo {
    public static void main(String[] args) {

        Document doc = new Document();

        Command copy = new CopyCommand(doc);
        Command paste = new PasteCommand(doc);
        Command undo = new UndoCommand(doc);

        MenuButton button = new MenuButton();

        System.out.println("=== Command Pattern - Editor Example ===");

        button.setCommand(copy);
        button.click();

        button.setCommand(paste);
        button.click();

        button.setCommand(undo);
        button.click();
    }
}

