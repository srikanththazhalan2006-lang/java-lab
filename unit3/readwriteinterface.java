interface FileOperation {

    String readFile(String filename);

    boolean writeFile(String filename, String content);
}

class TextFileHandler implements FileOperation {

    public String readFile(String filename) {
        System.out.println("Reading text file: " + filename);
        return "Text File Data";
    }

    public boolean writeFile(String filename, String content) {
        System.out.println("Writing to text file: " + filename);
        System.out.println("Content: " + content);
        return true;
    }
}

class BinaryFileHandler implements FileOperation {

    public String readFile(String filename) {
        System.out.println("Reading binary file: " + filename);
        return "Binary File Data";
    }

    public boolean writeFile(String filename, String content) {
        System.out.println("Writing to binary file: " + filename);
        System.out.println("Content: " + content);
        return true;
    }
}

public class readwriteinterface {

    public static void main(String[] args) {

        FileOperation f1 = new TextFileHandler();

        f1.readFile("notes.txt");
        f1.writeFile("notes.txt", "Hello World");

        System.out.println();

        FileOperation f2 = new BinaryFileHandler();

        f2.readFile("data.bin");
        f2.writeFile("data.bin", "101010");
    }
}
