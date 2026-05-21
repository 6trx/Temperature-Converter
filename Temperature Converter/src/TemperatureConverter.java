public class TemperatureConverter {
    // Parse string input into double
    public static double parseTemperature(String input) throws NumberFormatException {
        return Double.parseDouble(input.trim());
    }

    // Convert Celsius to Fahrenheit
    public static double convertToFahrenheit(double celsius) {
        return (celsius * 9/5) + 32;
    }
}

