package compositepattern;

public class CompositeDemo {
    public static void main(String[] args) {

        FileSystem file1 = new File("notes.txt");
        FileSystem file2 = new File("resume.pdf");

        Folder documents = new Folder("Documents");
        documents.add(file1);
        documents.add(file2);

        Folder root = new Folder("MyFiles");
        root.add(documents);

        System.out.println("=== Composite Pattern Output ===");
        root.showDetails();
    }
}

