import java.io.*;

public class file {

    public static void main(String[] args) {

        int lines = 0;
        int words = 0;
        int characters = 0;

        try {

            FileReader fr = new FileReader("input.txt");
            BufferedReader br = new BufferedReader(fr);

            String line;

            while ((line = br.readLine()) != null) {

                lines++;

                characters += line.length();

                String arr[] = line.split("\\s+");

                words += arr.length;
            }

            br.close();

            FileWriter fw = new FileWriter("output.txt");

            fw.write("Number of Lines : " + lines + "\n");
            fw.write("Number of Words : " + words + "\n");
            fw.write("Number of Characters : " + characters);

            fw.close();

            System.out.println("Analysis written to output.txt");

        } catch (FileNotFoundException e) {

            System.out.println("Input file not found");

        } catch (IOException e) {

            System.out.println("Error in file handling");
        }
    }
}

