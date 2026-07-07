import java.io.*;

public class file1 {

    public static void main(String[] args) {

        try {

            FileReader fr = new FileReader("source.txt");
            BufferedReader br = new BufferedReader(fr);

            FileWriter fw = new FileWriter("destination.txt");

            String line;

            while ((line = br.readLine()) != null) {

                String words[] = line.split(" ");

                String result = "";

                for (String word : words) {

                    if (word.length() > 0) {

                        String first = word.substring(0, 1).toUpperCase();

                        String remaining = word.substring(1);

                        result += first + remaining + " ";
                    }
                }

                fw.write(result.trim() + "\n");
            }

            br.close();
            fw.close();

            System.out.println("Content copied successfully to destination.txt");

        } catch (FileNotFoundException e) {

            System.out.println("Source file not found");

        } catch (IOException e) {

            System.out.println("Error in file handling");
        }
    }
}