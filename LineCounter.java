import java.io.*;

public class LineCounter {
    public static void main(String[] args) {

        int count = 0;

        try {

            BufferedReader reader =
                    new BufferedReader(new FileReader("notes.txt"));

            while(reader.readLine() != null) {
                count++;
            }

            reader.close();

            System.out.println("Total lines: " + count);

        } catch(IOException e) {
            System.out.println(e);
        }
    }
}
