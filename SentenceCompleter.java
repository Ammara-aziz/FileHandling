import java.io.*;

public class SentenceCompleter {
    public static int countSentences(String file) throws Exception {

        BufferedReader reader =
                new BufferedReader(new FileReader(file));

        int count = 0;

        while(reader.readLine() != null) {
            count++;
        }

        reader.close();

        return count;
    }

    public static void main(String[] args) {

        try {

            BufferedReader reader =
                    new BufferedReader(new FileReader("Pakistan.txt"));

            String line;

            while((line = reader.readLine()) != null) {

                if(!line.endsWith(".")) {
                    line += ".";
                }

                System.out.println(line);
            }

            reader.close();

            System.out.println(
                    "Total Sentences: "
                            + countSentences("Pakistan.txt"));

        } catch(Exception e) {
            System.out.println(e);
        }
    }
}
