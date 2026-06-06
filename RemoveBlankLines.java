import java.io.*;

public class RemoveBlankLines {
    public static void main(String[] args) {

        try {

            BufferedReader reader =
                    new BufferedReader(new FileReader("raw.txt"));

            FileWriter writer =
                    new FileWriter("cleaned.txt");

            String line;

            while((line = reader.readLine()) != null) {

                if(!line.trim().isEmpty()) {

                    writer.write(line);
                    writer.write("\n");
                }
            }

            reader.close();
            writer.close();

            System.out.println("Blank lines removed.");

        } catch(IOException e) {
            System.out.println(e);
        }
    }
}
