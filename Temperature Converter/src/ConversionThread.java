import java.util.ArrayList;

public class ConversionThread extends Thread {
    private final String input;
    private final ArrayList<Double> temps;

    // Constructor: receives user input and shared list of temperatures
    public ConversionThread(String input, ArrayList<Double> temps) {
        this.input = input;
        this.temps = temps;
    }

    @Override
    public void run() {
        try {
            // Parse the input string into a numeric Celsius value
            double celsius = TemperatureConverter.parseTemperature(input);

            // Convert Celsius to Fahrenheit using helper class
            double fahrenheit = TemperatureConverter.convertToFahrenheit(celsius);

            // Store converted value in the shared list
            temps.add(fahrenheit);

            // Display the converted temperature to the console
            System.out.println("Converted: " + fahrenheit);

            // Start a separate thread to write the result to a file
            new FileWriterThread(fahrenheit).start();

            // Insert the converted temperature into the database
            DatabaseHandler.insertTemperature(fahrenheit);

        } catch (NumberFormatException e) {
            // Handle invalid input that cannot be parsed as a number
            System.out.println("Invalid input: " + input);
        }
    }
}


