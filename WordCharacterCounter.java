import java.io.*;

public class WordCharacterCounter {
    public static void main(String[] args) {

        int words = 0;
        int characters = 0;

        try {

            BufferedReader reader =
                    new BufferedReader(new FileReader("data.txt"));

            String line;

            while((line = reader.readLine()) != null) {

                String[] arr = line.split("\\s+");

                words += arr.length;

                characters += line.replace(" ", "").length();
            }

            reader.close();

            System.out.println("Words: " + words);
            System.out.println("Characters: " + characters);

        } catch(IOException e) {
            System.out.println(e);
        }
    }
}
