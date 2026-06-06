import java.io.*;

public class SummaryfromNumbersFile {
    public static void main(String[] args) {

        try {

            BufferedReader reader =
                    new BufferedReader(new FileReader("numbers.txt"));

            int total = 0;
            int max = Integer.MIN_VALUE;
            int min = Integer.MAX_VALUE;
            int count = 0;

            String line;

            while((line = reader.readLine()) != null) {

                int num = Integer.parseInt(line);

                total += num;

                if(num > max)
                    max = num;

                if(num < min)
                    min = num;

                count++;
            }

            reader.close();

            double average = (double) total / count;

            FileWriter writer =
                    new FileWriter("report.txt");

            writer.write("Total: " + total + "\n");
            writer.write("Average: " + average + "\n");
            writer.write("Maximum: " + max + "\n");
            writer.write("Minimum: " + min);

            writer.close();

        } catch(IOException e) {
            System.out.println(e);
        }
    }
}
