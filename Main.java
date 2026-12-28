import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;

class Main {

    public static void main(String[] args) {

        // Writing into a file
        try {
            FileWriter writer = new FileWriter("student.txt");

            writer.write("Student Name: Dharshini\n");
            writer.write("Department: Computer Science\n");
            writer.write("Marks: 90");

            writer.close();

            System.out.println("File written successfully!");
        }

        catch (IOException e) {
            System.out.println("Writing Error: " + e.getMessage());
        }

        // Reading from a file
        try {
            FileReader reader = new FileReader("student.txt");

            int character;

            System.out.println("\nFile Content:");

            while ((character = reader.read()) != -1) {
                System.out.print((char) character);
            }

            reader.close();
        }

        catch (IOException e) {
            System.out.println("Reading Error: " + e.getMessage());
        }
    }
}