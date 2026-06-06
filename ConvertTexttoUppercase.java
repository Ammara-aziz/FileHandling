import java.io.*;

public class ConvertTexttoUppercase {
    public static void main(String[] args) {

        try {

            BufferedReader reader =
                    new BufferedReader(new FileReader("input.txt"));

            FileWriter writer =
                    new FileWriter("output.txt");

            String line;

            while((line = reader.readLine()) != null) {

                writer.write(line.toUpperCase());
                writer.write("\n");
            }

            reader.close();
            writer.close();

        } catch(IOException e) {
            System.out.println(e);
        }
    }
}
