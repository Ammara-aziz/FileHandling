import java.io.*;
import java.util.Scanner;

public class StudentInfoWriter {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        try {

            FileWriter writer = new FileWriter("students.txt");

            System.out.print("Name: ");
            String name = input.nextLine();

            System.out.print("Roll No: ");
            int roll = input.nextInt();

            System.out.print("GPA: ");
            double gpa = input.nextDouble();

            writer.write(name + " - " + roll + " - " + gpa);

            writer.close();

            System.out.println("Data Saved");

        } catch(IOException e) {
            System.out.println(e);
        }
    }
}
