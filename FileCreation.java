// to import all classes in package
import java.io.*;

public class FileCreation {
    static void main() throws IOException {
        File remo = new File("removefailedstudents.txt");
        if (remo.createNewFile()){
            System.out.println("File Created Succesfully: "+ remo.getName());
        }else {
            System.out.println("File Already Exists");
        }

        // to get File Information
        if(remo.exists()){
            System.out.println("File Name: "+ remo.getName());

            System.out.println("File Location: "+ remo.getAbsolutePath());

            // to check can we write data in file
            System.out.println("File Writeable: "+ remo.canWrite());

            //to check can we read data in file
            System.out.println("File Readable: "+ remo.canRead());

            // to check size of file
            System.out.println("File Size: "+remo.length());
            // to delete File
            //System.out.println("File Size: "+remo.delete());

        }else {
            System.out.println("File Doesn't Exist");
        }

        // File Writer
        FileWriter r = new FileWriter("removefailedstudents.txt");
    }

}
