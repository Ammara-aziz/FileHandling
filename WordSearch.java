import java.io.*;

public class WordSearch {
    public static void main(String[] args) {

        String searchWord = "Java";

        try {

            BufferedReader reader =
                    new BufferedReader(new FileReader("story.txt"));

            String line;
            int lineNo = 0;

            System.out.print("Word found on line(s): ");

            while((line = reader.readLine()) != null) {

                lineNo++;

                if(line.contains(searchWord)) {
                    System.out.print(lineNo + " ");
                }
            }

            reader.close();

        } catch(IOException e) {
            System.out.println(e);
        }
    }
}
