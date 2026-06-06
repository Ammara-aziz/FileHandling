import java.io.*;

public class DisplayStudentInfo {
    public static void main(String[] args) {

        try {

            BufferedReader reader =
                    new BufferedReader(new FileReader("students.txt"));

            String line;

            while((line = reader.readLine()) != null) {

                String[] data = line.split(" - ");

                System.out.println(
                        "Name: " + data[0] +
                                ", Roll No: " + data[1] +
                                ", GPA: " + data[2]);
            }

            reader.close();

        } catch(IOException e) {
            System.out.println(e);
        }
    }
}
