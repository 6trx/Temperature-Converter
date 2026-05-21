import java.io.*;
import java.util.*;

public class TemperatureApp {
    public static void main(String[] args) {
        // Shared list to store converted temperatures during runtime
        ArrayList<Double> temps = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader("temperatures.txt"))) {
            String line;
            System.out.println("Previously stored temperatures:");
            // Read and display any previously saved temperatures from file
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            // Handle case where no file exists yet
            System.out.println("No previous file found.");
        }

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Enter Celsius temperature (or STOP to quit):");
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("STOP")) {
                break;
            }

            // Start conversion thread to process input asynchronously
            new ConversionThread(input, temps).start();
        }

        // Display all converted temperatures from this session
        System.out.println("\nAll converted temperatures:");
        for (Double t : temps) {
            System.out.println(t);
        }

        // Display all temperatures stored in the database
        DatabaseHandler.displayTemperatures();

        scanner.close();
    }
}

