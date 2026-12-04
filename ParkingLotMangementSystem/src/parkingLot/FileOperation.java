
package parkingLot;

import java.io.File;

import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;

public class FileOperation {

    public void createFile() throws Exception {

        File file = new File("parking.txt");

        if (file.createNewFile()) {
            System.out.println("File Created Successfully");
        } else {
            System.out.println("File Already Exists");
        }
    }
    public void writeFile() throws Exception {

        FileWriter fw = new FileWriter("parking.txt");

        fw.write("Vehicle Number: MH12AB1234");
        fw.write("\nOwner Name: Divya");
        fw.write("\nVehicle Type: Car");

        fw.close();

        System.out.println("Data Written Successfully");
    }
    
    public void readFile() throws Exception {

         FileReader fr = new FileReader("parking.txt");

         int ch;

         while ((ch = fr.read()) != -1) {
         System.out.print((char) ch);
         }

         fr.close();
         }
    
    public void deleteFile() throws Exception {

        File file = new File("parking.txt");

        if (file.delete()) {
            System.out.println("File Deleted Successfully");
        } else {
            System.out.println("File Not Found");
        }
    }
        public void backupFile() throws Exception {

            File file = new File("parking.txt");

            if (file.exists()) {

                FileReader fr = new FileReader(file);

                File backup = new File("parking_backup.txt");

                FileWriter fw = new FileWriter(backup);

                int ch;

                while ((ch = fr.read()) != -1) {
                    fw.write(ch);
                }

                fr.close();
                fw.close();

                System.out.println("Backup File Created Successfully");

            } else {

                System.out.println("Parking File Not Found");
            }
        }
}