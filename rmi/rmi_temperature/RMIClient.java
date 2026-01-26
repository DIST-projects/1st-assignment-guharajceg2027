import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class RMIClient {
    public static void main(String[] args) {
        try {
            String serverIP = "13.60.215.102";

            Registry registry = LocateRegistry.getRegistry(serverIP, 1099);
            TempConverter converter =
                    (TempConverter) registry.lookup("TempService");

            double c = 37;
            double f = 98.6;

            System.out.println("Celsius to Fahrenheit:");
            System.out.println(c + " °C = " + converter.celsiusToFahrenheit(c) + " °F");

            System.out.println("Fahrenheit to Celsius:");
            System.out.println(f + " °F = " + converter.fahrenheitToCelsius(f) + " °C");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}