import java.io.FileWriter;
import java.io.IOException;

public class FileWriterThread extends Thread {
    private final double value;

    // Constructor: receives the converted temperature value to be written
    public FileWriterThread(double value) {
        this.value = value;
    }

    @Override
    public void run() {
        try (FileWriter writer = new FileWriter("temperatures.txt", true)) {
            // Append the converted temperature to the text file
            writer.write(value + "\n");
        } catch (IOException e) {
            // Handle file writing errors gracefully
            System.err.println("Database error: " + e.getMessage());
        }
    }
}


